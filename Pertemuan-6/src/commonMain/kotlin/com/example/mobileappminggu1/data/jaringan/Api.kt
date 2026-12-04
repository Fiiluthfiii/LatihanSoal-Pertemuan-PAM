package com.example.mobileappminggu1.data.jaringan

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

private const val BASE_URL = "https://jsonplaceholder.typicode.com"

fun buatHttpClient(): HttpClient = HttpClient {
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }
}

class Api(private val client: HttpClient) {
    suspend fun ambilSemua(): List<LaporanDto> =
        client.get("$BASE_URL/posts").body()

    suspend fun ambilSatu(id: Int): LaporanDto =
        client.get("$BASE_URL/posts/$id").body()

    suspend fun kirim(laporan: LaporanDto): LaporanDto =
        client.post("$BASE_URL/posts") {
            contentType(ContentType.Application.Json)
            setBody(laporan)
        }.body()
}

fun artiStatus(kode: Int): String = when (kode) {
    in 200..299 -> "Berhasil ($kode)"
    in 300..399 -> "Pengalihan / redirect ($kode)"
    in 400..499 -> "Kesalahan permintaan ($kode)"
    in 500..599 -> "Kesalahan server ($kode)"
    else -> "Status HTTP tidak dikenal ($kode)"
}

fun pesanUntuk(galat: Throwable): String =
    galat.message?.takeIf { it.isNotBlank() } ?: "Tidak dapat terhubung ke server"
