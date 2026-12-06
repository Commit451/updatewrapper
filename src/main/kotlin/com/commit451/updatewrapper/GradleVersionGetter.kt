package com.commit451.updatewrapper

import groovy.json.JsonSlurper
import okhttp3.OkHttpClient
import okhttp3.Request

object GradleVersionGetter {

    private val client by lazy {
        OkHttpClient()
    }

    private val request by lazy {
        Request.Builder()
                .url("https://services.gradle.org/versions/current")
                .build()
    }

    fun version(): String? {
        client.newCall(request).execute().use { response ->
            if (!response.isSuccessful) return null
            val body = response.body()?.string() ?: return null
            val metadata = JsonSlurper().parseText(body) as? Map<*, *> ?: return null
            return metadata["version"] as? String
        }
    }
}