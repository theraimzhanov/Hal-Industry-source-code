package com.motion.halal.ui.main.favorite

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.ui.main.HomeActivity
import kotlinx.android.synthetic.main.fragment_favorite.*
import kotlinx.android.synthetic.main.fragment_main.*


class Favorite_Fragment : BaseFragment(R.layout.fragment_favorite) {
    override fun setupObservers() {

    }

    override fun showConnectedState() {
    }

    override fun setupUI() {
        super.setupUI()
        backMain()

    }
    private fun backMain(){
        btn_back_From_Main.setOnClickListener{
            (activity as HomeActivity).navController.navigate(R.id.action_mainFragment_to_favorite_Fragment)
        }


    }


}