package com.motion.halal.ui.main.menu.setting_fr

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.view.View
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.ui.main.HomeActivity
import kotlinx.android.synthetic.main.activity_home.*
import kotlinx.android.synthetic.main.fragment_setting.*


class SettingFragment : BaseFragment(R.layout.fragment_setting) {
    override fun setupUI() {
        super.setupUI()
        navigate()
        requireActivity().toolbar.visibility = View.VISIBLE
        requireActivity().toolbar_scanner.visibility = View.VISIBLE
requireActivity().toolbar_text.text = resources.getString(R.string.settings)
    }
    override fun showBottomNavigation() {
        super.showBottomNavigation()
        requireActivity().bottomNavigationView.visibility = View.VISIBLE

    }

    override fun setupObservers() {}

    override fun showConnectedState() {}

    private fun navigate() {
        saveClick(true)
        requireActivity().toolbar_back.setOnClickListener {
            (activity as HomeActivity).navController.navigate(R.id.action_settingFragment_to_menuFragment)
        }
        setting_country.setOnClickListener {
            (activity as HomeActivity).navController.navigate(R.id.action_settingFragment_to_countryFragment)
        }
        setting_lang.setOnClickListener {
            (activity as HomeActivity).navController.navigate(R.id.action_settingFragment_to_langFragment)
        }
    }
    @SuppressLint("CommitPrefEdits")
    private fun saveClick(click: Boolean) {
        val sharedPreferences =
            requireActivity().getSharedPreferences("sharedPrefs", Context.MODE_PRIVATE)
        sharedPreferences.edit().apply {
            putBoolean("oneTime", click)
        }.apply()

    }
}