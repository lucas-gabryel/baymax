package com.ifal.baymax.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.ifal.baymax.ui.screens.cardiology.CardiologiaScreen
import com.ifal.baymax.ui.screens.geral.GeralHistoricoScreen
import com.ifal.baymax.ui.screens.geral.GeralResultadoScreen
import com.ifal.baymax.ui.screens.geral.GeralScreen
import com.ifal.baymax.ui.screens.ortophedics.OrtopediaHistoricoScreen
import com.ifal.baymax.ui.screens.ortophedics.OrtopediaResultadoScreen
import com.ifal.baymax.ui.screens.ortophedics.OrtopediaScreen

data class BottomNavItem(
    val route: String,
    val label: String,
    val icon: String
)

val bottomNavItems = listOf(
    BottomNavItem(Screen.Geral.route, "Geral", "\uD83E\uDE7A"),
    BottomNavItem(Screen.Ortopedia.route, "Ortopedia", "\uD83E\uDDB4"),
    BottomNavItem(Screen.Cardiologia.route, "Cardio", "\uD83D\uDC93"),
    BottomNavItem(Screen.Psicologia.route, "Mental", "\uD83E\uDDE0")
)

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            MainBottomNavigation(
                navController = navController,
                currentRoute = currentRoute
            )
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Geral.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Geral.route) {
                GeralScreen(navController = navController)
            }

            composable(
                Screen.GeralResultado.route,
                arguments = listOf(navArgument("nivelDor") { type = NavType.IntType })
            ) { backStackEntry ->
                GeralResultadoScreen(
                    nivelDor = backStackEntry.arguments?.getInt("nivelDor") ?: 0,
                    onNovaTriagem = { navController.popBackStack() },
                    onVerHistorico = { navController.navigate(Screen.GeralHistorico.route) }
                )
            }

            composable(Screen.GeralHistorico.route) {
                GeralHistoricoScreen()
            }

            composable(Screen.Ortopedia.route) {
                OrtopediaScreen(navController = navController)
            }

            composable(Screen.OrtopediaResultado.route) {
                OrtopediaResultadoScreen(navController = navController)
            }

            composable(Screen.OrtopediaHistorico.route) {
                OrtopediaHistoricoScreen(navController = navController)
            }

            composable(Screen.Cardiologia.route) {
                CardiologiaScreen(navController = navController)
            }
            composable(Screen.CardiologiaResultado.route) {
                com.ifal.baymax.ui.screens.cardiology.CardiologiaResultScreen(
                    navController = navController,
                    nivelDeDor = com.ifal.baymax.ui.screens.cardiology.TriagemManager.nivelDeDor,
                    sintoma = com.ifal.baymax.ui.screens.cardiology.TriagemManager.sintoma
                )
            }

            composable(Screen.Psicologia.route) {
                Text("Saúde Mental")
            }
        }
    }
}

@Composable
private fun MainBottomNavigation(
    navController: NavHostController,
    currentRoute: String?
) {
    NavigationBar {
        bottomNavItems.forEach { item ->
            val selectedRoute = when {
                currentRoute?.startsWith("geral") == true -> Screen.Geral.route
                currentRoute == Screen.CardiologiaResultado.route -> Screen.Cardiologia.route
                currentRoute == Screen.OrtopediaResultado.route -> Screen.Ortopedia.route
                else -> currentRoute
            }

            NavigationBarItem(
                selected = selectedRoute == item.route,
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }

                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = {
                    Text(item.icon)
                },
                label = {
                    Text(item.label)
                }
            )
        }
    }
}