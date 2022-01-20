package com.motion.halal.di


import com.motion.halal.ui.main.e_code.CodeRepository
import com.motion.halal.ui.main.fragment.BannerRepository
import com.motion.halal.ui.time.TimesRepazitory
import org.koin.core.module.Module
import org.koin.dsl.module

val repoModules: Module = module {

    single { CodeRepository(get()) }
    single { TimesRepazitory(get()) }
    single { BannerRepository(get()) }
}