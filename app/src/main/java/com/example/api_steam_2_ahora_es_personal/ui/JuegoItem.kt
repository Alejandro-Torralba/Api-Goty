package com.example.api_steam_2_ahora_es_personal.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.api_steam_2_ahora_es_personal.model.Juego


@Composable
fun JuegoItem (
    juego: Juego,
    onClic: () -> Unit
){
    Card(
        modifier = Modifier.fillMaxWidth().padding(10.dp).clickable{ onClic() },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {

        Column() {
            AsyncImage(
                model = juego.imagen,
                contentDescription = "imagen de ${juego.titulo}",
                modifier = Modifier.fillMaxWidth(0.25f).aspectRatio(0.7f),
                contentScale = ContentScale.Fit
            )

        Spacer(modifier = Modifier.height(12.dp))

            Text(text = juego.titulo,
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center
            )

        Spacer(modifier = Modifier.height(12.dp))

            Text(text = juego.anyo_salida,
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center
            )
        }
    }
}