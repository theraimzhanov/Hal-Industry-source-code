package com.motion.halal.ui.main.fragment

import androidx.lifecycle.LiveData
import androidx.lifecycle.liveData
import com.motion.halal.data.remote.RemoteDataSource
import com.motion.halal.data_gson.BannersItem
import com.motion.halal.data_gson.CodeItem
import com.motion.halal.network.result.Resource
import kotlinx.coroutines.Dispatchers

class BannerRepository(private val remoDataSource: RemoteDataSource) {

    fun getAllBanner(): LiveData<Resource<List<BannersItem>>> = liveData(Dispatchers.IO) {
        emit(Resource.loading(null))
        emit(remoDataSource.getAllBanner())
    }
}