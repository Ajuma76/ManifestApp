package com.example.manifest.data

import android.content.Context


//AppContainer for dependency injection

interface AppContainer {

    val itemsRepository : ItemsRepository
}

//AppContainer Implementation that provides instance of OfflineItemsRepository
class AppDataContainer(private val context: Context) : AppContainer {

    //Implementation for ItemsRepository
    override val itemsRepository: ItemsRepository by lazy {
        OfflineItemsRepository(ManifestDatabase.getDatabase(context).itemDao())
    }
}