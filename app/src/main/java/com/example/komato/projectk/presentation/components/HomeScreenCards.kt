package com.example.komato.projectk.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.example.komato.R


@Preview
@Composable
private fun Preview(){
    val navController = rememberNavController()
    HomeScreenCards(navController)
}

@Composable
fun HomeScreenCards(
    navController: NavController
){
    Card(
        onClick = {
            // navigation
        },
        shape = RoundedCornerShape(22.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(312.dp)
            .padding(horizontal = 16.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),

        ){
            val pager = rememberPagerState(initialPage = 0){4}
            CardImagesRow(
                pagerState = pager,
                modifier = Modifier
            )
            Row (
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top =10.dp , start = 12.dp , end = 12.dp)
                ,
                horizontalArrangement = Arrangement.SpaceBetween
            ){
                when(pager.currentPage){
                    0 -> PriceCard(name = "Veg-Biryani" , price = "₹240")
                    1 -> PriceCard(name = "Brick Oven Pizza" , price = "₹259")
                    2 -> PriceCard(name = "Spring Roll" , price = "₹160")
                    3 -> PriceCard(name = "Noodles" , price = "₹130")
                }
                IconButton(
                    onClick = {}
                ) {
                    Icon(
                        painterResource(R.drawable.baseline_bookmark_24),
                        modifier = Modifier.size(34.dp),
                        tint = Color.Black.copy(alpha = 0.6f),
                        contentDescription = "BookMark",

                    )
                }
            }
            PageCount(pagerState = pager)
            Column (
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 192.2.dp)
                    .height(120.dp)
            ){
                SmallDetailCard()
                DetailCard()
            }

        }


    }
}

@Composable
fun DetailCard() {
    val restaurantName by remember { mutableStateOf("Haldiram's") }
    val rating by remember { mutableStateOf("4.2") }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
        ,
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        shape = RoundedCornerShape(bottomStart = 22.dp , bottomEnd = 22.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Row (
                modifier = Modifier.fillMaxWidth()
                    .padding(start = 16.dp , top = 8.dp , end = 16.dp),
                Arrangement.SpaceBetween
            ){
                Text(
                    text = restaurantName,
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
                Card (
                    modifier = Modifier
                        .width(45.dp)
                        .height(22.dp)
                    ,
                    shape = RoundedCornerShape(6.dp),
                    colors = CardDefaults.cardColors(colorResource(R.color.green))
                ){
                    Row (
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ){
                        Text(
                            text = rating,
                            modifier = Modifier
                                .padding(start = 4.dp)
                            ,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 12.sp,
                            color = Color.White
                        )
                        Icon(
                            painterResource(R.drawable.star),
                            modifier = Modifier.padding(start = 5.dp , bottom = 2.dp)
                                .size(10.dp)
                            ,
                            tint = Color.White,
                            contentDescription = null
                        )

                    }
                }
            }
        }
    }
}

@Composable
fun SmallDetailCard() {
    val timedText = remember { mutableStateOf("44 mins") }
    val distance = remember { mutableStateOf("1.6 km") }

    Card(
        modifier = Modifier.size(width = 122.dp, height = 25.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(topEnd = 12.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {

            Icon(
                painter = painterResource(R.drawable.timer),
                modifier = Modifier
                    .padding(start = 5.dp, top = 5.dp, bottom = 5.dp)
                    .size(15.dp),
                tint = Color.Green,
                contentDescription = null
            )

            Text(
                text = timedText.value,
                modifier = Modifier.padding(start = 2.dp, top = 2.dp, bottom = 2.dp),
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.Gray
            )

            Icon(
                painter = painterResource(R.drawable.dot),
                modifier = Modifier
                    .padding(top = 4.dp)
                    .size(18.dp),
                tint = Color.Gray,
                contentDescription = null
            )

            Text(
                text = distance.value,
                modifier = Modifier.padding(top = 2.dp, bottom = 2.dp),
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.Gray
            )
        }
    }
}

@Composable
fun PageCount(pagerState: PagerState) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .padding(start = 280.dp , top = 196.dp)
    ) {
        repeat(pagerState.pageCount){page ->
            Spacer(
                modifier = Modifier
                    .background(
                        color = if (pagerState.currentPage == page) Color.White else Color.White.copy(alpha = 0.5f),
                        shape = CircleShape
                    )
                    .size(9.dp)
            )
        }
    }
}

@Composable
fun PriceCard(name: String, price: String) {
    Card(
        modifier = Modifier
            .padding(top = 12.dp)
            .size(width = 160.dp , height = 21.dp)
            .clickable{}
        ,
        shape = RoundedCornerShape(6.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.Black
                .copy(alpha = 0.5f)
        )
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = name,
                color = Color.White,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold
            )
            Icon(
                painterResource(R.drawable.dot),
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(16.dp)
            )
            Text(
                text = price,
                color = Color.White,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
fun CardImagesRow(pagerState: PagerState, modifier: Modifier) {
    modifier.fillMaxSize()
    HorizontalPager(
        state = pagerState
    ) {
        when(pagerState.currentPage){
            0 -> AsyncImage(
                model = R.drawable.veg_biryani,
                modifier = Modifier.fillMaxWidth(),
                contentDescription = null
            )
            1 -> AsyncImage(
                model = R.drawable.brick_oven_pizza,
                modifier = Modifier.fillMaxWidth(),
                contentDescription = null
            )
            2 -> AsyncImage(
                model = R.drawable.spring_roll,
                modifier = Modifier.fillMaxWidth(),
                contentDescription = null
            )
            3 -> AsyncImage(
                model = R.drawable.chowmein1,
                modifier = Modifier.fillMaxWidth(),
                contentDescription = null
            )
        }
    }
}