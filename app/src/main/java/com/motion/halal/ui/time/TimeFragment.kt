package com.motion.halal.ui.time

import android.annotation.SuppressLint
import android.content.Context
import android.util.Log
import android.view.View
import android.widget.Toast
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.ext.showMessage
import com.motion.halal.ext.visible
import com.motion.halal.network.result.Status
import kotlinx.android.synthetic.main.activity_home.*
import kotlinx.android.synthetic.main.fragment_calendar.*
import kotlinx.android.synthetic.main.fragment_time.*
import org.koin.android.ext.android.inject
import java.text.SimpleDateFormat
import java.util.*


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


    }


    override fun setupUI() {
        super.setupUI()
        data()
        timeText()
        backMain()
    }
    private fun backMain(){
        requireActivity().toolbar_back.setOnClickListener{
            requireActivity().onBackPressed()
        }
    }

    @SuppressLint("ResourceAsColor")
    fun data(){
     val sharedPreferences = requireActivity().getSharedPreferences("sharedPrefs", Context.MODE_PRIVATE)
      val date: String? = sharedPreferences.getString("time","null")
        if (date != null) {
            viewModel.getDate(date)
        }
        viewModel.laoding.observe(this,{load_time.visible = it})
        viewModel.getdataDate.observe(this, { resource ->
            when(resource.status){
                Status.LOADING -> {
                    viewModel.laoding.postValue(true)
                }
                Status.SUCCESS -> {
                    viewModel.laoding.postValue(false)
                    if (resource.data != null){
                        val sdf = SimpleDateFormat("HH:mm:ss")
                        val currentDate = sdf.format(Date())
                        text_time.setText(currentDate)

                        time_1.text = resource.data.first_time

                        var tame1 = resource.data.first_time

                        if(resource.data.fifth_time >= currentDate){
                            time_1.setTextColor(R.color.time_color)
                        }
                        time_start_sun.text = resource.data.second_time
                        time_2.text = resource.data.third_time
                        time_3.text = resource.data.fourth_time
                        time_4.text = resource.data.fifth_time
                        time_5.text = resource.data.sixth_time
                        context?.showMessage("Ssssssss")
                    }
                }
                Status.ERROR -> {
                    viewModel.laoding.postValue(false)
                    context?.showMessage(resource.message)
                }
            }
        })
    }
    fun timeText(){

    }




}