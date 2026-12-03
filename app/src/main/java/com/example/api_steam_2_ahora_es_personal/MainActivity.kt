package com.example.api_steam_2_ahora_es_personal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.api_steam_2_ahora_es_personal.ui.GotyApp
import com.example.api_steam_2_ahora_es_personal.ui.GotyViewModel
import com.example.api_steam_2_ahora_es_personal.ui.theme.APISTEAM2AHORAESPERSONALTheme
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest

val supabase = createSupabaseClient(
    supabaseUrl = "https://chqrxtzoqzjbdskeszyf.supabase.co",
    supabaseKey = "sb_publishable_4l38HDIXXOBHXOMWtMGSUQ_KMWgC5HR"
) {
    install(Postgrest)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            APISTEAM2AHORAESPERSONALTheme {
                val gotyViewModel: GotyViewModel = viewModel()

                LaunchedEffect(Unit) {
                    gotyViewModel.cargarLista()
                }

                GotyApp(gotyViewModel)
            }
        }
    }
}

