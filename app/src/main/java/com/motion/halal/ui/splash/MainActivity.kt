package com.motion.halal.ui.splash

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import com.motion.halal.R
import com.motion.halal.core.base.BaseActivity
import com.motion.halal.ext.Helper.Companion.setLang
import com.motion.halal.ext.showMessage
import com.motion.halal.ui.choose.ChooseActivity
import com.motion.halal.ui.main.HomeActivity
import java.util.*

class MainActivity : BaseActivity(R.layout.activity_main) {

    private lateinit var sharedPreferences: SharedPreferences

    override fun setupUI() {
     sharedPreferences = getSharedPreferences("sharedPrefs",Context.MODE_PRIVATE)
        val click = sharedPreferences.getBoolean("click",false)
        setLang(this)
            Handler().postDelayed({
                when(click){
                     true ->  startActivity(Intent(this, HomeActivity::class.java))
                      false -> startActivity(Intent(this, ChooseActivity::class.java))
                }
               finish()
            }, 2000)
    }

}