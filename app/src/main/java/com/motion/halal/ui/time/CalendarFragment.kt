package com.motion.halal.ui.time

import android.util.Log
import android.view.View
import android.widget.CalendarView
import android.widget.Toast
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.ext.showMessage
import com.motion.halal.ext.visible
import com.motion.halal.network.result.Status
import com.motion.halal.ui.time.adapter.CalendarAdapter
import kotlinx.android.synthetic.main.activity_home.*
import kotlinx.android.synthetic.main.fragment_calendar.*
import org.koin.android.ext.android.inject
import java.text.SimpleDateFormat
import java.util.*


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
 /*   fun data(){
        val sdf = SimpleDateFormat("dd/MM/yy hh:mm a")
        val netDate = Date(calendarView2.date)
        val date = sdf.format(netDate)
        Toast.makeText(
            requireActivity(),
            "The Max date is $date",
            Toast.LENGTH_SHORT
        ).show()


    }*/


}




