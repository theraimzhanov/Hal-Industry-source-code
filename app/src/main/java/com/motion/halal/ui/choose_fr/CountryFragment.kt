package com.motion.halal.ui.choose_fr

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ListView
import androidx.recyclerview.widget.LinearLayoutManager
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment

import com.motion.halal.helper.Country
import com.motion.halal.ui.choose_fr.adapter.CountryAdapter
import kotlinx.android.synthetic.main.fragment_country.*


open class CountryFragment : BaseFragment(R.layout.fragment_country) {

    private val adapter by lazy {
        CountryAdapter(requireContext())
    }
    private lateinit var list:List<Country>


    override fun setupObservers() {

    }

    override fun showConnectedState() {

    }

    override fun setupUI() {
        super.setupUI()

    setCountries()
        getLocale()
    }

    private fun getLocale() {
        val sharedPreferences =requireActivity().getSharedPreferences("sharedPrefs", Context.MODE_PRIVATE)
        val bool = sharedPreferences.getBoolean("bool",false)
        val position = sharedPreferences.getInt("position",1)
        if (bool){

        }
    }

    private fun setCountries(){
        list = ArrayList()
        recycler_country.adapter = adapter
        recycler_country.layoutManager = LinearLayoutManager(activity)

        val array:Array<String> = arrayOf(
            "Австралия",
            "Азия",
            "Африка",
            "Европа",
            "США",
            "Кыргызстан",
            "Россия",
            "Северная Америка",
            "Южная Америка"
        )
        for(value in array) {
           val country = Country(value)
            list = list + country
    }
        adapter.setListOfCountry(list)

    }



}