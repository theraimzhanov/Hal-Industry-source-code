package com.motion.halal.ui.time

import androidx.lifecycle.LiveData
import androidx.lifecycle.liveData
import com.motion.halal.data.remote.RemoteDataSource
import com.motion.halal.data_gson.CodeItem
import com.motion.halal.data_gson.TimesItem
import com.motion.halal.network.result.Resource
import kotlinx.coroutines.Dispatchers

class TimesRepazitory(private val remoDataSource: RemoteDataSource) {

    fun getAllTime(): LiveData<Resource<List<TimesItem>>> = liveData(Dispatchers.IO) {
        emit(Resource.loading(null))
        emit(remoDataSource.getAllTime())
    }
    fun getAllDate(date:String):LiveData<Resource<TimesItem>> = liveData (Dispatchers.IO) {
        emit(Resource.loading(null))
        val result = remoDataSource.getAllDateTime(date)
        emit(result)
    }
    fun deleteDate(date:String):LiveData<Resource<TimesItem>> = liveData (Dispatchers.IO) {
        emit(Resource.loading(null))
        val result = remoDataSource.deleteDateTime(date)
        emit(result)
    }


}