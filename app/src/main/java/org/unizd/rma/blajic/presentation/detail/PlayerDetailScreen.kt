package org.unizd.rma.blajic.presentation.detail

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import org.unizd.rma.blajic.domain.model.NbaPlayer
import org.unizd.rma.blajic.presentation.components.ErrorScreen
import org.unizd.rma.blajic.presentation.components.LoadingScreen
import org.unizd.rma.blajic.presentation.util.asPercentage
import org.unizd.rma.blajic.presentation.util.orUnknown
import org.unizd.rma.blajic.presentation.util.toYesNo

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlayerDetailScreen(
    playerId: Int,
    viewModel: PlayerDetailViewModel = viewModel(),
    onBackClick: () -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(playerId) {
        viewModel.loadPlayer(playerId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalji igrača") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Natrag")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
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
                is PlayerDetailUiState.Loading -> LoadingScreen()

                is PlayerDetailUiState.Error -> ErrorScreen(
                    message = state.message,
                    onRetry = { viewModel.loadPlayer(playerId) }
                )

                is PlayerDetailUiState.Success -> PlayerDetailContent(
                    player = state.player,
                    onBackClick = onBackClick
                )
            }
        }
    }
}

@Composable
private fun PlayerDetailContent(
    player: NbaPlayer,
    onBackClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = player.name,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        DetailRow("ID", player.id.toString())
        DetailRow("Ime", player.name)
        DetailRow("Pozicija", player.position.orUnknown())
        DetailRow("Prva sezona", player.debutYear.orUnknown())
        DetailRow("Zadnja sezona", player.finalYear.orUnknown())
        DetailRow("Visina (inči)", player.heightInches.orUnknown())
        DetailRow("Težina (lbs)", player.weightPounds.orUnknown())
        DetailRow("Datum rođenja", player.birthday.orUnknown())
        DetailRow("Fakultet", player.school.orUnknown())
        DetailRow("Kuća slavnih", player.hallOfFame.toYesNo())
        DetailRow("Aktivan", player.active.toYesNo())
        DetailRow("Odigrane utakmice", player.gamesPlayed.orUnknown())
        DetailRow("Poeni po utakmici", player.pointsPerGame.orUnknown())
        DetailRow("Skokovi po utakmici", player.reboundsPerGame.orUnknown())
        DetailRow("Asistencije po utakmici", player.assistsPerGame.orUnknown())
        DetailRow("Šut iz igre", player.fieldGoalPercentage.asPercentage())
        DetailRow("Šut za 3 poena", player.threePointPercentage.asPercentage())
        DetailRow("Slobodna bacanja", player.freeThrowPercentage.asPercentage())
        DetailRow("Efektivni šut iz igre", player.effectiveFieldGoalPercentage.asPercentage())
        DetailRow("PER (indeks učinkovitosti)", player.playerEfficiencyRating.orUnknown())
        DetailRow("Win Shares", player.winShares.orUnknown())

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onBackClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text("Natrag na popis")
        }
    }
}

@Composable
private fun DetailRow(label: String, value: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = label,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.outline
            )
            Text(
                text = value,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
