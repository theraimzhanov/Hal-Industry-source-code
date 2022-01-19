package com.motion.halal.ui.time

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.motion.halal.core.base.BaseViewModel
import com.motion.halal.data_gson.CodeItem
import com.motion.halal.data_gson.TimesItem
import com.motion.halal.network.result.Resource
import com.motion.halal.ui.main.e_code.CodeRepository

class TimesViewModel(private  val repository: TimesRepazitory): BaseViewModel() {
    var laoding = MutableLiveData<Boolean>()
    private var _data = MutableLiveData<Resource<TimesItem>>()
    private var _delete = MutableLiveData<Resource<TimesItem>>()
    private var _time_list = MutableLiveData<Resource<List<TimesItem>>>()


    fun getTime() {
        _time_list = repository.getAllTime() as MutableLiveData<Resource<List<TimesItem>>>
    }
    fun getDate(date:String) {
        _data = repository.getAllDate(date) as MutableLiveData<Resource<TimesItem>>
    }
    fun deleteDate(date:String) {
        _delete = repository.deleteDate(date) as MutableLiveData<Resource<TimesItem>>
    }


    val getAllTime: LiveData<Resource<List<TimesItem>>>
        get() = _time_list
    val getdataDate: LiveData<Resource<TimesItem>>
        get() = _data
    val deleteDate: LiveData<Resource<TimesItem>>
        get() = _delete
}