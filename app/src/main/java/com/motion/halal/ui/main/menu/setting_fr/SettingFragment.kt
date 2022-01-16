package com.motion.halal.ui.main.menu.setting_fr

import android.app.Activity
import android.content.Context
import android.content.Intent
import androidx.activity.OnBackPressedCallback
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.ui.choose.CountryActivity
import com.motion.halal.ui.choose.LanguageActivity
import com.motion.halal.ui.main.HomeActivity
import kotlinx.android.synthetic.main.fragment_setting.*


class SettingFragment : BaseFragment(R.layout.fragment_setting) {
    override fun setupUI() {
        super.setupUI()
        navigate()

    }

    override fun setupObservers() {}

    override fun showConnectedState() {}

    private fun navigate() {
        btn_back_menu_to_settings.setOnClickListener {
            (activity as HomeActivity).navController.navigate(R.id.action_settingFragment_to_menuFragment)
        }
        setting_country.setOnClickListener {
            val intent = Intent(activity?.application, CountryActivity::class.java)
            intent.putExtra("fr",true)
            startActivity(intent)
            (activity as Activity?)!!.overridePendingTransition(0, 0)
        }
        setting_lang.setOnClickListener {
            val intent = Intent(activity?.application, LanguageActivity::class.java)
            intent.putExtra("fr",true)
            startActivity(intent)
            (activity as Activity?)!!.overridePendingTransition(0, 0)
        }
        repair_theme.setOnClickListener {

        }
    }

}