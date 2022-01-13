package com.motion.halal.core.base

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import com.motion.halal.utils.networkConnectivityChecker.NetworkConnectivityChecker
import kotlinx.android.synthetic.main.activity_choose.*
import kotlinx.android.synthetic.main.activity_home.*


abstract class BaseActivity(private val layout: Int) :
    AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(layout)
        setupUI()
        NetworkConnectivityChecker.observe(this, liveDataObserver)
    }

    override fun onResume() {
        super.onResume()
        NetworkConnectivityChecker.checkForConnection()
    }

    private val liveDataObserver: Observer<Boolean> = Observer { isConnected ->
        if (!isConnected) {
            showDisconnectState()
        } else {
            showConnectedState()
        }
    }

    private fun showDisconnectState() {

    }

    private fun showConnectedState() {

    }

    abstract fun setupUI()

}