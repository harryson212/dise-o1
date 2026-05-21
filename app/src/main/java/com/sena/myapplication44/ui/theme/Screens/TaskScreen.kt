package com.sena.myapplication44.ui.theme.Screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

import com.sena.myapplication44.ui.theme.componets.BottomButtons
import com.sena.myapplication44.ui.theme.componets.DayCard
import com.sena.myapplication44.ui.theme.componets.ProgressSection
import com.sena.myapplication44.ui.theme.componets.TaskItem

import com.sena.myapplication44.ui.theme.Sections.HeaderSection
import com.sena.myapplication44.ui.theme.Sections.MotivationCard

@Composable
fun TaskScreen() {

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFF5F5F5)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF5F5F5))
                .padding(20.dp),

            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            HeaderSection()

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                DayCard("LUN", "12")

                DayCard(
                    "MAR",
                    "13",
                    true
                )

                DayCard("MIÉ", "14")
                DayCard("JUE", "15")
                DayCard("VIE", "16")
            }

            ProgressSection()

            TaskItem(
                title = "Estudiar Jetpack Compose",
                time = "1 hora",
                completed = true
            )

            TaskItem(
                title = "Practicar layouts",
                time = "45 minutos",
                completed = false
            )

            TaskItem(
                title = "Leer documentación",
                time = "30 minutos",
                completed = false
            )

            MotivationCard()

            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {

                BottomButtons()
            }
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun PreviewTaskScreen() {

    MaterialTheme {
        TaskScreen()
    }
}