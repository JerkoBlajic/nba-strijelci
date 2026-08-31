package org.unizd.rma.blajic.data.remote

import org.unizd.rma.blajic.data.remote.dto.NbaPlayerDto
import retrofit2.http.GET
import retrofit2.http.Path

interface NbaApi {

    @GET("players/top/pts/{amount}")
    suspend fun getTopScorers(@Path("amount") amount: Int): List<NbaPlayerDto>
}
