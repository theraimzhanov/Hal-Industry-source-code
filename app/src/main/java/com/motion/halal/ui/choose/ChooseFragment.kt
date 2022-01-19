package com.motion.halal.ui.choose

import android.annotation.SuppressLint
import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.ui.main.HomeActivity
import kotlinx.android.synthetic.main.activity_home.*
import kotlinx.android.synthetic.main.fragment_choose.*


class ChooseFragment : BaseFragment(R.layout.fragment_choose) {

    override fun setupObservers() {
    }

    override fun showConnectedState() {
    }

    override fun showBottomNavigation() {
        super.showBottomNavigation()
        requireActivity().toolbar.visibility = View.GONE
        requireActivity().layout_helper.visibility = View.GONE
    }


    override fun setupUI() {
        super.setupUI()
        navigate()

    }



    private fun navigate() {
        btnCountry.setOnClickListener {
            (activity as HomeActivity).navController.navigate(R.id.action_chooseFragment_to_countryFragment)
        }
        btnLanguage.setOnClickListener {
            (activity as HomeActivity).navController.navigate(R.id.action_chooseFragment_to_langFragment)
        }
        btnNext.setOnClickListener {
            saveOnBoard("1")
            (activity as HomeActivity).navController.navigate(R.id.action_chooseFragment_to_mainFragment)

        }
    }


    @SuppressLint("CommitPrefEdits")
    private fun saveOnBoard(click: String) {
        val sharedPreferences =
            requireActivity().getSharedPreferences("sharedPrefs", Context.MODE_PRIVATE)
        sharedPreferences.edit().apply {
            putString("one", click)
        }.apply()

    }


}