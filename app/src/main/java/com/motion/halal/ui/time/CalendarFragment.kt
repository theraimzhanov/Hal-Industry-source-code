package com.motion.halal.ui.time

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.ext.showMessage
import com.motion.halal.ext.visible
import com.motion.halal.network.result.Status
import kotlinx.android.synthetic.main.activity_home.*
import kotlinx.android.synthetic.main.fragment_calendar.*
import kotlinx.android.synthetic.main.fragment_e_code.*
import org.koin.android.ext.android.inject


class CalendarFragment : BaseFragment(R.layout.fragment_calendar) {
    private val viewModel: TimesViewModel by inject()

    override fun showBottomNavigation() {
        super.showBottomNavigation()
        requireActivity().toolbar_back.visibility = View.VISIBLE
        requireActivity().layout_helper.visibility = View.VISIBLE
        requireActivity().toolbar_text.text = resources.getString(R.string.txx_calendar)
    }

    override fun setupObservers() {
    }

    override fun showConnectedState() {
        initData()
    }


    override fun setupUI() {
        super.setupUI()
        navigate()
    }

    private fun navigate() {
        requireActivity().toolbar_back.setOnClickListener {
            requireActivity().onBackPressed()
        }
    }

    private fun initData() {
        viewModel.laoding.observe(this, { loading_codes.visible = it })
        viewModel.getAllDate
        viewModel.getAllDate.observe(this, { resource ->
            when (resource.status) {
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