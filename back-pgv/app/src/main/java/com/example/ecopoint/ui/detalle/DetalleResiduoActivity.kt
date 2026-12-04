package com.example.ecopoint.ui.detalle

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.ecopoint.R
import com.example.ecopoint.ui.residuos.FormResiduoActivity
import com.example.ecopoint.viewmodel.ResiduoViewModel

class DetalleResiduoActivity : ComponentActivity() {

    private val viewModel: ResiduoViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val id = intent.getIntExtra(EXTRA_ID, -1)
        val nombre = intent.getStringExtra(EXTRA_NOMBRE).orEmpty()
        val categoria = intent.getStringExtra(EXTRA_CATEGORIA).orEmpty()
        val contenedor = intent.getStringExtra(EXTRA_CONTENEDOR).orEmpty()

        setContent {
            MaterialTheme {
                DetalleResiduoScreen(
                    nombre = nombre,
                    categoria = categoria,
                    contenedor = contenedor,
                    onBack = { finish() },
                    onEdit = {
                        val intent = Intent(this, FormResiduoActivity::class.java).apply {
                            putExtra(FormResiduoActivity.EXTRA_ID, id)
                            putExtra(FormResiduoActivity.EXTRA_NOMBRE, nombre)
                            putExtra(FormResiduoActivity.EXTRA_CATEGORIA, categoria)
                            putExtra(FormResiduoActivity.EXTRA_CONTENEDOR, contenedor)
                        }
                        startActivity(intent)
                        finish()
                    },
                    onDelete = {
                        viewModel.borrar(id) { resultado ->
                            resultado
                                .onSuccess {
                                    Toast.makeText(this, "Residuo eliminado", Toast.LENGTH_SHORT).show()
                                    finish()
                                }
                                .onFailure {
                                    Toast.makeText(this, it.message ?: "Error al eliminar", Toast.LENGTH_LONG).show()
                                }
                        }
                    }
                )
            }
        }
    }

    companion object {
        const val EXTRA_ID = "id"
        const val EXTRA_NOMBRE = "nombre"
        const val EXTRA_CATEGORIA = "categoria"
        const val EXTRA_CONTENEDOR = "contenedor"
    }
}

private fun colorContenedor(contenedor: String): Color = when (contenedor.trim().lowercase()) {
    "amarillo" -> Color(0xFFFBC02D)
    "azul" -> Color(0xFF1976D2)
    "verde" -> Color(0xFF2E7D32)
    "marrón", "marron" -> Color(0xFF6D4C41)
    "gris" -> Color(0xFF757575)
    else -> Color(0xFF9E9E9E)
}

private fun colorTexto(contenedor: String): Color =
    if (contenedor.trim().equals("amarillo", ignoreCase = true)) Color.Black else Color.White

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleResiduoScreen(
    nombre: String,
    categoria: String,
    contenedor: String,
    onBack: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    var mostrarDialogo by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalle del residuo") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            painter = painterResource(R.drawable.ic_arrow_back),
                            contentDescription = "Volver"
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
                .padding(24.dp)
        ) {
            Text(text = nombre, style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = categoria, style = MaterialTheme.typography.bodyLarge)

            Spacer(modifier = Modifier.height(24.dp))

            Text(text = "¿Dónde lo tiro?", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "Contenedor ", style = MaterialTheme.typography.bodyLarge)
                Text(
                    text = contenedor,
                    color = colorTexto(contenedor),
                    modifier = Modifier
                        .background(colorContenedor(contenedor), RoundedCornerShape(50))
                        .padding(horizontal = 14.dp, vertical = 6.dp)
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            OutlinedButton(
                onClick = onEdit,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Editar residuo")
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = { mostrarDialogo = true },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error
                )
            ) {
                Text("Eliminar residuo")
            }
        }
    }

    if (mostrarDialogo) {
        AlertDialog(
            onDismissRequest = { mostrarDialogo = false },
            title = { Text("Eliminar residuo") },
            text = { Text("¿Seguro que quieres eliminar \"$nombre\"? Esta acción no se puede deshacer.") },
            confirmButton = {
                TextButton(onClick = {
                    mostrarDialogo = false
                    onDelete()
                }) { Text("Eliminar") }
            },
            dismissButton = {
                TextButton(onClick = { mostrarDialogo = false }) { Text("Cancelar") }
            }
        )
    }
}