package dev.terry1921.avatest.data.remote.interceptor

import android.content.res.AssetManager
import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.Protocol
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody
import timber.log.Timber

internal class MyInterceptor(
    private val assets: AssetManager
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val path = request.url.encodedPath

        if (request.method == "GET" && path.startsWith("/api/costumer/form")) {
            val json = assets.open("getRegistrationfieldsResponse.json")
                .bufferedReader()
                .use { it.readText() }
            val body = json.toResponseBody(
                contentType = "application/json".toMediaTypeOrNull()
            )

            Timber.tag("Retrofit").d("body -> $json")

            return Response.Builder()
                .code(200)
                .message(json)
                .request(request)
                .protocol(Protocol.HTTP_1_1)
                .body(body)
                .addHeader("content-type", "application/json")
                .build()
        }
        return chain.proceed(request)
    }

}