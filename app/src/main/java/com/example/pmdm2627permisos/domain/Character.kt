package com.example.pmdm2627permisos.domain

data class Character(
    val id: CharacterId,
    val name: CharacterName,
    val status: CharacterStatus,
    val imageUrl: ImageUrl
)

@JvmInline
value class CharacterId(val value: Int) {
    init {
        require(value > 0) { "El ID debe ser mayor que 0" }
    }
}

@JvmInline
value class CharacterName(val value: String) {
    init {
        require(value.isNotBlank()) { "El nombre no puede estar vacío" }
    }
}

@JvmInline
value class ImageUrl(val value: String) {
    init {
        require(value.startsWith("http://") || value.startsWith("https://")) {
            "La URL de la imagen debe ser válida"
        }
    }
}

enum class CharacterStatus {
    ALIVE,
    DEAD,
    UNKNOWN
}

