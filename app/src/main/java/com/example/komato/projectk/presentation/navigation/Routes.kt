package com.example.komato.projectk.presentation.navigation

import kotlinx.serialization.Serializable
import okhttp3.Route
import java.io.Serial

sealed class SubNavigation{

    @Serializable
    object LoginSignUpScreen : SubNavigation()

    @Serializable
    object MainHomeScreen : SubNavigation()
}


sealed class Routes{
    @Serializable
    object LoginScreen : Routes()

    @Serializable
    object SignUpScreen : Routes()

    @Serializable
    object DeliveryScreen : Routes()

    @Serializable
    object QuickScreen : Routes()

    @Serializable
    object DiningScreen : Routes()

    @Serializable
    object ProfileScreen : Routes()

    @Serializable
    object ParticularCardScreen : Routes()

    @Serializable
    object SearchBarScreen : Routes()

    @Serializable
    object FinalCheckOutScreen : Routes()

}
