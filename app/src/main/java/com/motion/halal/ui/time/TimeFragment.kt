package com.motion.halal.ui.time

import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.ui.main.HomeActivity
import kotlinx.android.synthetic.main.activity_home.*



class TimeFragment : BaseFragment(R.layout.fragment_time) {
    override fun setupObservers() {
    }

    override fun showBottomNavigation() {
        super.showBottomNavigation()
        requireActivity().toolbar_text.text = resources.getString(R.string.text_time_nz)
    }

    override fun showConnectedState() {
    }

    override fun setupUI() {
        super.setupUI()
    }
    private fun backMain(){
        requireActivity().toolbar_back.setOnClickListener{
            (activity as HomeActivity).navController.navigate(R.id.action_namazTimeFragment_to_mainFragment)
        }
    }


}