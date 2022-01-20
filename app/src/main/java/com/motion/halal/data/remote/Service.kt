package com.motion.halal.data.remote


import com.motion.halal.data_gson.BannersItem
import com.motion.halal.data_gson.CodeItem
import com.motion.halal.data_gson.TimesItem

import com.motion.halal.data_gson.*

import com.motion.halal.helper.Question
import retrofit2.Response
import retrofit2.http.*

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

    @GET("times/time/all/")
    suspend fun getAllTimes():Response<List<TimesItem>>
    @GET("times/time/{date}/")
    suspend fun getAllDateTime(@Path("date")date:String):Response<TimesItem>

    @DELETE("times/time/{date}/")
    suspend fun deleteDate(@Path("date")date:String):Response<TimesItem>

    @GET("banners/all/")
    suspend fun getAllBanner():Response<List<BannersItem>>


    @GET("/companies/barcode/{barcodeString}")
    suspend fun getCompanyBarcode(@Path("barcodeString")barcode:String):Response<BarCode>

    @GET("/companies/category/all/")
    suspend fun getAllCategory():Response<CompanyAllItem>


    @GET("/companies/category/{category_id}/companies/")
    suspend fun getCompanyCategoryID(@Path("category_id")category_id:String):Response<CompanyCategoryIDItem>


    @GET("/companies/category/{id}/")
    suspend fun getCategoryID(@Path("id")id:String):Response<CategoryID>

    @GET("/companies/company/all/")
    suspend fun getCompanyAll():Response<CompanyAllItem>


    @GET("/companies/company/{company_id}/products/")
    suspend fun getCompanyPraducts(@Path("id")id:String):Response<CompanyPraductsItem>

    @GET("/companies/company/{id}/")
    suspend fun getCompanyID(@Path("id")id:String):Response<CompanyID>


}