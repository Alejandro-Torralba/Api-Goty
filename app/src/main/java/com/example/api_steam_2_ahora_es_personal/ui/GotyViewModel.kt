package com.example.api_steam_2_ahora_es_personal.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.api_steam_2_ahora_es_personal.model.Juego
import com.example.api_steam_2_ahora_es_personal.supabase
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.launch

class GotyViewModel : ViewModel() {

    var juegos: List<Juego> by mutableStateOf(listOf())
        private set

    var juegoSeleccionado: Juego? by mutableStateOf(null)
        private set

    private var iniciado = false

    fun iniciar() {
        if (!iniciado) {
            iniciado = true
            cargarLista()
        }
    }

    fun cargarLista() {
        viewModelScope.launch {
            juegos = supabase.from("ganadores-goty").select().decodeList<Juego>()
        }
    }

    fun seleccionarJuego(juego: Juego) {
        juegoSeleccionado = juego
    }

    fun volverCatalogo() {
        juegoSeleccionado = null
    }
}