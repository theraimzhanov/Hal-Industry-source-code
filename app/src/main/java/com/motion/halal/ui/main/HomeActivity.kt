package com.motion.halal.ui.main

import android.content.pm.PackageManager
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Magnifier
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.widget.Toolbar
import androidx.core.content.ContextCompat
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.motion.halal.R
import com.motion.halal.core.base.BaseActivity
import com.motion.halal.ext.Helper.Companion.changeTheme
import com.motion.halal.utils.networkConnectivityChecker.NetworkConnectivityChecker

import kotlinx.android.synthetic.main.activity_home.*
import java.util.jar.Manifest


class HomeActivity : BaseActivity(R.layout.activity_home) {
    private lateinit var pLauncher: ActivityResultLauncher<String>
    lateinit var navController: NavController
    override fun setupUI() {

        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottomNavigationView)
        val navHostFragment = supportFragmentManager.findFragmentById(R.id.fragmentContainerViewmain)
        val navController = navHostFragment?.findNavController()
        if (navController != null) {
            bottomNavigationView.setupWithNavController(navController)
       navigat()

        }
    }
    private fun navigat() {
        val navHostFragment = supportFragmentManager.findFragmentById(R.id.fragmentContainerViewmain) as NavHostFragment
        navController = navHostFragment.navController
    }
}