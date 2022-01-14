package com.motion.halal.ui.choose_fr

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.SharedPreferences
import android.content.res.Configuration
import android.content.res.Resources
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.app.ActivityCompat.recreate
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.ui.choose.ChooseActivity
import kotlinx.android.synthetic.main.fragment_language.*
import java.util.*
import android.preference.PreferenceManager
import com.motion.halal.ext.Helper.Companion.setLang


open class LanguageFragment : BaseFragment(R.layout.fragment_language) {

    private lateinit var  sharedPreferences:SharedPreferences

    override fun setupUI() {
        super.setupUI()
            sharedPreferences = requireActivity().getSharedPreferences("sharedPrefs",Context.MODE_PRIVATE)
        navigate()
        installRadioButton()
    }

    private fun installRadioButton() {
     val state =  sharedPreferences.getInt("checked",3)
        if (state == 1){
btn_ky.isChecked = true
        }else if (state ==2){
btn_ru.isChecked = true
        }
    }

    private fun setValue() {
        group_lang.setOnCheckedChangeListener { radioGroup, i ->

            if(i ==R.id.btn_ky){
                saveLang("ky")
                saveChecked(1)
            }
            else if(i == R.id.btn_ru ) {
                saveLang("ru")
                saveChecked(2)
            }
            }
        }
    @SuppressLint("CommitPrefEdits")
    private fun saveLang( value:String) {

        sharedPreferences.edit().apply{
            putString("lang",value)
        }.apply()
        setLang(requireContext())
    }
    @SuppressLint("CommitPrefEdits")
    private fun saveChecked( value:Int) {
        sharedPreferences.edit().apply{
            putInt("checked",value)
        }.apply()
    }



    private fun navigate() {
        btnBackFromLanguage.setOnClickListener {
            (activity as ChooseActivity).navController.navigate(R.id.action_languageFragment_to_chooseFragment)
        }
    }

    override fun setupObservers() {

    }

    override fun showConnectedState() {
        setValue()
    }




}