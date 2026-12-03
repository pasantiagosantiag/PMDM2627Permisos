package com.example.pmdm2627permisos.infraestructure

import com.example.pmdm2627permisos.domain.CharacterId
import com.example.pmdm2627permisos.domain.CharacterName
import com.example.pmdm2627permisos.domain.CharacterStatus
import com.example.pmdm2627permisos.domain.ImageUrl

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CharacterDto(
    @SerialName("id") val id: Int? = null,
    @SerialName("name") val name: String? = null,
    @SerialName("status") val status: String? = null,
    @SerialName("image") val image: String? = null
)

fun CharacterDto.toDomain(): com.example.pmdm2627permisos.domain.Character  {
    val id = CharacterId(requireNotNull(id) { "Falta el ID en el JSON" })
    val name = CharacterName(requireNotNull(name) { "Falta el nombre en el JSON" })
    val image = ImageUrl(requireNotNull(image) { "Falta la URL de imagen en el JSON" })

    val status = when (status?.trim()?.lowercase()) {
        "alive" -> CharacterStatus.ALIVE
        "dead" -> CharacterStatus.DEAD
        else -> CharacterStatus.UNKNOWN
    }

    return com.example.pmdm2627permisos.domain.Character(
        id = id,
        name = name,
        status = status,
        imageUrl = image
    )
}