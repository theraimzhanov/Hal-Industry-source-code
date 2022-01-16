package com.motion.halal.ui.main.Event

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toolbar
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.ui.main.HomeActivity
import kotlinx.android.synthetic.main.fragment_event.*


class EventFragment : BaseFragment(R.layout.fragment_event) {
    override fun setupObservers() {

    }

    override fun showConnectedState() {

    }


    override fun setupUI() {
        super.setupUI()
        backMenu()
    }

    private fun backMenu(){
        btn_back_menu_to_event.setOnClickListener{
            (activity as HomeActivity).navController.navigate(R.id.action_eventFragment_to_menuFragment)
        }

    }
}