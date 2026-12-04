package com.example.ecopoint.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecopoint.data.model.Residuo
import com.example.ecopoint.data.repository.ResiduoRepository
import kotlinx.coroutines.launch

class ResiduoViewModel : ViewModel() {

    private val repo = ResiduoRepository()

    private var todos: List<Residuo> = emptyList()
    private var texto = ""
    private var categoria = "Todos"

    private val _residuos = MutableLiveData<List<Residuo>>()
    val residuos: LiveData<List<Residuo>> = _residuos

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    fun cargar() {
        viewModelScope.launch {
            repo.listar()
                .onSuccess { todos = it; aplicarFiltros() }
                .onFailure { _error.value = it.message }
        }
    }

    fun buscar(t: String) {
        texto = t
        aplicarFiltros()
    }

    fun filtrarCategoria(c: String) {
        categoria = c
        aplicarFiltros()
    }

    private fun aplicarFiltros() {
        _residuos.value = todos.filter {
            val okCategoria = categoria == "Todos" || it.categoria.contains(categoria, ignoreCase = true)
            val okTexto = texto.isBlank() || it.nombre.contains(texto.trim(), ignoreCase = true)
            okCategoria && okTexto
        }
    }

    fun crear(r: Residuo, alTerminar: (Result<Residuo>) -> Unit) {
        viewModelScope.launch { alTerminar(repo.crear(r)) }
    }

    fun actualizar(id: Int, r: Residuo, alTerminar: (Result<Residuo>) -> Unit) {
        viewModelScope.launch { alTerminar(repo.actualizar(id, r)) }
    }

    fun borrar(id: Int, alTerminar: (Result<Unit>) -> Unit) {
        viewModelScope.launch { alTerminar(repo.borrar(id)) }
    }
}