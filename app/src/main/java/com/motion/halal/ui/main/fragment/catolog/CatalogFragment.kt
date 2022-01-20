package com.motion.halal.ui.main.fragment.catolog

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.ui.main.HomeActivity
import kotlinx.android.synthetic.main.activity_home.*
import kotlinx.android.synthetic.main.fragment_catalog2.*

open class CatalogFragment : BaseFragment(R.layout.fragment_catalog2) {

    override fun setupObservers() {

    }

    override fun showConnectedState() {

    }

    override fun showBottomNavigation() {
        super.showBottomNavigation()
        requireActivity().toolbar_text.text = resources.getString(R.string.catalog)
        requireActivity().layout_helper.visibility = View.VISIBLE
    }

    override fun setupUI() {
        super.setupUI()
        nextCatalog()

    }
     private fun nextCatalog(){
         requireActivity().toolbar_back.setOnClickListener {
             (activity as HomeActivity).navController.navigate(R.id.action_catologFragment_to_mainFragment)
         }
         requireActivity().layout_time.setOnClickListener {
             (activity as HomeActivity).navController.navigate(R.id.action_catologFragment_to_namazTimeFragment)
         }
         requireActivity().layout_calendar.setOnClickListener {
             (activity as HomeActivity).navController.navigate(R.id.action_catologFragment_to_calendarFragment)

         }
     }


}