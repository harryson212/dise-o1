package com.sena.myapplication44.ui.theme.componets

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DayCard(
    day: String,
    number: String,
    selected: Boolean = false
) {

    Box(
        modifier = Modifier
            .background(
                if (selected) Color(0xFF6C4DFF) else Color.White,
                RoundedCornerShape(12.dp)
            )
            .padding(16.dp),

        contentAlignment = Alignment.Center
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = day,
                color = if (selected) Color.White else Color.Gray
            )

            Text(
                text = number,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = if (selected) Color.White else Color.Black
            )
        }
    }
}