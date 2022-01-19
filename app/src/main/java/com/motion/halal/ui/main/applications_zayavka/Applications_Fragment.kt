package com.motion.halal.ui.main.applications_zayavka

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import kotlinx.android.synthetic.main.activity_home.*
import kotlinx.android.synthetic.main.fragment_applications_.*


class Applications_Fragment : BaseFragment(R.layout.fragment_applications_) {

        override fun showBottomNavigation() {
                super.showBottomNavigation()
                requireActivity().toolbar.visibility = View.GONE
                requireActivity().layout_helper.visibility = View.GONE
        }

        override fun setupObservers() {

        }

        override fun showConnectedState() {
        }

        override fun setupUI() {
                super.setupUI()
                navigate()

        }

        private fun navigate() {

               application_back.setOnClickListener {
                       requireActivity().onBackPressed()
               }
        }


}