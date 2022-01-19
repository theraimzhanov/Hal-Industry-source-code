package com.motion.halal.ui.main.fragment

import android.Manifest
import android.content.pm.PackageManager
import android.view.View
import android.os.Bundle
import android.widget.SearchView
import android.widget.Toast
import android.widget.Toolbar
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.navigation.fragment.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupWithNavController
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.ui.main.HomeActivity
import kotlinx.android.synthetic.main.activity_home.*
import kotlinx.android.synthetic.main.fragment_main.*
private lateinit var pLauncher: ActivityResultLauncher<String>


open class MainFragment : BaseFragment(R.layout.fragment_main) {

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
        nextFragment()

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

    private fun regiterPermissionListener(){
        pLauncher = registerForActivityResult(ActivityResultContracts.RequestPermission()){
            if (it) {
                Toast.makeText(requireContext(), "Camera run", Toast.LENGTH_LONG).show()
            }else {
                Toast.makeText(requireContext(), "Уруксат беришиниз керек ", Toast.LENGTH_LONG).show()
            }
        }
    }
}
