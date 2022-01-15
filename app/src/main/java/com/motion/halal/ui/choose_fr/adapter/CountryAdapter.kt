package com.motion.halal.ui.choose_fr.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RadioButton
import androidx.recyclerview.widget.RecyclerView
import com.motion.halal.R

import com.motion.halal.ext.Helper.Companion.setLocale

import com.motion.halal.helper.Country

class CountryAdapter(val context: Context) :
    RecyclerView.Adapter<CountryAdapter.CountryViewHolder>() {

    private var list: List<Country> = emptyList()
    private var lastCheckedPosition: Int = -1
    private var isNewRadioButton: Boolean = false


    fun getListOgCountry(position: Int): Country {
        return list[position]
    }

    fun setListOfCountry(listOfCountry: List<Country>) {
        this.list = listOfCountry
        notifyDataSetChanged()
    }


    class CountryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val radioButtonCountry: RadioButton = itemView.findViewById(R.id.radio_btn_country)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CountryViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.list_country, parent, false)
        return CountryViewHolder(view)
    }

    override fun onBindViewHolder(holder: CountryViewHolder, position: Int) {
        val country = list[position]
        holder.radioButtonCountry.text = country.name

        if (isNewRadioButton) {
            holder.radioButtonCountry.isChecked = country.isSelected
        } else {
            if (holder.adapterPosition == 0) {
                holder.radioButtonCountry.isChecked = true
                lastCheckedPosition = 0
            }
        }

        holder.radioButtonCountry.setOnClickListener {
            handleRadioButtonChecks(holder.adapterPosition)
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }

    private fun handleRadioButtonChecks(position: Int) {
        val sharedPreferences =context.getSharedPreferences("sharedPrefs", Context.MODE_PRIVATE)
        isNewRadioButton = true
        list[lastCheckedPosition].isSelected = false
        list[position].isSelected = true
        lastCheckedPosition = position
        notifyDataSetChanged()
        sharedPreferences.edit().apply{
            putString("country", list[position].name)
            putBoolean("bool",list[position].isSelected)
            putInt("position",position)
        }.apply()
    }


}
