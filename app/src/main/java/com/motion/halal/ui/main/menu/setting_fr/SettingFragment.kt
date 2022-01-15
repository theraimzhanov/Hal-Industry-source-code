package com.motion.halal.ui.main.menu.setting_fr

import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.ui.main.HomeActivity
import kotlinx.android.synthetic.main.fragment_setting.*


class SettingFragment : BaseFragment(R.layout.fragment_setting) {
    override fun setupUI() {
        super.setupUI()
        backMenuSetting()

    }

    override fun setupObservers() {}

    override fun showConnectedState() {}

    private fun backMenuSetting() {
        btn_back_menu_to_settings.setOnClickListener {
            (activity as HomeActivity).navController.navigate(R.id.action_settingFragment_to_menuFragment)
        }

    }

}