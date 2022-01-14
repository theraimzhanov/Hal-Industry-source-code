package com.motion.halal.ext

import android.content.Context
import android.content.SharedPreferences
import java.util.*

class Helper(var context: Context) {

    companion object {
        fun setLang(context: Context) {
            val sharedPreferences =
                context.getSharedPreferences("sharedPrefs", Context.MODE_PRIVATE)
            val value = sharedPreferences.getString("lang", "ru")
            val locale = Locale(value)
            Locale.setDefault(locale)
            val config = context.resources.configuration
            config.setLocale(locale)
            context.createConfigurationContext(config)
            context.resources.updateConfiguration(config, context.resources.displayMetrics)
        }

        fun setData(context: Context){
            val sharedPreferences =context.getSharedPreferences("sharedPrefs", Context.MODE_PRIVATE)
            sharedPreferences.edit().apply{
               // putInt("checked",value)
            }.apply()
        }
    }
}