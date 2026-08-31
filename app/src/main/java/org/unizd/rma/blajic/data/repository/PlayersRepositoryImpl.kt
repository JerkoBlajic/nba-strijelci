package org.unizd.rma.blajic.data.repository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.unizd.rma.blajic.data.mappers.toDomain
import org.unizd.rma.blajic.data.remote.NbaApi
import org.unizd.rma.blajic.domain.model.NbaPlayer
import org.unizd.rma.blajic.domain.repository.PlayersRepository

class PlayersRepositoryImpl(private val api: NbaApi) : PlayersRepository {

    private var cachedPlayers: List<NbaPlayer> = emptyList()

    override suspend fun getTopScorers(amount: Int): Result<List<NbaPlayer>> =
        withContext(Dispatchers.IO) {
            runCatching {
                val players = api.getTopScorers(amount).map { it.toDomain() }
                cachedPlayers = players
                players
            }
        }

    override fun getCachedPlayer(id: Int): NbaPlayer? =
        cachedPlayers.firstOrNull { it.id == id }
}
