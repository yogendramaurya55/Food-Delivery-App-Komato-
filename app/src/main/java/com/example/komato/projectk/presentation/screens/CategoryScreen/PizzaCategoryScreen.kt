package com.example.komato.projectk.presentation.screens.CategoryScreen

import androidx.compose.runtime.Composable
import androidx.navigation.NavController


@Composable
fun PizzaCategoryScreen(
    navController: NavController
){
    //for demo we are keeping the content of both the chinese and pizza category same because the design component of  both the screens are same we jus need to change the content
    ChinesCategoryCards(navController = navController)
}