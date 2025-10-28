package com.example.manifest.ui.navigation


//Interface to describe the navigation destination for the app

interface NavigationDestination {

    //unique name to define the path for the composable

    val route: String

    //String resource id to that contains title to be displayed for the screen

    val titleRes: Int
}