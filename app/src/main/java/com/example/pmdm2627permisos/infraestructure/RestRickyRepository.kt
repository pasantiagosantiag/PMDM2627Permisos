package com.example.pmdm2627permisos.infraestructure

import com.example.pmdm2627permisos.domain.Character
import com.example.pmdm2627permisos.domain.RickyRepository
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.http.ContentType.Application.Json
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

class RestRickyRepository: RickyRepository {
    private val items: MutableStateFlow<List<Character>> = MutableStateFlow(listOf())
    private val repositoryScope = CoroutineScope(Dispatchers.Default + SupervisorJob())
    private val client = HttpClient() {
        install(ContentNegotiation) {
            json(Json {
ignoreUnknownKeys=true
            })
        }
    }
    override  fun getAll(): StateFlow<List<Character>> {
        if (items.value.isEmpty()) {
            refresh()
        }
        return items.asStateFlow()
    }

    override fun refresh() {
            //se ejecuta en una corrutina
            repositoryScope.launch {
                try {
                    val host="https://rickandmortyapi.com/api/character" //localhost
                    val res:CharacterResponseDto=client.get(host).body()
                    items.update { res.results.map { it.toDomain() } }
                } catch (e: Exception) {
                    println("Ocurrió un error en la petición: ${e.message}")
                } finally {
                    client.close()
                }
            }
        }
}

@kotlinx.serialization.Serializable
data class CharacterResponseDto(
    @SerialName("info") val info: PageInfoDto? = null,
    @SerialName("results") val results: List<CharacterDto> = emptyList()
)

@Serializable
data class PageInfoDto(
    @SerialName("count") val count: Int? = null,
    @SerialName("pages") val pages: Int? = null,
    @SerialName("next") val next: String? = null,
    @SerialName("prev") val prev: String? = null
)