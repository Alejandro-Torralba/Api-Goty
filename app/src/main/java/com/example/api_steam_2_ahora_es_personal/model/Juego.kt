package com.example.api_steam_2_ahora_es_personal.model

import kotlinx.serialization.Serializable

@Serializable
data class Juego (
    val id: Long,
    val created_at: String,
    val titulo: String,
    val imagen: String,
    val anyo_salida: String,
    val nota_metacritic: String,
    val link_metacritic: String,
    val precio: String,
    val link_steam: String,
    val desarroyador: String,
    val publisher: String,
    val sinopsis: String,
    val genero: String,
    val tiempo_juego: String,
    val restriccion_edad: String
)