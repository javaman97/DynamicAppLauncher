package com.aman.dynamicapplauncher

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun ProgressScreen(innerPadding: PaddingValues, viewModel: ProgressViewModel){
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier.
        fillMaxSize()
            .padding(innerPadding),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "${state.streak} Days \uD83D\uDD25",
            style = MaterialTheme.typography.displayMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                viewModel.updateStreak(state.streak+1)
            }
        ){
            Text("Complete Daily Lesson")

        }

        Spacer(modifier = Modifier.height(14.dp))

        Text("Current Icon: ${state.iconTheme}")
    }
}