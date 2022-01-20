package com.motion.halal.ui.main.fragment

import android.Manifest
import android.content.pm.PackageManager
import android.view.View
import android.os.Bundle
import android.util.Log
import android.widget.*
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.navigation.fragment.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupWithNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager.widget.ViewPager
import androidx.viewpager2.widget.ViewPager2
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.data_gson.Banners
import com.motion.halal.data_gson.BannersItem
import com.motion.halal.ext.showMessage
import com.motion.halal.ext.visible
import com.motion.halal.network.result.Status
import com.motion.halal.ui.main.HomeActivity
import com.motion.halal.ui.main.fragment.adapter.BannerAdapter

import kotlinx.android.synthetic.main.activity_home.*
import kotlinx.android.synthetic.main.fragment_e_code.*
import kotlinx.android.synthetic.main.fragment_main.*
import me.relex.circleindicator.CircleIndicator
import me.relex.circleindicator.CircleIndicator3
import org.koin.android.ext.android.inject
import org.koin.java.KoinJavaComponent.inject

private lateinit var pLauncher: ActivityResultLauncher<String>


open class MainFragment : BaseFragment(R.layout.fragment_main) {

    private lateinit var adapter: BannerAdapter
    private lateinit var viewPager2: ViewPager
    private val viewModel: BannerViewModel by inject()
    override fun setupObservers() {
    }

    override fun showBottomNavigation() {
        super.showBottomNavigation()
        requireActivity().bottomNavigationView.visibility = View.VISIBLE
        requireActivity().toolbar.visibility = View.VISIBLE
        requireActivity().layout_helper.visibility = View.VISIBLE
        requireActivity().search_.queryHint = resources.getString(R.string.hint_search)
        requireActivity().toolbar_text.text = resources.getString(R.string.main)

    }

    override fun showConnectedState() {

    }


    override fun setupUI() {
        super.setupUI()
        adapter = BannerAdapter(requireContext())
        viewPager2 = requireActivity().findViewById(R.id.viewPagerBanner)
        val indicator = requireActivity().findViewById<CircleIndicator>(R.id.indicator)
        indicator.setViewPager(viewPager2)
        initData()
        nextFragment()
    }

    private fun initData() {
        viewModel.laoding.observe(this, { progress_banner.visible = it })
        viewModel.getAllBanner()
        viewModel.all.observe(this, { resource ->
            when (resource.status) {
                Status.LOADING -> {
                    viewModel.laoding.postValue(true)
                }
                Status.SUCCESS -> {
                    viewModel.laoding.postValue(false)
                    resource.data?.let {
                        if (it.isNotEmpty()) {
                            adapter.setList(resource.data)
                        }
                    }
                }
                Status.ERROR -> {
                    viewModel.laoding.postValue(false)
                    context?.showMessage(resource.message)
                }
            }
        })
    }

    private fun nextFragment() {
        zayavka.setOnClickListener {
            (activity as HomeActivity).navController.navigate(R.id.action_mainFragment_to_applications_Fragment)
        }
        E_cod.setOnClickListener {
            (activity as HomeActivity).navController.navigate(R.id.action_mainFragment_to_e_CodeFragment)
        }
        requireActivity().layout_time.setOnClickListener {
            (activity as HomeActivity).navController.navigate(R.id.action_mainFragment_to_namazTimeFragment)
        }
        Izbrannoe.setOnClickListener {
            (activity as HomeActivity).navController.navigate(R.id.action_mainFragment_to_favorite_Fragment)
        }
        requireActivity().toolbar_back.setOnClickListener {
            activity?.finish()
        }
        requireActivity().layout_calendar.setOnClickListener {
            (activity as HomeActivity).navController.navigate(R.id.action_mainFragment_to_calendarFragment)
        }

    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        (R.layout.fragment_main)
        regiterPermissionListener()
        checkCameraPermission()
    }

    private fun checkCameraPermission() {
        when {
            ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.CAMERA)
                    == PackageManager.PERMISSION_GRANTED -> {
            }
            else -> {
                pLauncher.launch(Manifest.permission.CAMERA)
            }
        }
    }

    private fun regiterPermissionListener() {
        pLauncher = registerForActivityResult(ActivityResultContracts.RequestPermission()) {
            if (it) {
                Toast.makeText(requireContext(), "Camera run", Toast.LENGTH_LONG).show()
            } else {
                Toast.makeText(requireContext(), "Уруксат беришиниз керек ", Toast.LENGTH_LONG)
                    .show()
            }
        }
    }
}
