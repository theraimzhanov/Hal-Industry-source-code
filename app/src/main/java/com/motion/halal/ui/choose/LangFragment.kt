package com.motion.halal.ui.choose

import android.annotation.SuppressLint
import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.ext.Helper
import com.motion.halal.ui.main.HomeActivity
import kotlinx.android.synthetic.main.activity_home.*
import kotlinx.android.synthetic.main.fragment_lang.*


open class LangFragment : BaseFragment(R.layout.fragment_lang) {

    private lateinit var sharedPreferences: SharedPreferences

    override fun setupObservers() {

    }

    override fun showBottomNavigation() {
        super.showBottomNavigation()
        requireActivity().bottomNavigationView.visibility = View.GONE
        requireActivity().toolbar.visibility = View.VISIBLE
        requireActivity().toolbar_scanner.visibility = View.GONE
        requireActivity().toolbar_text.text = resources.getString(R.string.text_language)
    }
    override fun setupUI() {
        super.setupUI()
        sharedPreferences = requireActivity().getSharedPreferences("sharedPrefs", Context.MODE_PRIVATE)
        navigate()
        installRadioButton()
        setValue()

    }
    override fun showConnectedState() {
    }
    private fun installRadioButton() {
        val state = sharedPreferences.getInt("checked", 3)
        if (state == 1) {
            btn_ky.isChecked = true
        } else if (state == 2) {
            btn_ru.isChecked = true
        }
    }
    private fun setValue() {
        group_lang.setOnCheckedChangeListener { radioGroup, i ->

            if (i == R.id.btn_ky) {
                saveLang("ky")
                saveChecked(1)
                requireActivity().toolbar_text.text = btn_ky.text
            } else if (i == R.id.btn_ru) {
                saveLang("ru")
                saveChecked(2)
                requireActivity().toolbar_text.text = btn_ru.text
            }
        }
    }
    @SuppressLint("CommitPrefEdits")
    private fun saveLang(value: String) {

        sharedPreferences.edit().apply {
            putString("lang", value)
        }.apply()
        Helper.setLang(requireContext())
    }

    @SuppressLint("CommitPrefEdits")
    private fun saveChecked(value: Int) {
        sharedPreferences.edit().apply {
            putInt("checked", value)
        }.apply()
    }

    private fun navigate() {
        val oneTime = sharedPreferences.getBoolean("oneTime",false)
        requireActivity().toolbar_back.setOnClickListener {
          when(oneTime){
           true -> (activity as HomeActivity).navController.navigate(R.id.action_langFragment_to_settingFragment)
           false-> (activity as HomeActivity).navController.navigate(R.id.action_langFragment_to_chooseFragment)
            }
        }
        }
    }

