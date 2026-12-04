package com.example.ecopoint.ui.auth

import android.os.Bundle
import android.util.Patterns
import android.view.MotionEvent
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.ecopoint.R
import com.example.ecopoint.data.model.RegistroRequest
import com.example.ecopoint.data.repository.Resultado
import com.example.ecopoint.data.repository.UsuarioRepository
import com.example.ecopoint.util.KeyboardUtils
import kotlinx.coroutines.launch

class RegistroActivity : AppCompatActivity() {

    private val repo = UsuarioRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        val btnBack = findViewById<ImageButton>(R.id.btnBack)
        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etCp = findViewById<EditText>(R.id.etCp)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnRegistro = findViewById<Button>(R.id.btnRegistro)

        btnBack.setOnClickListener { finish() }

        btnRegistro.setOnClickListener {
            val nombre = etNombre.text.toString().trim()
            val correo = etEmail.text.toString().trim()
            val cp = etCp.text.toString().trim()
            val contrasena = etPassword.text.toString()

            if (nombre.isEmpty()) {
                etNombre.error = "Escribe tu nombre"
                return@setOnClickListener
            }
            if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
                etEmail.error = "Email no válido"
                return@setOnClickListener
            }
            if (cp.length != 5) {
                etCp.error = "El código postal tiene 5 dígitos"
                return@setOnClickListener
            }
            if (contrasena.length < 6) {
                etPassword.error = "Mínimo 6 caracteres"
                return@setOnClickListener
            }

            btnRegistro.isEnabled = false

            lifecycleScope.launch {
                val resultado = repo.registrar(RegistroRequest(nombre, correo, cp, contrasena))
                when (resultado) {
                    is Resultado.Exito -> {
                        Toast.makeText(
                            this@RegistroActivity,
                            "Cuenta creada. Ya puedes iniciar sesión",
                            Toast.LENGTH_LONG
                        ).show()
                        finish()
                    }
                    is Resultado.Error -> {
                        btnRegistro.isEnabled = true
                        Toast.makeText(this@RegistroActivity, resultado.mensaje, Toast.LENGTH_LONG).show()
                    }
                }
            }
        }
    }

    override fun dispatchTouchEvent(ev: MotionEvent): Boolean {
        KeyboardUtils.handleOutsideTouch(this, ev)
        return super.dispatchTouchEvent(ev)
    }
}