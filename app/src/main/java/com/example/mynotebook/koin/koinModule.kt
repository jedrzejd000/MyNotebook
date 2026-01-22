package com.example.mynotebook.koin

import androidx.room.Room
import com.example.mynotebook.NoteDatabase
import com.example.mynotebook.core.navigation.Navigator
import com.example.mynotebook.core.viewModel.NoteViewModel
import com.example.mynotebook.core.viewModel.StartViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val koinModule = module {

    single {
        Room.databaseBuilder(
            androidContext(),
            NoteDatabase::class.java,
            "noteDatabase"
        ).build()
    }
    single { get<NoteDatabase>().noteDao() }
    single { Navigator() }
    viewModel { StartViewModel(get()) }
    viewModel { NoteViewModel(get(), get()) }

}