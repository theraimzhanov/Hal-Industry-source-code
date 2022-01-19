package com.motion.halal.ui.time

import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.ext.showMessage
import com.motion.halal.ext.visible
import com.motion.halal.network.result.Status
import kotlinx.android.synthetic.main.fragment_e_code.*
import org.koin.android.ext.android.inject


class CalendarFragment : BaseFragment(R.layout.fragment_calendar) {
    private val viewModel: TimesViewModel by inject()
    override fun setupObservers() {
    }

    override fun showConnectedState() {
        initData()
    }

    override fun setupUI() {
        super.setupUI()
    }
    private fun initData() {
        viewModel.laoding.observe(this,{loading_codes.visible = it})
        viewModel.getdataDate
        viewModel.getdataDate.observe(this, { resource ->
            when(resource.status){
                Status.LOADING -> {
                    viewModel.laoding.postValue(true)
                }
                Status.SUCCESS -> {
                    viewModel.laoding.postValue(false)
                    resource.data?.let {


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
}