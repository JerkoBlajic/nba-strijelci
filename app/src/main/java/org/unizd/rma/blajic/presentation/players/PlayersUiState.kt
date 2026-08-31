package org.unizd.rma.blajic.presentation.players

import org.unizd.rma.blajic.domain.model.NbaPlayer

sealed class PlayersUiState {
    object Loading : PlayersUiState()
    data class Success(val players: List<NbaPlayer>) : PlayersUiState()
    object Empty : PlayersUiState()
    data class Error(val message: String) : PlayersUiState()
}
