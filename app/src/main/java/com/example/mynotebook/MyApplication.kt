package com.example.mynotebook

import android.app.Application
import android.util.Log
import com.example.mynotebook.koin.koinModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class MyApplication: Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            Log.d("start","start")
            androidLogger()
            androidContext(this@MyApplication)
            modules(koinModule)
        }
    }
}