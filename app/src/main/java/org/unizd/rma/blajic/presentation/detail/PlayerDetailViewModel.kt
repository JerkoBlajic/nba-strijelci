package org.unizd.rma.blajic.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.unizd.rma.blajic.di.ServiceLocator
import org.unizd.rma.blajic.domain.repository.PlayersRepository
import org.unizd.rma.blajic.presentation.util.toUserMessage

class PlayerDetailViewModel(
    private val repository: PlayersRepository = ServiceLocator.playersRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<PlayerDetailUiState>(PlayerDetailUiState.Loading)
    val uiState = _uiState.asStateFlow()

    fun loadPlayer(id: Int) {
        val cached = repository.getCachedPlayer(id)
        if (cached != null) {
            _uiState.value = PlayerDetailUiState.Success(cached)
            return
        }

        viewModelScope.launch {
            _uiState.value = PlayerDetailUiState.Loading
            repository.getTopScorers(PlayersRepository.DEFAULT_PLAYER_COUNT)
                .onSuccess { players ->
                    val player = players.firstOrNull { it.id == id }
                    _uiState.value = if (player != null) {
                        PlayerDetailUiState.Success(player)
                    } else {
                        PlayerDetailUiState.Error(
                            "Podaci o igraču nisu dostupni. Vratite se na popis i pokušajte ponovno."
                        )
                    }
                }
                .onFailure { error ->
                    _uiState.value = PlayerDetailUiState.Error(error.toUserMessage())
                }
        }
    }
}
