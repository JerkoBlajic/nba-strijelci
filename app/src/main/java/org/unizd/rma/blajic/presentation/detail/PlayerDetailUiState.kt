package org.unizd.rma.blajic.presentation.detail

import org.unizd.rma.blajic.domain.model.NbaPlayer

sealed class PlayerDetailUiState {
    object Loading : PlayerDetailUiState()
    data class Success(val player: NbaPlayer) : PlayerDetailUiState()
    data class Error(val message: String) : PlayerDetailUiState()
}
