package com.example.contactosapp.data.repository

import com.example.contactosapp.data.model.Contacto
import com.example.contactosapp.data.network.RetrofitInstance
import java.io.IOException

class ContactoRepository {

    private val api = RetrofitInstance.api

    suspend fun obtenerContactos(): Result<List<Contacto>> {
        return try {
            val response = api.obtenerContactos()
            Result.success(response)
        } catch (e: IOException) {
            Result.failure(Exception("Error de conexión: ${e.message}"))
        } catch (e: Exception) {
            Result.failure(Exception("Error al obtener contactos: ${e.message}"))
        }
    }

    suspend fun crearContacto(contacto: Contacto): Result<Contacto> {
        return try {
            val response = api.crearContacto(contacto)
            Result.success(response)
        } catch (e: IOException) {
            Result.failure(Exception("Error de conexión: ${e.message}"))
        } catch (e: Exception) {
            Result.failure(Exception("Error al crear contacto: ${e.message}"))
        }
    }

    suspend fun actualizarContacto(id: Int, contacto: Contacto): Result<Contacto> {
        return try {
            val response = api.actualizarContacto(id, contacto)
            Result.success(response)
        } catch (e: IOException) {
            Result.failure(Exception("Error de conexión: ${e.message}"))
        } catch (e: Exception) {
            Result.failure(Exception("Error al actualizar contacto: ${e.message}"))
        }
    }

    suspend fun eliminarContacto(id: Int): Result<String> {
        return try {
            val response = api.eliminarContacto(id)
            Result.success(response["mensaje"] ?: "Eliminado")
        } catch (e: IOException) {
            Result.failure(Exception("Error de conexión: ${e.message}"))
        } catch (e: Exception) {
            Result.failure(Exception("Error al eliminar contacto: ${e.message}"))
        }
    }
}