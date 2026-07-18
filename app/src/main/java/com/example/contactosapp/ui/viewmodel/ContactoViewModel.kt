package com.example.contactosapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.contactosapp.data.model.Contacto
import com.example.contactosapp.data.repository.ContactoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ContactoViewModel(
    private val repository: ContactoRepository = ContactoRepository()
) : ViewModel() {

    private val _contactos = MutableStateFlow<List<Contacto>>(emptyList())
    val contactos: StateFlow<List<Contacto>> = _contactos

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private val _successMessage = MutableStateFlow<String?>(null)
    val successMessage: StateFlow<String?> = _successMessage

    init {
        cargarContactos()
    }

    fun cargarContactos() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            val result = repository.obtenerContactos()
            result.fold(
                onSuccess = { _contactos.value = it },
                onFailure = { _error.value = it.message }
            )

            _isLoading.value = false
        }
    }

    fun crearContacto(contacto: Contacto) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            _successMessage.value = null

            val result = repository.crearContacto(contacto)
            result.fold(
                onSuccess = {
                    _successMessage.value = "Contacto creado exitosamente"
                    cargarContactos()
                },
                onFailure = { _error.value = it.message }
            )

            _isLoading.value = false
        }
    }

    fun actualizarContacto(id: Int, contacto: Contacto) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            _successMessage.value = null

            val result = repository.actualizarContacto(id, contacto)
            result.fold(
                onSuccess = {
                    _successMessage.value = "Contacto actualizado exitosamente"
                    cargarContactos()
                },
                onFailure = { _error.value = it.message }
            )

            _isLoading.value = false
        }
    }

    fun eliminarContacto(id: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            _successMessage.value = null

            val result = repository.eliminarContacto(id)
            result.fold(
                onSuccess = {
                    _successMessage.value = "Contacto eliminado exitosamente"
                    cargarContactos()
                },
                onFailure = { _error.value = it.message }
            )

            _isLoading.value = false
        }
    }

    fun limpiarMensajes() {
        _error.value = null
        _successMessage.value = null
    }
}