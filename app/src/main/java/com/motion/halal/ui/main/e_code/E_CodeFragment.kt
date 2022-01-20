package com.motion.halal.ui.main.e_code

import android.util.Log
import android.view.View
import androidx.navigation.NavDirections
import androidx.recyclerview.widget.LinearLayoutManager
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.ext.ItemClickListener

import com.motion.halal.ext.showMessage
import com.motion.halal.ext.visible
import com.motion.halal.network.result.Status
import com.motion.halal.ui.main.HomeActivity
import com.motion.halal.ui.main.e_code.adapter.E_Code_Adapter
import kotlinx.android.synthetic.main.activity_home.*
import kotlinx.android.synthetic.main.fragment_e__code__text.*
import kotlinx.android.synthetic.main.fragment_e__code__text.text_haram_red
import kotlinx.android.synthetic.main.activity_home.*
import kotlinx.android.synthetic.main.fragment_e_code.*
import kotlinx.android.synthetic.main.list_e_code.*
import org.koin.android.ext.android.inject


open class E_CodeFragment :BaseFragment(R.layout.fragment_e_code) {


    private val viewModel:CodeViewModel by inject()
    private val adapter:E_Code_Adapter by lazy {
        E_Code_Adapter()
    }

    override fun showBottomNavigation() {
        super.showBottomNavigation()
        requireActivity().layout_helper.visibility = View.VISIBLE
        requireActivity().toolbar.visibility = View.VISIBLE
        requireActivity().toolbar_text.text = resources.getString(R.string.E_scanner)
    }

        override fun setupObservers() {

        }


        override fun showConnectedState() {

        initData()
     
            adapter.setItemClickListener(object :ItemClickListener{
                override fun onItemClick(position: Int) {
                 val id = position             /*  adapter.getList()[position].id*/
                    val action = E_CodeFragmentDirections.actionECodeFragmentToECodeTextFragment(id)
                    (activity as HomeActivity).navController.navigate(action)
                    Log.d("TAG", "onItemClick:$id ")
                }

            })
        }

    private fun initData() {
            viewModel.laoding.observe(this,{loading_codes.visible = it})
            viewModel.getAllCode()
            viewModel.getAllCode.observe(this,{resource->
                when (resource.status) {
                    Status.LOADING -> {
                        viewModel.laoding.postValue(true)
                    }
                    Status.SUCCESS -> {
                        viewModel.laoding.postValue(false)
                        resource.data?.let {
                            if (it.isNotEmpty()){
                        adapter.setList(resource.data)

                            }
                            initRecycler()
                        }
                    }
                    Status.ERROR -> {
                        viewModel.laoding.postValue(false)
                        context?.showMessage(resource.message)
                    }
                }
            })
        }



    override fun setupUI() {
                 super.setupUI()
        navigate()
         }

    private fun navigate() {
        requireActivity().layout_time.setOnClickListener{
            (activity as HomeActivity).navController.navigate(R.id.action_e_CodeFragment_to_namazTimeFragment)
        }
        requireActivity().layout_calendar.setOnClickListener{
            (activity as HomeActivity).navController.navigate(R.id.action_e_CodeFragment_to_calendarFragment)
        }
    }

    private fun initRecycler() {
         recycler_codes.layoutManager = LinearLayoutManager(context)
         recycler_codes.adapter = adapter

     }





}