package com.motion.halal.di

import com.motion.halal.ui.choose.MainViewModel
import com.motion.halal.ui.main.e_code.CodeViewModel
import com.motion.halal.ui.main.fragment.BannerViewModel
import com.motion.halal.ui.time.TimesViewModel
import org.koin.androidx.viewmodel.dsl.viewModel

import org.koin.core.module.Module
import org.koin.dsl.module

val viewModules: Module = module {
    viewModel { MainViewModel() }
    viewModel { CodeViewModel(get()) }
    viewModel { TimesViewModel(get()) }
    viewModel { BannerViewModel(get()) }
}