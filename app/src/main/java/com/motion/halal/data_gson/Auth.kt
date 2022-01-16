package com.motion.halal.data_gson

data class Auth(
    val email: String,
    val favorite_companies: List<Int>,
    val gender: String,
    val phone: String,
    val username: String
)