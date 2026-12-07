package com.ifal.baymax.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.ifal.baymax.data.api.cardiology.CardiologiaApiService
import com.ifal.baymax.data.db.cardiology.CardiologiaDatabase
import com.ifal.baymax.data.db.cardiology.sampleDataCardiologia
import com.ifal.baymax.data.repository.cardiology.CardiologiaRepository
import com.ifal.baymax.ui.screens.cardiology.CardiologiaScreen
import com.ifal.baymax.ui.screens.cardiology.CardiologiaViewModel
import com.ifal.baymax.ui.screens.geral.GeralHistoricoScreen
import com.ifal.baymax.ui.screens.geral.GeralResultadoScreen
import com.ifal.baymax.ui.screens.geral.GeralScreen
import com.ifal.baymax.ui.screens.geral.GeralViewModel
import com.ifal.baymax.ui.screens.ortophedics.OrtopediaHistoricoScreen
import com.ifal.baymax.ui.screens.ortophedics.OrtopediaResultadoScreen
import com.ifal.baymax.ui.screens.ortophedics.OrtopediaScreen
import com.ifal.baymax.ui.screens.ortophedics.OrtopediaViewModel

data class BottomNavItem(
    val route: String,
    val label: String,
    val icon: String
)

val bottomNavItems = listOf(
    BottomNavItem(Screen.Geral.route, "Geral", "\uD83E\uDE7A"),
    BottomNavItem(Screen.Ortopedia.route, "Ortopedia", "\uD83E\uDDB4"),
    BottomNavItem(Screen.Cardiologia.route, "Cardio", "\uD83D\uDC93")
)

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    val geralViewModel: GeralViewModel = viewModel(
        factory = GeralViewModel.factory(LocalContext.current)
    )

    val ortopediaViewModel: OrtopediaViewModel = viewModel(
        factory = OrtopediaViewModel.factory(LocalContext.current)
    )

    val context = LocalContext.current
    val dao = remember { CardiologiaDatabase.getInstance(context).cardiologiaDao() }
    LaunchedEffect(Unit) {
        if (dao.findAll().isEmpty()) {
            dao.insertAll(sampleDataCardiologia)
        }
    }
    val cardiologiaViewModel: CardiologiaViewModel = viewModel(
        initializer = {
            val api = CardiologiaApiService.create()
            val repository = CardiologiaRepository(dao, api)

            CardiologiaViewModel(repository)
        }
    )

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
                GeralScreen(navController = navController, viewModel = geralViewModel)
            }

            composable(
                Screen.GeralResultado.route,
                arguments = listOf(navArgument("nivelDor") { type = NavType.IntType })
            ) { backStackEntry ->
                GeralResultadoScreen(
                    nivelDor = backStackEntry.arguments?.getInt("nivelDor") ?: 0,
                    viewModel = geralViewModel,
                    onNovaTriagem = {
                        geralViewModel.reiniciarTriagem()
                        navController.popBackStack()
                    },
                    onVerHistorico = { navController.navigate(Screen.GeralHistorico.route) }
                )
            }

            composable(Screen.GeralHistorico.route) {
                GeralHistoricoScreen(viewModel = geralViewModel)
            }

            composable(Screen.Ortopedia.route) {
                OrtopediaScreen(navController = navController, viewModel = ortopediaViewModel)
            }

            composable(Screen.OrtopediaResultado.route) {
                OrtopediaResultadoScreen(
                    navController = navController,
                    viewModel = ortopediaViewModel
                )
            }

            composable(Screen.OrtopediaHistorico.route) {
                OrtopediaHistoricoScreen(
                    navController = navController,
                    viewModel = ortopediaViewModel
                )
            }

            composable(Screen.Cardiologia.route) {
                CardiologiaScreen(navController = navController, viewModel = cardiologiaViewModel)
            }
            composable(Screen.CardiologiaResultado.route) {
                com.ifal.baymax.ui.screens.cardiology.CardiologiaResultScreen(
                    navController = navController,
                    viewModel = cardiologiaViewModel
                )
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
