package com.motion.halal.ui.main.fragment

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.motion.halal.core.base.BaseViewModel
import com.motion.halal.data_gson.BannersItem
import com.motion.halal.network.result.Resource

class BannerViewModel(private val repository: BannerRepository): BaseViewModel() {

 var laoding = MutableLiveData<Boolean>()
    private var _banners = MutableLiveData<Resource<List<BannersItem>>>()

    fun getAllBanner(){
        _banners = repository.getAllBanner() as MutableLiveData<Resource<List<BannersItem>>>
    }
    val all:LiveData<Resource<List<BannersItem>>>
    get() = _banners
}