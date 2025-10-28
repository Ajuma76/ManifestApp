package com.example.manifest.ui

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.manifest.ManifestApplication
import com.example.manifest.ui.home.HomeViewModel
import com.example.manifest.ui.item.ItemDetailsViewModel
import com.example.manifest.ui.item.ItemEditViewModel
import com.example.manifest.ui.item.ItemEntryViewMadel

//Provides Factory to create instance of ViewModel for the entire Manifest App

object AppViewModelProvider {
    val Factory = viewModelFactory {

        initializer {
            HomeViewModel(manifestApplication().container.itemsRepository)
        }

        initializer {
            ItemEntryViewMadel(manifestApplication().container.itemsRepository)
        }
        initializer {
            ItemDetailsViewModel(
                savedStateHandle = this.createSavedStateHandle(),
                manifestApplication().container.itemsRepository
            )
        }
        initializer {
            ItemEditViewModel(
                savedStateHandle = this.createSavedStateHandle(),
                manifestApplication().container.itemsRepository
            )
        }
    }
}

//Extension function to queries for [Application] object and returns an instance
//of ManifestApplication

fun CreationExtras.manifestApplication(): ManifestApplication =
    (this[AndroidViewModelFactory.APPLICATION_KEY] as ManifestApplication)
