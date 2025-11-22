package com.example.parcialiiappsmoviles

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.parcialiiappsmoviles.ui.theme.ParcialIIAppsMovilesTheme
import kotlinx.serialization.Serializable

@Serializable
data object Catalog

@Serializable
data class Detail(val eventTitle: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ParcialIIAppsMovilesTheme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = Catalog) {
                    composable<Catalog> {
                        EventCatalogScreen(navController = navController)
                    }
                    composable<Detail> { backStackEntry ->
                        val detail: Detail = backStackEntry.toRoute()
                        DetailScreen(eventTitle = detail.eventTitle, navController = navController)
                    }
                }
            }
        }
    }
}
