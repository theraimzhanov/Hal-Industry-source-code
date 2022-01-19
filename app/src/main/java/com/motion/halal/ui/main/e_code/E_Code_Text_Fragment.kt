package com.motion.halal.ui.main.e_code

import android.annotation.SuppressLint
import android.view.View
import androidx.navigation.fragment.navArgs
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.ext.showMessage
import com.motion.halal.network.result.Status
import kotlinx.android.synthetic.main.activity_home.*
import kotlinx.android.synthetic.main.fragment_e__code__text.*
import org.koin.android.ext.android.inject


class E_Code_Text_Fragment : BaseFragment(R.layout.fragment_e__code__text) {

    private val viewModel: CodeViewModel by inject()
    val args: E_Code_Text_FragmentArgs by navArgs()

    override fun setupObservers() {
    }

    override fun showBottomNavigation() {
        super.showBottomNavigation()
        requireActivity().toolbar.visibility = View.VISIBLE
        requireActivity().layout_helper.visibility = View.GONE
        requireActivity().toolbar_text.text = resources.getString(R.string.E_scanner)
    }

    override fun showConnectedState() {
        initData(args.codeId)
    }

    override fun setupUI() {
        super.setupUI()
        backMethod()
    }

    private fun backMethod(){
    requireActivity().toolbar_back.setOnClickListener {
        requireActivity().onBackPressed()
    }
    }

    @SuppressLint("ResourceAsColor")
    private fun initData(id: Int) {


        viewModel.laoding.observe(this, {})
        viewModel.getAllCode()
        viewModel.getAllCode.observe(this, { resource ->

            when (resource.status) {
                Status.LOADING -> {
                    viewModel.laoding.postValue(true)
                }
                Status.SUCCESS -> {
                    viewModel.laoding.postValue(false)
                    resource.data?.let {
                        text_code_e_code.text = resource.data[id].code
                        text_description_e_text.text = resource.data[id].title_ky
                        tv_zn.text = resource.data[id].damage_description_ky
                        tv_profit_text.text = resource.data[id].useful_description_ky
                        tv_use_up_text.text = resource.data[id].use_description_ky
                        when(resource.data[id].type){
                            "doubt"->text_kumon.setBackgroundResource(R.drawable.yellowbacr)
                            "good"->tv_hala_text.setBackgroundResource(R.drawable.greenbacr)
                            "harm "->text_haram_red.setBackgroundResource(R.drawable.redbacr)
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