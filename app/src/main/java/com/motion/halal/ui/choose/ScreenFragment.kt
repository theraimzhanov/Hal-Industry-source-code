package com.motion.halal.ui.choose

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.os.Handler
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatDelegate
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.ext.Helper
import com.motion.halal.ui.main.HomeActivity
import kotlinx.android.synthetic.main.activity_home.*
import java.text.SimpleDateFormat
import java.util.*


open class ScreenFragment : BaseFragment(R.layout.fragment_screen) {

    private lateinit var sharedPreferences: SharedPreferences

    override fun setupObservers() {

    }
    override fun showBottomNavigation() {
        super.showBottomNavigation()
        requireActivity().bottomNavigationView.visibility = View.GONE
        requireActivity().toolbar.visibility = View.GONE
        requireActivity().layout_helper.visibility = View.GONE
    }

    override fun setupUI() {
        val sdf = SimpleDateFormat("yyyy-MM-dd")
        val currentDate = sdf.format(Date())
        Toast.makeText(requireActivity(),currentDate, Toast.LENGTH_SHORT).show()
        sharedPreferences =
            requireActivity().getSharedPreferences("sharedPrefs", Context.MODE_PRIVATE)

      /* val theme = sharedPreferences.getInt("theme",1)
        when(theme){
            1-> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
                2-> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
                  else->AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        }*/


        sharedPreferences.edit().apply {
            putString("time", currentDate)
        }.apply()
        val click = sharedPreferences.getString("one", "2")
        Helper.setLang(requireContext())

        Handler().postDelayed({
            when (click) {
                "1" -> (activity as HomeActivity).navController.navigate(R.id.action_screenFragment_to_mainFragment)
                "2" -> (activity as HomeActivity).navController.navigate(R.id.action_screenFragment_to_chooseFragment)

            }

        }, 1000)
    }

    override fun showConnectedState() {

    }


}