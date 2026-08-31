package org.unizd.rma.blajic.presentation.players

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.unizd.rma.blajic.di.ServiceLocator
import org.unizd.rma.blajic.domain.repository.PlayersRepository
import org.unizd.rma.blajic.presentation.util.toUserMessage

class PlayersViewModel(
    private val repository: PlayersRepository = ServiceLocator.playersRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<PlayersUiState>(PlayersUiState.Loading)
    val uiState = _uiState.asStateFlow()

    init {
        loadPlayers()
    }

    fun loadPlayers() {
        viewModelScope.launch {
            _uiState.value = PlayersUiState.Loading
            repository.getTopScorers(PlayersRepository.DEFAULT_PLAYER_COUNT)
                .onSuccess { players ->
                    _uiState.value = if (players.isEmpty()) {
                        PlayersUiState.Empty
                    } else {
                        PlayersUiState.Success(players)
                    }
                }
                .onFailure { error ->
                    _uiState.value = PlayersUiState.Error(error.toUserMessage())
                }
        }
    }
}
