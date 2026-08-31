package org.unizd.rma.blajic.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.unizd.rma.blajic.domain.model.NbaPlayer

@Composable
fun PlayersList(
    players: List<NbaPlayer>,
    onPlayerClick: (NbaPlayer) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        items(players, key = { it.id }) { player ->
            PlayerCard(
                player = player,
                onClick = { onPlayerClick(player) }
            )
        }
    }
}
