package com.motion.halal.ui.main.e_code

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.data_gson.CodeItem
import kotlinx.android.synthetic.main.fragment_e_code.*


open class E_CodeFragment :BaseFragment(R.layout.fragment_e_code) {

     val adapterECode by lazy {
         E_Code_Adapter()
     }
        override fun setupObservers() {

        }

        override fun showConnectedState() {

        }

         override fun setupUI() {
                 super.setupUI()
             initRecycler()//
         }
     private fun initRecycler() {
         tec_e_code.layoutManager = LinearLayoutManager(context)
         tec_e_code.adapter = adapterECode
     }





}