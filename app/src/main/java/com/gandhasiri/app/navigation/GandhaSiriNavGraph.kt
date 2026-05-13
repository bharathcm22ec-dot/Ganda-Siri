package com.gandhasiri.app.navigation

import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.gandhasiri.app.data.repository.SessionRepository
import com.gandhasiri.app.ui.components.GandhaSiriBottomNavBar
import com.gandhasiri.app.ui.components.GandhaSiriTopAppBar
import com.gandhasiri.app.ui.screens.addtree.AddTreeScreen
import com.gandhasiri.app.ui.screens.auth.LoginScreen
import com.gandhasiri.app.ui.screens.dashboard.DashboardScreen
import com.gandhasiri.app.ui.screens.security.SecurityScreen
import com.gandhasiri.app.ui.screens.treedetail.TreeDetailScreen
import com.gandhasiri.app.ui.screens.trees.TreeListScreen

@Composable
fun GandhaSiriNavGraph(
    navController: NavHostController = rememberNavController(),
    authViewModel: AuthViewModel = hiltViewModel(),
    modifier: Modifier = Modifier
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Define screens that show the persistent UI (TopBar/BottomBar)
    val mainScreens = listOf(Routes.DASHBOARD, Routes.TREES, Routes.SECURITY, Routes.TREE_DETAIL)
    val showChrome = currentRoute in mainScreens

    val context = LocalContext.current
    
    // Check session once on launch
    val startDestination = remember { 
        if (authViewModel.isLoggedIn) Routes.DASHBOARD else Routes.LOGIN 
    }

    Scaffold(
        topBar = {
            if (showChrome) {
                GandhaSiriTopAppBar(
                    title = when (currentRoute) {
                        Routes.TREES -> "Estate Inventory"
                        Routes.SECURITY -> "Guard Shield"
                        Routes.TREE_DETAIL -> "Tree Analytics"
                        else -> "Gandha-Siri"
                    }
                )
            }
        },
        bottomBar = {
            if (showChrome) {
                GandhaSiriBottomNavBar(
                    currentRoute = currentRoute,
                    onItemSelected = { route ->
                        navController.navigate(route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        },
        containerColor = MaterialTheme.colorScheme.surface,
        modifier = modifier
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = startDestination,
            modifier = Modifier.padding(innerPadding)
        ) {
            // Login
            composable(Routes.LOGIN) {
                LoginScreen(
                    onLoginSuccess = {
                        navController.navigate(Routes.DASHBOARD) {
                            popUpTo(Routes.LOGIN) { inclusive = true }
                        }
                    }
                )
            }

            // Dashboard
            composable(Routes.DASHBOARD) {
                DashboardScreen(
                    onTreeClick = { treeId ->
                        navController.navigate(Routes.treeDetail(treeId))
                    },
                    onAddTreeClick = {
                        navController.navigate(Routes.ADD_TREE)
                    },
                    onSeeAllClick = {
                        navController.navigate(Routes.TREES)
                    }
                )
            }

            // Trees List
            composable(Routes.TREES) {
                TreeListScreen(
                    onTreeClick = { treeId ->
                        navController.navigate(Routes.treeDetail(treeId))
                    },
                    onAddTreeClick = {
                        navController.navigate(Routes.ADD_TREE)
                    }
                )
            }

            // Security
            composable(Routes.SECURITY) {
                SecurityScreen(
                    onCallGuard = {
                        Toast.makeText(context, "Calling Forest Guard...", Toast.LENGTH_SHORT).show()
                    },
                    onCallHQ = {
                        Toast.makeText(context, "Calling Estate HQ...", Toast.LENGTH_SHORT).show()
                    }
                )
            }

            // Tree Detail
            composable(
                route = Routes.TREE_DETAIL,
                arguments = listOf(
                    navArgument("treeId") { type = NavType.LongType }
                )
            ) { backStackEntry ->
                val treeId = backStackEntry.arguments?.getLong("treeId") ?: 1L
                TreeDetailScreen(
                    treeId = treeId,
                    onBackClick = { navController.popBackStack() },
                    onUpdateLog = { id ->
                        Toast.makeText(context, "Updating log for GS-$id...", Toast.LENGTH_SHORT).show()
                    }
                )
            }

            // Add Tree (Hide Chrome for Form)
            composable(Routes.ADD_TREE) {
                AddTreeScreen(
                    onBackClick = { navController.popBackStack() },
                    onSave = {
                        Toast.makeText(context, "Tree saved successfully!", Toast.LENGTH_SHORT).show()
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}
