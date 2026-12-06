package com.addonmusic.tv

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.tv.material3.Card
import androidx.tv.material3.CircularProgressIndicator
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.Text

@Composable
fun MainScreen(viewModel: AddonViewModel) {
    val state by viewModel.uiState.collectAsState()

    Box(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        when (val finalState = state) {
            is UiState.Idle -> {
                Text(text = "Ready to load catalog", style = MaterialTheme.typography.bodyLarge)
            }
            is UiState.Loading -> {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            }
            is UiState.Success -> {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(4)
                ) {
                    items(finalState.items) { item ->
                        Card(
                            onClick = { },
                            modifier = Modifier.padding(8.dp)
                        ) {
                            Box(modifier = Modifier.padding(16.dp)) {
                                Text(text = item.name)
                            }
                        }
                    }
                }
            }
            is UiState.Error -> {
                Text(text = finalState.message, color = MaterialTheme.colorScheme.error)
            }
        }
    }
}
