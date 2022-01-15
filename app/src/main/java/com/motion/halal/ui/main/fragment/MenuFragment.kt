package com.motion.halal.ui.main.fragment

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.NavController
import androidx.navigation.Navigation
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.ui.choose.ChooseActivity
import com.motion.halal.ui.main.HomeActivity
import kotlinx.android.synthetic.main.fragment_choose.*
import kotlinx.android.synthetic.main.fragment_main.*
import kotlinx.android.synthetic.main.fragment_menu.*

open class MenuFragment : BaseFragment(R.layout.fragment_menu) {

    override fun setupUI() {
        super.setupUI()
        nextUser()
        shareApp()
    }
    override fun setupObservers() {}
    override fun showConnectedState() {}

    private fun nextUser() {
        persenal_area.setOnClickListener {
            (activity as HomeActivity).navController.navigate(R.id.action_menuFragment_to_persomalAreaFragment)
        }
        btn_setting_container.setOnClickListener{
            (activity as HomeActivity).navController.navigate(R.id.action_menuFragment_to_settingFragment)
        }
        btn_event.setOnClickListener{
            (activity as HomeActivity).navController.navigate(R.id.action_menuFragment_to_eventFragment)
        }
        btn_questions_answers.setOnClickListener{
            (activity as HomeActivity).navController.navigate(R.id.action_menuFragment_to_questions_and_answersFragment)
        }
        btn_application.setOnClickListener{
            (activity as HomeActivity).navController.navigate(R.id.action_menuFragment_to_about_applicationFragment)
        }


    }
    private fun shareApp() {
        btn_share_menu.setOnClickListener {
            val intent = Intent()
            intent.action = Intent.ACTION_SEND
            intent.putExtra(Intent.EXTRA_TEXT, "Hey Check out this Great app:")
            intent.type = "text/plain"
            startActivity(Intent.createChooser(intent, "Share To:"))
        }
    }

}