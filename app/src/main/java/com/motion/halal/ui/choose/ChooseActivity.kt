package com.motion.halal.ui.choose

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import androidx.navigation.NavController
import com.motion.halal.R
import com.motion.halal.core.base.BaseActivity
import com.motion.halal.ui.main.HomeActivity
import kotlinx.android.synthetic.main.activity_choose.*
import org.koin.android.ext.android.inject

class ChooseActivity : BaseActivity(R.layout.activity_choose) {

    private val viewModel: MainViewModel by inject()
    override fun setupUI() {
        navigate()
    }

    private fun navigate() {
        btnCountry.setOnClickListener {
         startActivity(Intent(this,CountryActivity::class.java))
        }
        btnLanguage.setOnClickListener {
            startActivity(Intent(this,LanguageActivity::class.java))

        }
        btnNext.setOnClickListener {
            saveOnBoard(true)
            startActivity(Intent(this,HomeActivity::class.java))
            finish()

        }
    }
    @SuppressLint("CommitPrefEdits")
    private fun saveOnBoard( click:Boolean) {
        val sharedPreferences = getSharedPreferences("sharedPrefs", Context.MODE_PRIVATE)
        sharedPreferences.edit().apply{
            putBoolean("click",click)
        }.apply()
    }

}