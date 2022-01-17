package com.motion.halal.data.remote

import com.motion.halal.data_gson.CodeItem
import com.motion.halal.helper.Question
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface Service {

    @POST("questions/all/")
    suspend fun postQuestion(@Body question: Question): Response<Question>

    @GET("questions/all/")
    suspend fun getAllQuestions(): Response<List<Question>>

    @GET("questions/{id}/")
    suspend fun getQuestionById(@Path("id") id: Int): Response<Question>

    @GET("codes/all/")
    suspend fun getAllCodes():Response<List<CodeItem>>

    @GET("codes/{id}/")
    suspend fun getCodeByID(@Path("id") id:Int):Response<CodeItem>
}