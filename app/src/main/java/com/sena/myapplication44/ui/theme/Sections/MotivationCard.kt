package com.sena.myapplication44.ui.theme.Sections

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun MotivationCard() {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Color(0xFFFFF3CD),
                RoundedCornerShape(16.dp)
            )
            .padding(20.dp)
    ) {

        Text(text = "⭐")

        Spacer(modifier = Modifier.width(12.dp))

        Column {

            Text(text = "¡Buen trabajo!")

            Text(text = "Sigue completando tareas.")
        }
    }
}