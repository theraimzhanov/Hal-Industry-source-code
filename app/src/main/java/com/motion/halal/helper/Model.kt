package com.motion.halal.helper

data class Question(var id:Int = 0,val author:String,val question:String,val answer:String = "")

data class Country(var name:String,var isSelected :Boolean = false)