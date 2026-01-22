package com.example.mynotebook.core.navigation

import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavHostController

class Navigator {

    private var navController: NavHostController? = null

    fun setNavController(nav: NavHostController) {
        navController = nav
    }

    fun getNavController(): NavHostController? {
        return navController
    }

    fun goTo(route: String) {
        navController?.navigate(route)
    }
}

fun NavBackStackEntry.getCurrentDestination(): String {
    return destination.route.orEmpty()
}