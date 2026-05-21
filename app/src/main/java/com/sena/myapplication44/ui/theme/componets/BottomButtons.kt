package com.sena.myapplication44.ui.theme.componets

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

@Composable
fun BottomButtons() {

    Row(
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Button(onClick = {}) {
            Text("Ver calendario")
        }

        Button(onClick = {}) {
            Text("Nueva tarea")
        }
    }
}