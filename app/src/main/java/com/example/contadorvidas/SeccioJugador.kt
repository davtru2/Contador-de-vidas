package com.example.contadorvidas

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val BotoTonalColors
    @Composable
    get() = ButtonDefaults.filledTonalButtonColors(
        containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
    )

@Composable
fun SeccioJugador(
    numero: Int,
    vides: Int,
    veri: Int,
    onSumarVida: () -> Unit,
    onRestarVida: () -> Unit,
    onSumarVeri: () -> Unit,
    onRestarVeri: () -> Unit,
    modifier: Modifier = Modifier
) {
    val esHoritzontal = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE
    val midaCor = if (esHoritzontal) 26.dp else 32.dp

    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(if (esHoritzontal) 4.dp else 8.dp)
        ) {
            Row(modifier = Modifier.fillMaxSize()) {
                Column(
                    modifier = Modifier.fillMaxHeight().weight(1f),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (numero == 1) {
                        FilledTonalButton(
                            onClick = onSumarVeri,
                            modifier = Modifier.fillMaxWidth().weight(1f)
                                .semantics { contentDescription = "Sumar verí al jugador $numero" },
                            shape = RoundedCornerShape(10.dp),
                            colors = BotoTonalColors,
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Text("P+", color = Color(0xFF2E7D32))
                        }
                        FilledTonalButton(
                            onClick = onSumarVida,
                            modifier = Modifier.fillMaxWidth().weight(4f),
                            shape = RoundedCornerShape(10.dp),
                            colors = BotoTonalColors,
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.ic_favorite),
                                contentDescription = "Sumar vida al jugador $numero",
                                tint = Color(0xFFC62828),
                                modifier = Modifier.size(midaCor)
                            )
                        }
                    } else {
                        FilledTonalButton(
                            onClick = onSumarVida,
                            modifier = Modifier.fillMaxWidth().weight(4f),
                            shape = RoundedCornerShape(10.dp),
                            colors = BotoTonalColors,
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.ic_favorite),
                                contentDescription = "Sumar vida al jugador $numero",
                                tint = Color(0xFFC62828),
                                modifier = Modifier.size(midaCor)
                            )
                        }
                        FilledTonalButton(
                            onClick = onSumarVeri,
                            modifier = Modifier.fillMaxWidth().weight(1f)
                                .semantics { contentDescription = "Sumar verí al jugador $numero" },
                            shape = RoundedCornerShape(10.dp),
                            colors = BotoTonalColors,
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Text("P+", color = Color(0xFF2E7D32))
                        }
                    }
                }
                Column(
                    modifier = Modifier.fillMaxHeight().weight(3f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        "$vides/$veri",
                        fontSize = if (esHoritzontal) 30.sp else 32.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Column(
                    modifier = Modifier.fillMaxHeight().weight(1f),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (numero == 1) {
                        FilledTonalButton(
                            onClick = onRestarVeri,
                            enabled = veri > 0,
                            modifier = Modifier.fillMaxWidth().weight(1f)
                                .semantics { contentDescription = "Restar verí al jugador $numero" },
                            shape = RoundedCornerShape(10.dp),
                            colors = BotoTonalColors,
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Text("P-", color = Color(0xFF2E7D32))
                        }
                        FilledTonalButton(
                            onClick = onRestarVida,
                            enabled = vides > 0,
                            modifier = Modifier.fillMaxWidth().weight(4f),
                            shape = RoundedCornerShape(10.dp),
                            colors = BotoTonalColors,
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.ic_favorite_border),
                                contentDescription = "Restar vida al jugador $numero",
                                tint = Color(0xFFC62828),
                                modifier = Modifier.size(midaCor)
                            )
                        }
                    } else {
                        FilledTonalButton(
                            onClick = onRestarVida,
                            enabled = vides > 0,
                            modifier = Modifier.fillMaxWidth().weight(4f),
                            shape = RoundedCornerShape(10.dp),
                            colors = BotoTonalColors,
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.ic_favorite_border),
                                contentDescription = "Restar vida al jugador $numero",
                                tint = Color(0xFFC62828),
                                modifier = Modifier.size(midaCor)
                            )
                        }
                        FilledTonalButton(
                            onClick = onRestarVeri,
                            enabled = veri > 0,
                            modifier = Modifier.fillMaxWidth().weight(1f)
                                .semantics { contentDescription = "Restar verí al jugador $numero" },
                            shape = RoundedCornerShape(10.dp),
                            colors = BotoTonalColors,
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Text("P-", color = Color(0xFF2E7D32))
                        }
                    }
                }
            }
        }
    }
}