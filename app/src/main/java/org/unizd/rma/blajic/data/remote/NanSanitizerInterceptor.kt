package org.unizd.rma.blajic.data.remote

import okhttp3.Interceptor
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody

class NanSanitizerInterceptor : Interceptor {

    private val invalidNumberRegex = Regex(""":\s*(NaN|-?Infinity)\b""")

    override fun intercept(chain: Interceptor.Chain): Response {
        val response = chain.proceed(chain.request())
        val body = response.body ?: return response

        val original = body.string()
        val sanitized = original.replace(invalidNumberRegex, ":null")

        return response.newBuilder()
            .body(sanitized.toResponseBody(body.contentType()))
            .build()
    }
}
