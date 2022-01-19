package com.motion.halal.ui.main.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.ui.main.HomeActivity
import kotlinx.android.synthetic.main.fragment_catalog2.*

open class CatologFragment : BaseFragment(R.layout.fragment_catalog2) {

    override fun setupObservers() {

    }

    override fun showConnectedState() {

    }

    override fun setupUI() {
        super.setupUI()
        nextCatolog()

    }
     private fun nextCatolog(){
         /*btn_fast_fud.setOnClickListener{
             (activity as HomeActivity).navController.navigate(R.id.action_catologFragment_to_company_directory_Fragment)
         }*/
         /*btnBackFromCatalog.setOnClickListener {
             (activity as HomeActivity).navController.navigate(R.id.action_catologFragment_to_mainFragment)
         }*/
     }


}