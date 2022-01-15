package com.motion.halal.ui.main.menu_fr.personal_area

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.ui.main.HomeActivity
import kotlinx.android.synthetic.main.fragment_persomal_area.*


class PersomalAreaFragment :BaseFragment(R.layout.fragment_persomal_area) {
    override fun setupObservers() {}

    override fun showConnectedState() {}

    override fun setupUI() {
        super.setupUI()
        backMenu()
    }
    private fun backMenu(){
        btn_back_menu.setOnClickListener{
            (activity as HomeActivity).navController.navigate(R.id.action_persomalAreaFragment_to_menuFragment)
        }
    }
}