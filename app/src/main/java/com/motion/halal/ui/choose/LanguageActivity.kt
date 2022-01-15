package com.motion.halal.ui.choose

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.motion.halal.R
import com.motion.halal.core.base.BaseActivity
import com.motion.halal.ext.Helper
import com.motion.halal.ui.main.HomeActivity
import com.motion.halal.ui.main.menu.setting_fr.SettingFragment
import kotlinx.android.synthetic.main.activity_language.*

class LanguageActivity : BaseActivity(R.layout.activity_language) {

    private lateinit var sharedPreferences: SharedPreferences


    override fun setupUI() {
        sharedPreferences = getSharedPreferences("sharedPrefs", Context.MODE_PRIVATE)
        navigate()
        installRadioButton()
        setValue()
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
                text_lang.text = btn_ky.text
            } else if (i == R.id.btn_ru) {
                saveLang("ru")
                saveChecked(2)
                text_lang.text = btn_ru.text
            }
        }
    }

    @SuppressLint("CommitPrefEdits")
    private fun saveLang(value: String) {

        sharedPreferences.edit().apply {
            putString("lang", value)
        }.apply()
        Helper.setLang(this)
    }

    @SuppressLint("CommitPrefEdits")
    private fun saveChecked(value: Int) {
        sharedPreferences.edit().apply {
            putInt("checked", value)
        }.apply()
    }

    private fun navigate() {
        btnBackFromLanguage.setOnClickListener {
            val intent = intent
            val fr = intent.getBooleanExtra("fr", false)
            if (fr) {
                startActivity(Intent(this, HomeActivity::class.java))
                finish()
            } else {
                startActivity(Intent(this, ChooseActivity::class.java))

            }
        }
    }


}