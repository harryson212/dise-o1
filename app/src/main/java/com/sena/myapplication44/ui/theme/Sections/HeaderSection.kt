package com.sena.myapplication44.ui.theme.Sections

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun HeaderSection() {

    Column {

        Text(
            text = "Panel de Tareas",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Organiza tu día",
            color = Color.Gray
        )
    }
}