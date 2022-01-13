package com.motion.halal.ui.choose_fr

import android.app.Activity
import android.content.Intent
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.ui.choose.ChooseActivity
import com.motion.halal.ui.main.HomeActivity
import kotlinx.android.synthetic.main.fragment_choose.*


open class ChooseFragment : BaseFragment(R.layout.fragment_choose) {


    override fun setupUI() {
        super.setupUI()
        navigate()
    }

    override fun setupObservers() {

    }


    override fun showConnectedState() {

    }
    private fun navigate() {
        btnCountry.setOnClickListener {
            (activity as ChooseActivity).navController.navigate(R.id.action_chooseFragment_to_countryFragment)
        }
        btnLanguage.setOnClickListener {
            (activity as ChooseActivity).navController.navigate(R.id.action_chooseFragment_to_languageFragment)
        }
        btnNext.setOnClickListener {
            val intent = Intent(activity?.application, HomeActivity::class.java)
            startActivity(intent)
            (activity as Activity?)!!.overridePendingTransition(0, 0)
            requireActivity().finish()
        }
    }

}