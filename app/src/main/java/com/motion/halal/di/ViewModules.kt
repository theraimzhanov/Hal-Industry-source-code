package com.motion.halal.di

import com.motion.halal.ui.choose_fr.MainViewModel
import org.koin.androidx.viewmodel.dsl.viewModel

import org.koin.core.module.Module
import org.koin.dsl.module

val viewModules: Module = module {
    viewModel { MainViewModel() }
}