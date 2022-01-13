package com.motion.halal.ui.splash

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import com.motion.halal.R
import com.motion.halal.core.base.BaseActivity
import com.motion.halal.ui.choose.ChooseActivity

class MainActivity : BaseActivity(R.layout.activity_main) {

    override fun setupUI() {

            Handler().postDelayed({
                startActivity(Intent(this, ChooseActivity::class.java))
                finish()
            }, 2000)
    }
}