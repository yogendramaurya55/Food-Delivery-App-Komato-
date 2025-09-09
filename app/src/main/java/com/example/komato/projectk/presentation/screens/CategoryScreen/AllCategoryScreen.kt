package com.example.komato.projectk.presentation.screens.CategoryScreen

import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.komato.projectk.presentation.components.ExploreRow
import com.example.komato.projectk.presentation.components.HomeScreenCards


//@Preview
//@Composable
//fun Preview(){
//    val navController = rememberNavController()
//    AllCategoryScreen(navController)
//}
@Composable
fun AllCategoryScreen(
    navController: NavController
){
    Column (
        modifier = Modifier.fillMaxSize()
            .verticalScroll(
                rememberScrollState()
            )
        ,
        verticalArrangement = Arrangement.SpaceEvenly,
    ){
        ExploreRow()
        Row(
            modifier = Modifier.padding(start = 8.dp , bottom = 8.dp , top = 16.dp),

        ) {
            Column {
                Text(
                    text = "553 RESTAURANTS DELIVERING TO YOU ",
                    modifier = Modifier,
                    color = Color.Gray
                )
                Text(
                    text = "Featured",
                    modifier = Modifier.padding(start = 5.dp),
                    color = Color.Gray
                )
            }
        }

        HomeScreenCards(navController = navController)
        Spacer(Modifier.height(16.dp))
        HomeScreenCards(navController = navController)
        Spacer(Modifier.height(16.dp))
        HomeScreenCards(navController = navController)
        Spacer(Modifier.height(16.dp))
        HomeScreenCards(navController = navController)
        Spacer(Modifier.height(16.dp))
    }




}