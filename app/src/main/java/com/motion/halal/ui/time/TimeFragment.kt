package com.motion.halal.ui.time

import android.util.Log
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.ext.showMessage
import com.motion.halal.ext.visible
import com.motion.halal.network.result.Status
import com.motion.halal.ui.main.HomeActivity
import com.motion.halal.ui.main.e_code.CodeViewModel
import kotlinx.android.synthetic.main.activity_home.*
import kotlinx.android.synthetic.main.fragment_e_code.*
import org.koin.android.ext.android.inject


class TimeFragment : BaseFragment(R.layout.fragment_time) {
    private val viewModel: TimesViewModel by inject()
    override fun setupObservers() {
    }

    override fun showBottomNavigation() {
        super.showBottomNavigation()
        requireActivity().toolbar_text.text = resources.getString(R.string.text_time_nz)
    }

    override fun showConnectedState() {
        initData()
    }

    private fun initData() {
        viewModel.laoding.observe(this,{loading_codes.visible = it})
        viewModel.getAllTime
        viewModel.getAllTime.observe(this, { resource ->
          when(resource.status){
              Status.LOADING -> {
                  viewModel.laoding.postValue(true)
              }
              Status.SUCCESS -> {
                  viewModel.laoding.postValue(false)
                  resource.data?.let {
                      if (it.isNotEmpty()){

                      }

                  }
                  context?.showMessage("Ssssssss")
              }
              Status.ERROR -> {
                  viewModel.laoding.postValue(false)
                  context?.showMessage(resource.message)
              }
          }
        })
    }
    override fun setupUI() {
        super.setupUI()
    }
    private fun backMain(){
        requireActivity().toolbar_back.setOnClickListener{
            (activity as HomeActivity).navController.navigate(R.id.action_namazTimeFragment_to_mainFragment)
        }
    }


}