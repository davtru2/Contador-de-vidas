package com.example.contadorvidas

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComptadorBarraSuperior() {
    TopAppBar(
        title = { Text("Vides", color = Color.White) },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color(0xFF283593)
        )
    )
}

@Composable
fun ComptadorApp() {
    var vides1 by rememberSaveable { mutableStateOf(20) }
    var veri1 by rememberSaveable { mutableStateOf(0) }
    var vides2 by rememberSaveable { mutableStateOf(20) }
    var veri2 by rememberSaveable { mutableStateOf(0) }

    val esHoritzontal = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = { ComptadorBarraSuperior() },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    vides1 = 20
                    veri1 = 0
                    vides2 = 20
                    veri2 = 0
                }
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_restart_alt),
                    contentDescription = "Reiniciar partida"
                )
            }
        },
        containerColor = MaterialTheme.colorScheme.surface
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(
                    horizontal = if (esHoritzontal) 6.dp else 8.dp,
                    vertical = if (esHoritzontal) 2.dp else 4.dp
                )
                .padding(bottom = 72.dp),
            verticalArrangement = Arrangement.spacedBy(if (esHoritzontal) 4.dp else 6.dp)
        ) {
            SeccioJugador(
                numero = 1,
                vides = vides1,
                veri = veri1,
                onSumarVida = { vides1++ },
                onRestarVida = { vides1-- },
                onSumarVeri = { veri1++ },
                onRestarVeri = { veri1-- },
                modifier = Modifier.fillMaxWidth().weight(6f)
            )

            FilledTonalButton(
                colors = BotoTonalColors,
                onClick = {
                    vides2--
                    vides1++
                },
                enabled = vides2 > 0,
                shape = RoundedCornerShape(10.dp),
                contentPadding = PaddingValues(0.dp),
                modifier = Modifier.fillMaxWidth().weight(1f)
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_arrow_upward),
                    contentDescription = "Passar vida del jugador 2 al jugador 1",
                    tint = Color(0xFFC62828),
                    modifier = Modifier.size(if (esHoritzontal) 24.dp else 30.dp)
                )
            }

            FilledTonalButton(
                colors = BotoTonalColors,
                onClick = {
                    vides1--
                    vides2++
                },
                enabled = vides1 > 0,
                shape = RoundedCornerShape(10.dp),
                contentPadding = PaddingValues(0.dp),
                modifier = Modifier.fillMaxWidth().weight(1f)
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_arrow_downward),
                    contentDescription = "Passar vida del jugador 1 al jugador 2",
                    tint = Color(0xFFC62828),
                    modifier = Modifier.size(if (esHoritzontal) 24.dp else 30.dp)
                )
            }

            SeccioJugador(
                numero = 2,
                vides = vides2,
                veri = veri2,
                onSumarVida = { vides2++ },
                onRestarVida = { vides2-- },
                onSumarVeri = { veri2++ },
                onRestarVeri = { veri2-- },
                modifier = Modifier.fillMaxWidth().weight(6f)
            )
        }
    }
}