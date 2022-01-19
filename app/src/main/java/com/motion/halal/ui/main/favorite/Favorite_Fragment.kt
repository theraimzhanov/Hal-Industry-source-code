package com.motion.halal.ui.main.favorite

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.ui.main.HomeActivity
import kotlinx.android.synthetic.main.activity_home.*
import kotlinx.android.synthetic.main.fragment_favorite.*
import kotlinx.android.synthetic.main.fragment_main.*


class Favorite_Fragment : BaseFragment(R.layout.fragment_favorite) {


    override fun showBottomNavigation() {
        super.showBottomNavigation()
        requireActivity().toolbar.visibility = View.VISIBLE
        requireActivity().layout_helper.visibility = View.VISIBLE
        requireActivity().toolbar_text.text = resources.getString(R.string.Favorites)
    }


    override fun setupObservers() {

    }

    override fun showConnectedState() {
    }

    override fun setupUI() {
        super.setupUI()
        backMain()

    }
    private fun backMain(){
        requireActivity().toolbar_back.setOnClickListener{
         requireActivity().onBackPressed()
        }
        requireActivity().layout_calendar.setOnClickListener {
            (activity as HomeActivity).navController.navigate(R.id.action_favorite_Fragment_to_calendarFragment)
        }
        requireActivity().layout_time.setOnClickListener {
            (activity as HomeActivity).navController.navigate(R.id.action_favorite_Fragment_to_namazTimeFragment)
        }


    }


}
