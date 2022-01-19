package com.motion.halal.ui.main.fragment

import android.content.Intent
import android.view.View
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.ui.main.HomeActivity
import kotlinx.android.synthetic.main.activity_home.*

import kotlinx.android.synthetic.main.fragment_menu.*

open class MenuFragment : BaseFragment(R.layout.fragment_menu) {

    override fun setupUI() {
        super.setupUI()
        nextUser()
        shareApp()
    }
    override fun setupObservers() {}
    override fun showConnectedState() {}

    override fun showBottomNavigation() {
        super.showBottomNavigation()
        requireActivity().toolbar.visibility = View.VISIBLE
        requireActivity().toolbar_text.text = resources.getString(R.string.menu)
        requireActivity().layout_helper.visibility = View.GONE
    }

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
        requireActivity().toolbar_back.setOnClickListener {
            (activity as HomeActivity).navController.navigate(R.id.action_menuFragment_to_catologFragment)

        }
        btn_sertification_ob.setOnClickListener {
            (activity as HomeActivity).navController.navigate(R.id.action_menuFragment_to_certificateFragment)
        }

    }
    private fun shareApp() {
        btn_share_menu.setOnClickListener {
            val intent = Intent()
            intent.action = Intent.ACTION_SEND
            intent.putExtra(Intent.EXTRA_TEXT, getString(R.string.text_link_app))
            intent.type = "text/plain"
            startActivity(Intent.createChooser(intent, getString(R.string.text_to_share)))
        }
    }

}