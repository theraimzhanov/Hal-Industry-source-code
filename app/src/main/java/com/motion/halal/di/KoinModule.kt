package com.motion.halal.di

import com.motion.halal.network.networkModule
import com.motion.halal.data.remote.remoteDataSourceModule


val koinModules= listOf(
    networkModule,
    remoteDataSourceModule,
    viewModules,
    repoModules,

)