package com.example.syl_login.di

import androidx.room.Room
import com.example.syl_login.data.AppDatabase
import com.example.syl_login.data.UserDao
import com.example.syl_login.data.UserRepositoryImpl
import com.example.syl_login.domain.UserRepository
import com.example.syl_login.presentation.data.DataViewModel
import com.example.syl_login.presentation.login.LoginViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val koinModule = module {
    single {
        Room.databaseBuilder(
            androidContext(),
            AppDatabase::class.java,
            "app-database"
        ).build()
    }

    single<UserDao> { get<AppDatabase>().userDao() }

    single<UserRepository> { UserRepositoryImpl(get()) }

    viewModel { LoginViewModel(get()) }
    viewModel { DataViewModel(get()) }
}