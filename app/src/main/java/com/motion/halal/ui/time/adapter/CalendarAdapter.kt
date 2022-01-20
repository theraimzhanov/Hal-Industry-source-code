package com.motion.halal.ui.time.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.motion.halal.R
import com.motion.halal.data_gson.CodeItem
import com.motion.halal.data_gson.TimesItem
import com.motion.halal.ui.main.e_code.adapter.E_Code_Adapter

class CalendarAdapter():RecyclerView.Adapter<CalendarAdapter.CalendarVoewModel>() {
    private var list: List<TimesItem> = emptyList()

    fun setList(listdata: List<TimesItem>) {
        this.list = listdata
        notifyDataSetChanged()
    }

    class CalendarVoewModel(itemview:View):RecyclerView.ViewHolder(itemview){
        val dateN = itemView.findViewById<TextView>(R.id.textView)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CalendarVoewModel {
        val itemView: View = LayoutInflater.from(parent.context)
            .inflate(R.layout.list_calendar, parent, false)
        return CalendarVoewModel(itemView)
    }

    override fun onBindViewHolder(holder: CalendarVoewModel, position: Int) {
        val date = list[position]
        holder.dateN.text = date.date

    }

    override fun getItemCount() = list.size



}
