package org.unizd.rma.blajic.domain.repository

import org.unizd.rma.blajic.domain.model.NbaPlayer

interface PlayersRepository {

    suspend fun getTopScorers(amount: Int): Result<List<NbaPlayer>>

    fun getCachedPlayer(id: Int): NbaPlayer?

    companion object {
        const val DEFAULT_PLAYER_COUNT = 200
    }
}
