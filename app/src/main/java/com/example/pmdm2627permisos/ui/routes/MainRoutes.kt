package com.example.pmdm2627permisos.ui.routes

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable
import kotlin.uuid.Uuid
@Serializable
sealed interface MainRoutes: NavKey {

    @Serializable
    object Home : MainRoutes
    @Serializable
    object Ricky : MainRoutes
    @Serializable
    object Camera1 : MainRoutes
    @Serializable
    object Camera2 : MainRoutes

}
