package com.example.ecopoint.ui.auth

import android.content.Intent
import android.os.Bundle
import android.view.MotionEvent
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.ecopoint.MainActivity
import com.example.ecopoint.R
import com.example.ecopoint.data.repository.Resultado
import com.example.ecopoint.data.repository.UsuarioRepository
import com.example.ecopoint.util.KeyboardUtils
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {

    private val repo = UsuarioRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val tvGoToRegister = findViewById<TextView>(R.id.tvGoToRegister)

        btnLogin.setOnClickListener {
            val correo = etEmail.text.toString().trim()
            val contrasena = etPassword.text.toString()

            if (correo.isEmpty() || contrasena.isEmpty()) {
                Toast.makeText(this, "Rellena todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            btnLogin.isEnabled = false

            lifecycleScope.launch {
                when (val resultado = repo.iniciarSesion(correo, contrasena)) {
                    is Resultado.Exito -> {
                        startActivity(Intent(this@LoginActivity, MainActivity::class.java))
                        finish()
                    }
                    is Resultado.Error -> {
                        btnLogin.isEnabled = true
                        Toast.makeText(this@LoginActivity, resultado.mensaje, Toast.LENGTH_LONG).show()
                    }
                }
            }
        }

        tvGoToRegister.setOnClickListener {
            startActivity(Intent(this, RegistroActivity::class.java))
        }
    }

    override fun dispatchTouchEvent(ev: MotionEvent): Boolean {
        KeyboardUtils.handleOutsideTouch(this, ev)
        return super.dispatchTouchEvent(ev)
    }
}