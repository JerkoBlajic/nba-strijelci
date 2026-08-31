package org.unizd.rma.blajic.presentation.util

import com.google.gson.JsonParseException
import com.google.gson.stream.MalformedJsonException
import retrofit2.HttpException
import java.io.IOException
import java.net.ConnectException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

fun Throwable.toUserMessage(): String = when (this) {
    is UnknownHostException, is ConnectException ->
        "Nije moguće učitati podatke. Provjerite internetsku vezu i pokušajte ponovno."
    is SocketTimeoutException ->
        "Poslužitelj predugo ne odgovara. Pokušajte ponovno za nekoliko trenutaka."
    is HttpException ->
        "Poslužitelj je vratio grešku. Pokušajte ponovno kasnije."
    is MalformedJsonException, is JsonParseException ->
        "Neispravan odgovor poslužitelja. Pokušajte ponovno kasnije."
    is IOException ->
        "Nije moguće učitati podatke. Provjerite internetsku vezu i pokušajte ponovno."
    else ->
        "Došlo je do neočekivane greške. Pokušajte ponovno."
}
