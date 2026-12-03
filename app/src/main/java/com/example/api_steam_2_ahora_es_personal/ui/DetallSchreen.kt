package com.example.api_steam.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.api_steam_2_ahora_es_personal.R
import com.example.api_steam_2_ahora_es_personal.model.Juego
import com.example.api_steam_2_ahora_es_personal.ui.GotyViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetallSchreen(
    juego: Juego,
    viewModel: GotyViewModel
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(text = juego.titulo)
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF5BBBC5),
                    titleContentColor = Color.Black
                ),
                navigationIcon = {
                    IconButton(onClick = { viewModel.volverCatalogo() }) {
                        Image(
                            painter = painterResource(id = R.drawable.outline_arrow_back_2_24),
                            contentDescription = "Volver al catalogo"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            AsyncImage(
                model = juego.imagen,
                contentDescription = "imagen de ${juego.titulo}",
                modifier = Modifier.fillMaxWidth()
            )

            Text(
                text = "Sinopsis",
                style = MaterialTheme.typography.titleLarge
            )

            Text("${juego.sinopsis}")

            Spacer(Modifier.width(8.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ){
                Text(
                    text = "Información General",
                    style = MaterialTheme.typography.titleLarge
                )
                Text("Restirccion de edad: ${juego.restriccion_edad}")
                Text("Genero: ${juego.genero}")
                Text("Duracion media: ${juego.tiempo_juego}")
                Text("Año de salida: ${juego.anyo_salida}")
                Text("Desarrollador: ${juego.desarroyador}")
                Text("Publisher: ${juego.publisher}")
            }

            Spacer(Modifier.width(8.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ){
                Text(
                    text = "Metacritic",
                    style = MaterialTheme.typography.titleLarge
                )
                Text("Nota en Metacritic: ${juego.nota_metacritic}")
                Text("Pagina de Metacritic: ${juego.link_metacritic}")
            }


            Spacer(Modifier.width(8.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ){
                Text(
                    text = "Comprar el titulo",
                    style = MaterialTheme.typography.titleLarge
                )
                Text("Precio: ${juego.precio}")
                Text("Pagina de Steam: ${juego.link_steam}")
            }

        }
    }
}
