package org.unizd.rma.blajic.di

import org.unizd.rma.blajic.data.remote.RetrofitClient
import org.unizd.rma.blajic.data.repository.PlayersRepositoryImpl
import org.unizd.rma.blajic.domain.repository.PlayersRepository

object ServiceLocator {

    val playersRepository: PlayersRepository by lazy {
        PlayersRepositoryImpl(RetrofitClient.api)
    }
}
