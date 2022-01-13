package com.motion.halal.ui.main

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.navigation.fragment.findNavController
import androidx.navigation.ui.setupWithNavController
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.motion.halal.R
import com.motion.halal.core.base.BaseActivity
import com.motion.halal.utils.networkConnectivityChecker.NetworkConnectivityChecker

class HomeActivity : BaseActivity(R.layout.activity_home) {

    override fun setupUI() {

        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottomNavigationView)

        val navHostFragment = supportFragmentManager.findFragmentById(R.id.fragmentContainerView)
        val navController = navHostFragment?.findNavController()
        if (navController != null) {
            bottomNavigationView.setupWithNavController(navController)

        }
    }
}