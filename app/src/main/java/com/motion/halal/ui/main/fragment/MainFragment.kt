package com.motion.halal.ui.main.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.ui.main.HomeActivity
import kotlinx.android.synthetic.main.fragment_main.*


open class MainFragment : BaseFragment(R.layout.fragment_main) {

    override fun setupObservers() {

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


    }
}