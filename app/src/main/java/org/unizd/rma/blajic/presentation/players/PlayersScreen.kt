package org.unizd.rma.blajic.presentation.players

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import org.unizd.rma.blajic.domain.model.NbaPlayer
import org.unizd.rma.blajic.presentation.components.EmptyScreen
import org.unizd.rma.blajic.presentation.components.ErrorScreen
import org.unizd.rma.blajic.presentation.components.LoadingScreen
import org.unizd.rma.blajic.presentation.components.PlayersList

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlayersScreen(
    viewModel: PlayersViewModel = viewModel(),
    onPlayerClick: (NbaPlayer) -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("NBA strijelci") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when (val state = uiState) {
                is PlayersUiState.Loading -> LoadingScreen()

                is PlayersUiState.Success -> PlayersList(
                    players = state.players,
                    onPlayerClick = onPlayerClick
                )

                is PlayersUiState.Empty -> EmptyScreen()

                is PlayersUiState.Error -> ErrorScreen(
                    message = state.message,
                    onRetry = viewModel::loadPlayers
                )
            }
        }
    }
}
