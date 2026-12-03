package com.example.api_steam_2_ahora_es_personal.ui

import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import com.example.api_steam.ui.DetallSchreen

@Composable
fun GotyApp (gotyViewModel: GotyViewModel) {
    Surface{
        val juegoSeleccionado = gotyViewModel.juegoSeleccionado

        if (juegoSeleccionado == null) {
            CatalogoGoty(gotyViewModel)
        } else {
            DetallSchreen(juegoSeleccionado, gotyViewModel)
        }
    }
}