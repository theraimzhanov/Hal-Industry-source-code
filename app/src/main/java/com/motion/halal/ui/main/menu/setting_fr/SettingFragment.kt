package com.motion.halal.ui.main.menu.setting_fr

import android.annotation.SuppressLint
import android.app.Activity
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.view.View
import android.view.WindowManager
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatDelegate
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.ui.main.HomeActivity
import kotlinx.android.synthetic.main.activity_home.*
import kotlinx.android.synthetic.main.fragment_setting.*


class SettingFragment : BaseFragment(R.layout.fragment_setting) {
    private lateinit var dialog: Dialog
    override fun setupUI() {
        super.setupUI()
        navigate()
        theme()
        requireActivity().toolbar.visibility = View.VISIBLE
        requireActivity().toolbar_scanner.visibility = View.VISIBLE
requireActivity().toolbar_text.text = resources.getString(R.string.settings)
    }
    override fun showBottomNavigation() {
        super.showBottomNavigation()
        requireActivity().bottomNavigationView.visibility = View.VISIBLE
        requireActivity().layout_helper.visibility = View.GONE

    }

    override fun setupObservers() {}

    override fun showConnectedState() {}

    private fun navigate() {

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

      fun theme(){
          repair_theme.setOnClickListener {
              dialog = Dialog(requireActivity())
              dialog.setContentView(R.layout.theme)
              val width = WindowManager.LayoutParams.WRAP_CONTENT
              val height = WindowManager.LayoutParams.WRAP_CONTENT
              dialog.window!!.setLayout(width, height)
              dialog.getWindow()!!.setBackgroundDrawableResource(R.drawable.shape_radio)
              dialog.show()
              val textViewNo = dialog.findViewById<TextView>(R.id.btn_theme_otmena)
              val textViewYes = dialog.findViewById<TextView>(R.id.btn_theme_ok)
              textViewNo.setOnClickListener {
                  dialog.dismiss()
              }
              textViewYes.setOnClickListener {
                  val radioGroup: RadioGroup = dialog.findViewById<RadioGroup>(R.id.Theme_RadioGroup)
                  val di = radioGroup.checkedRadioButtonId
                  if (di == R.id.rb_Light ) {
                      saveTheme(1)
                       AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
                  }
                   else if (di == R.id.rb_Dark ) {
                       saveTheme(2)
                       AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
                  }
                  dialog.dismiss()

              }
          }

      }
    @SuppressLint("CommitPrefEdits")
    fun saveTheme(position: Int) {
        val sharedPreferences = requireActivity().getSharedPreferences("sharedPrefs",Context.MODE_PRIVATE)
        sharedPreferences.edit().apply {
            putInt("theme", position)
        }.apply()
    }
}