package com.motion.halal.ui.main.e_code

import androidx.lifecycle.LiveData
import androidx.lifecycle.liveData
import com.motion.halal.data.remote.RemoteDataSource
import com.motion.halal.data_gson.CodeItem
import com.motion.halal.network.result.Resource
import kotlinx.coroutines.Dispatchers

class CodeRepository (private val remoDataSource: RemoteDataSource){

    fun getAllCode(): LiveData<Resource<List<CodeItem>>> = liveData(Dispatchers.IO) {
        emit(Resource.loading(null))
        emit(remoDataSource.getAllCodes())
    }
  fun getCodeById(id:Int):LiveData<Resource<CodeItem>> = liveData (Dispatchers.IO) {
      emit(Resource.loading(null))
      val result = remoDataSource.getCodeById(id)
      emit(result)
  }
}