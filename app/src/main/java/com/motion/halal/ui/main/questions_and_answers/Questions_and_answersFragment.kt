package com.motion.halal.ui.main.questions_and_answers

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.ui.main.HomeActivity
import kotlinx.android.synthetic.main.activity_home.*
import kotlinx.android.synthetic.main.fragment_questions_and_answers.*


class Questions_and_answersFragment : BaseFragment(R.layout.fragment_questions_and_answers) {

    override fun setupObservers() {

    }

    override fun showBottomNavigation() {
        super.showBottomNavigation()
        requireActivity().toolbar_text.text = resources.getString(R.string.text_questions_and_answers)
    }

    override fun showConnectedState() {}

    override fun setupUI() {
        super.setupUI()
        backMenu()
    }

    private fun backMenu() {
        requireActivity().toolbar_back.setOnClickListener {
            (activity as HomeActivity).navController.navigate(R.id.action_questions_and_answersFragment_to_menuFragment)
        }

    }
}