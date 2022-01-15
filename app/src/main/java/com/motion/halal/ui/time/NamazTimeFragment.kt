package com.motion.halal.ui.time

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.ui.main.HomeActivity
import kotlinx.android.synthetic.main.fragment_namaz_time.*


class NamazTimeFragment : BaseFragment(R.layout.fragment_namaz_time) {
    override fun setupObservers() {
    }

    override fun showConnectedState() {
    }

    override fun setupUI() {
        super.setupUI()
    }
    private fun backMain(){
        btn_back_main_to_prear.setOnClickListener{
            (activity as HomeActivity).navController.navigate(R.id.action_namazTimeFragment_to_mainFragment)
        }
    }


}