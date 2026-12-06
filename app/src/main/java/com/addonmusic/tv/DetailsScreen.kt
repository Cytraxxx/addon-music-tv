package com.addonmusic.tv

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.tv.material3.Button
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.Text
import kotlinx.coroutines.launch

@Composable
fun DetailsScreen(
    item: MetaPreview,
    client: AddonClient,
    manifestUrl: String
) {
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = item.name, style = MaterialTheme.typography.headlineLarge)
        Text(text = "Type: ${item.type}", style = MaterialTheme.typography.bodyLarge)
        Button(
            onClick = {
                scope.launch {
                    val streams = client.fetchStreams(manifestUrl, item.type, item.id)
                    // Implement player navigation here
                }
            },
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Text(text = "Play Stream")
        }
    }
}
