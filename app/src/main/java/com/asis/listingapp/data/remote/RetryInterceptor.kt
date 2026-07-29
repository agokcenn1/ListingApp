package com.asis.listingapp.data.remote

import okhttp3.Interceptor
import okhttp3.Response

class RetryInterceptor (
    private val maxRetries: Int=3
): Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        var response = chain.proceed(request)
        var tryCount = 0

        while (response.code == 429 && tryCount < maxRetries) {
            tryCount++
            response.close()
            try {
                Thread.sleep(1000L * tryCount)
            } catch (e: InterruptedException) {
                Thread.currentThread().interrupt()
            }
            response = chain.proceed(request)
        }

        return response
    }
}
