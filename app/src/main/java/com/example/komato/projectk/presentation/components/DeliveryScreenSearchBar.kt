package com.example.komato.projectk.presentation.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Search
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.komato.R



//@Preview
//@Composable
//private fun Preview(){
//
//    val navController = NavController(LocalContext.current)
//    DeliveryScreenSearchBar(navController)
//}
@Composable
fun DeliveryScreenSearchBar(navController: NavController) {

    var query by remember { mutableStateOf("") }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(2.dp, shape = RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White)
            .border(1.dp, color = Color.Gray, RoundedCornerShape(16.dp))
            .clickable {
                //to navigate
            },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {

        Spacer(Modifier.width(16.dp))

        Icon(
            Icons.Default.Search,
            contentDescription = "Search Icon",
            tint = colorResource(R.color.red),
            modifier = Modifier.size(24.dp)
        )

        Spacer(Modifier.width(8.dp))

        BasicTextField(
            value = query,
            onValueChange = { query = it },
            textStyle = TextStyle(
                fontSize = 15.sp,
                color = Color.Gray
            ),
            enabled = false,
            singleLine = true,
            modifier = Modifier
                .padding(vertical = 12.dp)
                .weight(1f)
            ,
            decorationBox = { innerTextField ->
                if (query.isEmpty()) {
                    Text(
                        text = "Restaurant name or a dish...",
                        fontSize = 16.sp,
                        color = Color.Gray
                    )
                }
                innerTextField()
            }
        )

        Spacer(Modifier.width(8.dp))

        Icon(
            Icons.Default.Mic,
            contentDescription = "Voice Search ",
            tint = colorResource(R.color.red),
            modifier = Modifier.size(24.dp)
        )

        Spacer(Modifier.width(12.dp))


    }
}


@Composable
fun VegModeToggle(checked : Boolean , onCheckedChange : (Boolean) -> Unit){
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(horizontal = 8.dp , vertical = 2.dp)
    ) {
        Text(
            text = "VEG",
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            color = Color.Black,
            textAlign = TextAlign.Center
        )
        Text(
            text = "MODE",
            fontWeight = FontWeight.Bold,
            fontSize = 10.sp,
            color = Color.Black,
            textAlign = TextAlign.Center
        )
        CustomSwitch(checked , onCheckedChange)
    }
}


@Composable
fun CustomSwitch(checked : Boolean , onCheckedChange : (Boolean) -> Unit) {
    Box(
        modifier = Modifier
            .size(width = 38.dp , height = 18.dp)
            .clip(RoundedCornerShape(50))
            .background(
                if (checked) Color(0xFF008000) else Color.Gray
            )
            .clickable{
                onCheckedChange(!checked)
            },
        contentAlignment = Alignment.CenterStart
    ){
        val offsetX by animateDpAsState(
            targetValue = if (checked) 21.dp else 1.dp,
            animationSpec = tween(
                durationMillis = 500,   // how long the animation lasts
                delayMillis = 150       // delay before starting animation
            )
        )
        Box(
            modifier = Modifier
                .size(16.dp)
                .offset(x = offsetX)
                .clip(CircleShape)
                .shadow(elevation = 8.dp)
                .background(Color.White)
        )
    }
}

