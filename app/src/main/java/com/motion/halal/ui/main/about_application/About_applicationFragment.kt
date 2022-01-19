package com.motion.halal.ui.main.about_application

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import kotlinx.android.synthetic.main.activity_home.*


class About_applicationFragment : BaseFragment(R.layout.fragment_about_application) {
    override fun setupObservers() {}


    override fun showBottomNavigation() {
        super.showBottomNavigation()
        requireActivity().toolbar.visibility = View.VISIBLE
        requireActivity().layout_helper.visibility = View.GONE
        requireActivity().toolbar_text.text = resources.getString(R.string.o_app)
    }

    override fun showConnectedState() {}

    override fun setupUI() {
        super.setupUI()
        backMenu()
    }
    private fun backMenu(){
    requireActivity().toolbar_back.setOnClickListener {
        requireActivity().onBackPressed()
    }

    }
}