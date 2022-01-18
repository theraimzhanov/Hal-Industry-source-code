package com.motion.halal.ui.main.e_code

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.navArgs
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.ext.showMessage
import com.motion.halal.ext.visible
import com.motion.halal.network.result.Status
import kotlinx.android.synthetic.main.fragment_e__code__text.*
import kotlinx.android.synthetic.main.fragment_e_code.*
import org.koin.android.ext.android.inject


class E_Code_Text_Fragment : BaseFragment(R.layout.fragment_e__code__text) {

    private val viewModel:CodeViewModel by inject()
      val  args:E_Code_Text_FragmentArgs by navArgs()

    override fun setupObservers() {
    }

    override fun showConnectedState() {
        initData(args.codeId)
    }

    private fun backMethod(){

    }
    @SuppressLint("ResourceAsColor")
    private fun initData(id:Int) {
      //  viewModel.laoding.observe(this,{loading_codes.visible = it})
            viewModel.getCodeID(id)
        viewModel.get.observe(this,{resource->
            when (resource.status) {
                Status.LOADING -> {
                    viewModel.laoding.postValue(true)
                }
                Status.SUCCESS -> {
                    viewModel.laoding.postValue(false)
                    resource.data?.let {
                      text_text.text = resource.data.code
                      text_des.text = resource.data.use_description_ky
                      text_text.text = resource.data.type
                       when(resource.data.type){
                           "good"->text_xaram.setBackgroundColor(android.R.color.holo_green_dark)
                               "doubt"->text_xaram.setBackgroundColor(android.R.color.holo_orange_light)
                           else->text_xaram.setBackgroundColor(android.R.color.holo_red_dark)
                       }
                    }
                }
                Status.ERROR -> {
                    viewModel.laoding.postValue(false)
                    context?.showMessage(resource.message)
                }
            }
        })
    }

}