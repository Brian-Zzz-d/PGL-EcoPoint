package com.example.ecopoint.ui.residuos

import android.os.Bundle
import android.view.MotionEvent
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.ecopoint.R
import com.example.ecopoint.data.model.Residuo
import com.example.ecopoint.util.KeyboardUtils
import com.example.ecopoint.viewmodel.ResiduoViewModel

class FormResiduoActivity : AppCompatActivity() {

    private val viewModel: ResiduoViewModel by viewModels()

    // AJUSTA esta lista a los valores EXACTOS de "categoria" que tienes en tu base de datos
    private val categorias = listOf(
        "Envases y plásticos", "Papel y cartón", "Vidrio", "Orgánico", "Especiales", "Resto"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form_residuo)

        val btnBack = findViewById<ImageButton>(R.id.btnBack)
        val tvTitulo = findViewById<TextView>(R.id.tvTituloForm)
        val etNombre = findViewById<EditText>(R.id.etNombre)
        val spCategoria = findViewById<Spinner>(R.id.spCategoria)
        val btnGuardar = findViewById<Button>(R.id.btnGuardar)

        spCategoria.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, categorias)

        val id = intent.getIntExtra(EXTRA_ID, -1)
        val editando = id != -1
        if (editando) {
            tvTitulo.text = "Editar residuo"
            etNombre.setText(intent.getStringExtra(EXTRA_NOMBRE).orEmpty())
            val pos = categorias.indexOf(intent.getStringExtra(EXTRA_CATEGORIA))
            if (pos >= 0) spCategoria.setSelection(pos)
        }

        btnBack.setOnClickListener { finish() }

        btnGuardar.setOnClickListener {
            val nombre = etNombre.text.toString().trim()

            if (nombre.length < 2) {
                etNombre.error = "Escribe un nombre de al menos 2 caracteres"
                return@setOnClickListener
            }

            val residuo = Residuo(
                idResiduo = if (editando) id else null,
                nombre = nombre,
                categoria = spCategoria.selectedItem.toString()
            )

            btnGuardar.isEnabled = false

            val alTerminar = { resultado: Result<Residuo> ->
                resultado
                    .onSuccess {
                        Toast.makeText(this, "Guardado", Toast.LENGTH_SHORT).show()
                        finish()
                    }
                    .onFailure {
                        btnGuardar.isEnabled = true
                        Toast.makeText(this, it.message ?: "Error al guardar", Toast.LENGTH_LONG).show()
                    }
                Unit
            }

            if (editando) viewModel.actualizar(id, residuo, alTerminar)
            else viewModel.crear(residuo, alTerminar)
        }
    }

    override fun dispatchTouchEvent(ev: MotionEvent): Boolean {
        KeyboardUtils.handleOutsideTouch(this, ev)
        return super.dispatchTouchEvent(ev)
    }

    companion object {
        const val EXTRA_ID = "id"
        const val EXTRA_NOMBRE = "nombre"
        const val EXTRA_CATEGORIA = "categoria"
        const val EXTRA_CONTENEDOR = "contenedor"
    }
}