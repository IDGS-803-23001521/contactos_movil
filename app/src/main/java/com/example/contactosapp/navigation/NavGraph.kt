package com.example.contactosapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.contactosapp.data.model.Contacto
import com.example.contactosapp.ui.screen.AgregarContactoScreen
import com.example.contactosapp.ui.screen.EditarContactoScreen
import com.example.contactosapp.ui.screen.ListaContactosScreen
import com.google.gson.Gson
import java.net.URLDecoder
import java.net.URLEncoder

sealed class Screen(val route: String) {
    object Lista : Screen("lista")
    object Agregar : Screen("agregar")
    object Editar : Screen("editar/{contactoJson}") {
        fun passContacto(contacto: Contacto): String {
            val json = Gson().toJson(contacto)
            val encoded = URLEncoder.encode(json, "UTF-8")
            return "editar/$encoded"
        }
    }
}

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Lista.route
    ) {
        composable(Screen.Lista.route) {
            ListaContactosScreen(
                onAgregarClick = { navController.navigate(Screen.Agregar.route) },
                onEditarClick = { contacto ->
                    navController.navigate(Screen.Editar.passContacto(contacto))
                }
            )
        }

        composable(Screen.Agregar.route) {
            AgregarContactoScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.Editar.route,
            arguments = listOf(navArgument("contactoJson") { type = NavType.StringType })
        ) { backStackEntry ->
            val contactoJsonEncoded = backStackEntry.arguments?.getString("contactoJson") ?: ""

            val contacto = remember(contactoJsonEncoded) {
                try {
                    val decoded = URLDecoder.decode(contactoJsonEncoded, "UTF-8")
                    Gson().fromJson(decoded, Contacto::class.java)
                } catch (e: Exception) {
                    Contacto(id = 0, nombre = "Error", telefono = "Error")
                }
            }

            if (contacto.id == 0) {
                navController.popBackStack()
            } else {
                EditarContactoScreen(
                    contacto = contacto,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}