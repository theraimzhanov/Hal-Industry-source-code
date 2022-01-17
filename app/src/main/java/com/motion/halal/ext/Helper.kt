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

        fun setLocale(context: Context,key:String,value:Any){
            val sharedPreferences =context.getSharedPreferences("sharedPrefs", Context.MODE_PRIVATE)
            sharedPreferences.edit().apply{
               putString(key, value.toString())
               putInt(key, value as Int)
            }.apply()
        }
        fun setChecked(context: Context,key:String): Boolean {
            val sharedPreferences =context.getSharedPreferences("sharedPrefs", Context.MODE_PRIVATE)
            return sharedPreferences.getBoolean(key,false)
        }
    }
}


