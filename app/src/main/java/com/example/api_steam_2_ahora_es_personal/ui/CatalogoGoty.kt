package com.example.api_steam_2_ahora_es_personal.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.api_steam_2_ahora_es_personal.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatalogoGoty(gotyViewModel: GotyViewModel) {

    Scaffold(
        modifier = Modifier.fillMaxWidth(),
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "Guanyadors de els premis SPIKE/GOTY")
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFF18F43),
                    titleContentColor = Color.Black
                ),
                navigationIcon = {
                    IconButton(onClick = {}) {
                        Image(
                            painter = painterResource(id = R.drawable.outline_settings_24),
                            contentDescription = "Icono de ajustes"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .padding(innerPadding)
                .padding(5.dp)
        ) {
            items(
                items = gotyViewModel.juegos,
                key = { it.id }
            ) { juego ->
                JuegoItem(juego) {
                    gotyViewModel.seleccionarJuego(juego)
                }
            }
        }
    }
}
