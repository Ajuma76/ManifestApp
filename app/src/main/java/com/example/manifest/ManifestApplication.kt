package com.example.manifest

import android.app.Application
import com.example.manifest.data.AppContainer
import com.example.manifest.data.AppDataContainer

class ManifestApplication : Application() {

    //AppContainer instance used by the rest of classes to obtain dependencies
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer(this)
    }
}