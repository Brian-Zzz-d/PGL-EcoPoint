package com.example.ecopoint

import android.content.Intent
import android.os.Bundle
import android.view.MotionEvent
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.ecopoint.ui.detalle.DetalleResiduoActivity
import com.example.ecopoint.ui.residuos.FormResiduoActivity
import com.example.ecopoint.ui.residuos.ResiduoAdapter
import com.example.ecopoint.util.KeyboardUtils
import com.example.ecopoint.viewmodel.ResiduoViewModel
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private val viewModel: ResiduoViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etBuscar = findViewById<EditText>(R.id.etBuscar)
        val btnBuscar = findViewById<Button>(R.id.btnBuscar)
        val chipGroup = findViewById<ChipGroup>(R.id.chipGroup)
        val tvResultados = findViewById<TextView>(R.id.tvResultados)
        val rvResiduos = findViewById<RecyclerView>(R.id.rvResiduos)
        val fabAdd = findViewById<FloatingActionButton>(R.id.fabAdd)

        val adapter = ResiduoAdapter { r ->
            val intent = Intent(this, DetalleResiduoActivity::class.java).apply {
                putExtra(DetalleResiduoActivity.EXTRA_ID, r.idResiduo ?: -1)
                putExtra(DetalleResiduoActivity.EXTRA_NOMBRE, r.nombre)
                putExtra(DetalleResiduoActivity.EXTRA_CATEGORIA, r.categoria)
                putExtra(DetalleResiduoActivity.EXTRA_CONTENEDOR, r.contenedor)
            }
            startActivity(intent)
        }
        rvResiduos.layoutManager = LinearLayoutManager(this)
        rvResiduos.adapter = adapter

        viewModel.residuos.observe(this) { lista ->
            adapter.submitList(lista)
            tvResultados.text = "${lista.size} resultados"
        }
        viewModel.error.observe(this) { mensaje ->
            if (mensaje != null) Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show()
        }

        btnBuscar.setOnClickListener {
            viewModel.buscar(etBuscar.text.toString())
        }

        chipGroup.setOnCheckedStateChangeListener { grupo, ids ->
            val chip = ids.firstOrNull()?.let { grupo.findViewById<Chip>(it) }
            viewModel.filtrarCategoria(chip?.text?.toString() ?: "Todos")
        }

        fabAdd.setOnClickListener {
            startActivity(Intent(this, FormResiduoActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.cargar()
    }

    override fun dispatchTouchEvent(ev: MotionEvent): Boolean {
        KeyboardUtils.handleOutsideTouch(this, ev)
        return super.dispatchTouchEvent(ev)
    }
}