package com.motion.halal.ui.choose

import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import com.motion.halal.R
import com.motion.halal.core.base.BaseActivity
import com.motion.halal.ui.choose_fr.MainViewModel
import com.motion.halal.utils.networkConnectivityChecker.NetworkConnectivityChecker
import kotlinx.android.synthetic.main.activity_choose.*
import org.koin.android.ext.android.inject

class ChooseActivity : BaseActivity(R.layout.activity_choose) {

    lateinit var navController: NavController
    private val viewModel: MainViewModel by inject()
    override fun setupUI() {
        btn_check_internet.setOnClickListener{
            NetworkConnectivityChecker.checkForConnection()
        }
        val navHostFragment = supportFragmentManager.findFragmentById(R.id.fragmentContainer_view) as NavHostFragment
        navController = navHostFragment.navController
    }
}