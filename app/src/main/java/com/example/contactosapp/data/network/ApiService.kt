package com.example.contactosapp.data.network

import com.example.contactosapp.data.model.Contacto
import retrofit2.http.*

interface ApiService {

    @GET("contactos")
    suspend fun obtenerContactos(): List<Contacto>

    @GET("contactos/{id}")
    suspend fun obtenerContacto(@Path("id") id: Int): Contacto

    @POST("contactos")
    suspend fun crearContacto(@Body contacto: Contacto): Contacto

    @PUT("contactos/{id}")
    suspend fun actualizarContacto(
        @Path("id") id: Int,
        @Body contacto: Contacto
    ): Contacto

    @DELETE("contactos/{id}")
    suspend fun eliminarContacto(@Path("id") id: Int): Map<String, String>
}