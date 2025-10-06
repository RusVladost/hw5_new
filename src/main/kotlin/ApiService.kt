// ApiService.kt
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json

object ApiService {
    private val client = HttpClient {
        install(ContentNegotiation) {
            json(Json { ignoreUnknownKeys = true })
        }
        install(HttpTimeout) {
            requestTimeoutMillis = 10_000 // 10 секунд
            connectTimeoutMillis = 5_000
            socketTimeoutMillis = 10_000
        }
    }

    suspend fun fetchUniversities(country: String): List<University> {
        val encodedCountry = country.replace(" ", "%20")
        val url = "http://universities.hipolabs.com/search?country=$encodedCountry"

        try {
            return client.get(url).body()
        } catch (e: Exception) {
            println("Ошибка при загрузке данных: ${e.message}")
            return emptyList()
        }
    }
}