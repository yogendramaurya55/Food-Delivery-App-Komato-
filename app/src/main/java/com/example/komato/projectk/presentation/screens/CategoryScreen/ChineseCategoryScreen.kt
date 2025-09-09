package com.example.komato.projectk.presentation.screens.CategoryScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.komato.projectk.presentation.components.FilterRow
import com.example.komato.projectk.presentation.components.HomeScreenCards


@Composable
fun ChineseCategoryScreen(navController: NavController){
    ChinesCategoryCards(navController)
}

@Composable
fun ChinesCategoryCards(navController: NavController) {

    val lazyListState = rememberLazyListState()
    val filters = listOf("Filter" , "Flash Sale" , "Under 30 mins" , "Rating" , "Schedule" )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        FilterRow(filters)

        Text(
            text = "RECOMMENDED FOR YOU ",
            style = TextStyle(
                fontSize = 14.sp,
                color = Color.Gray,
                fontWeight = FontWeight.Normal,
                letterSpacing = 2.sp,
                fontFamily = FontFamily.SansSerif
            ),
            modifier = Modifier
                .padding(vertical = 16.dp)
                .padding(start = 10.dp),
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(18.dp))

        Row (
            modifier = Modifier.padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.Start
        ){
            Column {
                Text(
                    text = "553 RESTAURANT DELIVERING TO YOU",
                    modifier = Modifier.padding(start = 5.dp),
                    color = Color.Gray
                )
            }
        }

        Spacer(Modifier.height(16.dp))
        HomeScreenCards(navController = navController)
        Spacer(Modifier.height(16.dp))
        HomeScreenCards(navController = navController)
        Spacer(Modifier.height(16.dp))
        HomeScreenCards(navController = navController)
        Spacer(Modifier.height(16.dp))

    }
}