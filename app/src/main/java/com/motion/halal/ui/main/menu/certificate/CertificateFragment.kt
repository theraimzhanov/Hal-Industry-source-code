package com.motion.halal.ui.main.menu.certificate

import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.helper.Certificate
import com.motion.halal.ui.main.HomeActivity
import kotlinx.android.synthetic.main.activity_home.*
import kotlinx.android.synthetic.main.fragment_certificate.*


open class CertificateFragment : BaseFragment(R.layout.fragment_certificate) {


    override fun showBottomNavigation() {
        super.showBottomNavigation()
        requireActivity().toolbar_text.text = resources.getString(R.string.sertificate)
        requireActivity().toolbar_scanner.visibility = View.GONE

    }

    override fun setupObservers() {
    }

    override fun showConnectedState() {
    }

    override fun setupUI() {
        super.setupUI()
        navigate()
var list:List<Certificate> = ArrayList()
        recyclerViewCertificates.layoutManager=LinearLayoutManager(requireContext())
          val   adapter = CertificateAdapter(list,requireContext())
        recyclerViewCertificates.adapter = adapter
        }

    private fun navigate() {
        requireActivity().toolbar_back.setOnClickListener {
            (activity as HomeActivity).navController.navigate(R.id.action_certificateFragment_to_menuFragment)
        }
    }


}