package com.motion.halal.ui.main.menu_fr.personal_area

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import com.motion.halal.R
import com.motion.halal.core.base.BaseFragment
import com.motion.halal.ui.main.HomeActivity
import kotlinx.android.synthetic.main.activity_home.*
import kotlinx.android.synthetic.main.fragment_persomal_area.*

class PersomalAreaFragment :BaseFragment(R.layout.fragment_persomal_area) {
    override fun setupObservers() {}

    override fun showConnectedState() {}

    override fun setupUI() {
        super.setupUI()
        backMenu()
    }

    override fun showBottomNavigation() {
        super.showBottomNavigation()
        requireActivity().toolbar_text.text = resources.getString(R.string.text_personal_area)
    }

    private fun backMenu() {
        requireActivity().toolbar_back.setOnClickListener {
            (activity as HomeActivity).navController.navigate(R.id.action_persomalAreaFragment_to_menuFragment)
        }
    }


    }


