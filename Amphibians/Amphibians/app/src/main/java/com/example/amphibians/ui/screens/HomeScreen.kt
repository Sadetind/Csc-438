package com.example.amphibians.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

@Composable
fun HomeScreen(uiState: AmphibiansUiState, padding: PaddingValues) {
    val modifier = Modifier.padding(padding)
    when (uiState) {
        is AmphibiansUiState.Loading -> Text("Loading", modifier)
        is AmphibiansUiState.Error -> Text("Error", modifier)
        is AmphibiansUiState.Success ->
            LazyColumn(modifier) {
                items(uiState.amphibians) {
                    Column(Modifier.padding(16.dp)) {
                        Text("${it.name} (${it.type})")
                        AsyncImage(
                            model = it.imgSrc,
                            contentDescription = it.name,
                            modifier = Modifier.fillMaxWidth(),
                            contentScale = ContentScale.FillWidth
                        )
                        Text(it.description)
                    }
                }
            }
    }
}
