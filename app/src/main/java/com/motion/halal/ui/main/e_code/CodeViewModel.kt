package com.motion.halal.ui.main.e_code

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.motion.halal.core.base.BaseViewModel
import com.motion.halal.data_gson.CodeItem
import com.motion.halal.network.result.Resource

class CodeViewModel(private  val repository: CodeRepository): BaseViewModel() {


    var laoding = MutableLiveData<Boolean>()
    private var _code = MutableLiveData<Resource<CodeItem>>()
    private var _code_list = MutableLiveData<Resource<List<CodeItem>>>()


    fun getCodeID(id:Int) {
        _code = repository.getCodeById(id) as MutableLiveData<Resource<CodeItem>>
    }
    fun getAllCode() {
        _code_list = repository.getAllCode() as MutableLiveData<Resource<List<CodeItem>>>
    }


    val getAllCode: LiveData<Resource<List<CodeItem>>>
        get() = _code_list

    val get: LiveData<Resource<CodeItem>>
        get() = _code

}