package com.motion.halal.ui.choose

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.BoringLayout
import android.widget.RadioButton
import com.motion.halal.R
import com.motion.halal.core.base.BaseActivity
import com.motion.halal.ext.Helper.Companion.setLang
import com.motion.halal.ui.main.HomeActivity
import kotlinx.android.synthetic.main.activity_country.*
import kotlinx.android.synthetic.main.activity_language.*

class CountryActivity : BaseActivity(R.layout.activity_country) {



    private lateinit var  sharedPreferences: SharedPreferences


    override fun setupUI() {
        sharedPreferences = getSharedPreferences("sharedPrefs", Context.MODE_PRIVATE)
        navigate()
        setValue()
        installRadioButton()

    }

    private fun installRadioButton() {
        val state =  sharedPreferences.getInt("position",0)
        text_country.text = sharedPreferences.getString("country","Кыргызстан")
       when(state){
           1->country_1.isChecked = true
           2->country_2.isChecked = true
           3->country_3.isChecked = true
           4->country_4.isChecked = true
           5->country_5.isChecked = true
           6->country_6.isChecked = true
           7->country_7.isChecked = true
           8->country_8.isChecked = true
           9->country_9.isChecked = true
       }
    }

    private fun setValue() {
        group_country.setOnCheckedChangeListener { radioGroup, i ->

          when(i){
              R.id.country_1->saveLocale(country_1.text.toString(),1)
              R.id.country_2->saveLocale(country_2.text.toString(),2)
              R.id.country_3->saveLocale(country_3.text.toString(),3)
              R.id.country_4->saveLocale(country_4.text.toString(),4)
              R.id.country_5->saveLocale(country_5.text.toString(),5)
              R.id.country_6->saveLocale(country_6.text.toString(),6)
              R.id.country_7->saveLocale(country_7.text.toString(),7)
              R.id.country_8->saveLocale(country_8.text.toString(),8)
              R.id.country_9->saveLocale(country_9.text.toString(),9)
          }
        }
    }
    @SuppressLint("CommitPrefEdits")
    private fun saveLocale(value:String, position:Int) {
        text_country.text = value
        sharedPreferences.edit().apply{
            putInt("position",position)
            putString("country",value)
        }.apply()
    }

    private fun navigate() {
        btnBackFromCountry.setOnClickListener {
val fr = intent.getBooleanExtra("fr",false)
            if (fr){
                startActivity(Intent(this,HomeActivity::class.java))
finish()
            } else{
            startActivity(Intent(this,ChooseActivity::class.java))
        }
        }

    }


}