package com.motion.halal.ui.time

import android.util.Log
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.data_gson.TimesItem
import com.motion.halal.ext.showMessage
import com.motion.halal.ext.visible
import com.motion.halal.network.result.Status
import com.motion.halal.ui.main.HomeActivity
import kotlinx.android.synthetic.main.activity_home.*
import kotlinx.android.synthetic.main.fragment_e_code.*
import kotlinx.android.synthetic.main.fragment_time.*
import org.koin.android.ext.android.inject
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter


class TimeFragment : BaseFragment(R.layout.fragment_time) {
    private val viewModel: TimesViewModel by inject()


    override fun setupObservers() {
    }

    override fun showBottomNavigation() {
        super.showBottomNavigation()
        requireActivity().layout_helper.visibility = View.GONE
        requireActivity().toolbar_text.text = resources.getString(R.string.text_time_nz)
    }

    override fun showConnectedState() {
        initData()
    }

    private fun initData() {
       viewModel.laoding.observe(this,{load_time.visible = it})
        viewModel.getDate("date")
        viewModel.getAllTime.observe(this, { resource ->
          when(resource.status){
              Status.LOADING -> {
                  viewModel.laoding.postValue(true)
              }
              Status.SUCCESS -> {
                  viewModel.laoding.postValue(false)
                  resource.data?.let {
                  time_1.text = resource.data[id].date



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
        backMain()
    }
    private fun backMain(){
        requireActivity().toolbar_back.setOnClickListener{
            requireActivity().onBackPressed()
        }
    }


}