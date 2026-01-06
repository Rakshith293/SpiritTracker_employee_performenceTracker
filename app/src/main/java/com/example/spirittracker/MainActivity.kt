package com.example.spirittracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.spirittracker.ui.AuthenticationFlow
import com.example.spirittracker.ui.DashboardScreen
import com.example.spirittracker.ui.DataRepository
import com.example.spirittracker.ui.DrawerContent
import com.example.spirittracker.ui.EmployeeLoginScreen
import com.example.spirittracker.ui.EmployeePortalWithDrawer
import com.example.spirittracker.ui.EmployeesScreen
import com.example.spirittracker.ui.HRLoginScreen
import com.example.spirittracker.ui.LeaveRequestsScreen
import com.example.spirittracker.ui.ReportsScreen
import com.example.spirittracker.ui.SubmitLeaveRequestScreen
import com.example.spirittracker.ui.TasksScreen
import com.example.spirittracker.ui.theme.SpiritTrackerTheme
import com.google.firebase.FirebaseApp
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        FirebaseApp.initializeApp(this)
        DataRepository.init(this)
        enableEdgeToEdge()
        setContent {
            SpiritTrackerTheme {
                SpiritTrackerApp()
            }
        }
    }
}

@Composable
fun SpiritTrackerApp() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "auth") {
        composable("auth") {
            AuthenticationFlow(navController = navController)
        }
        composable("hr_admin_portal") {
            HRAdminPortal(mainNavController = navController)
        }
        composable("employee_portal") {
            EmployeePortalWithDrawer(
                mainNavController = navController,
                onLogout = {
                    navController.navigate("auth") {
                        popUpTo("auth") { inclusive = true }
                    }
                }
            )
        }
        composable("submit_leave_request") {
            SubmitLeaveRequestScreen(navController = navController)
        }
    }
}

@Composable
fun HRAdminPortal(mainNavController: NavController) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val innerNavController = rememberNavController()
    var selectedItem by rememberSaveable { mutableStateOf("dashboard") }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            DrawerContent(
                selectedItem = selectedItem,
                onItemSelected = { route ->
                    innerNavController.navigate(route)
                    selectedItem = route
                    scope.launch { drawerState.close() }
                },
                onLogout = { mainNavController.navigate("auth") { popUpTo("auth") { inclusive = true } } },
                onCloseDrawer = { scope.launch { drawerState.close() } },
                navController = innerNavController
            )
        }
    ) {
        NavHost(navController = innerNavController, startDestination = "dashboard") {
            composable("dashboard") {
                DashboardScreen(onMenuClick = { scope.launch { drawerState.open() } })
            }
            composable("employees") {
                EmployeesScreen(onMenuClick = { scope.launch { drawerState.open() } })
            }
            composable("tasks") {
                TasksScreen(onMenuClick = { scope.launch { drawerState.open() } })
            }
            composable("leave_requests") {
                LeaveRequestsScreen(onMenuClick = { scope.launch { drawerState.open() } })
            }
            composable("reports") {
                ReportsScreen(onMenuClick = { scope.launch { drawerState.open() } })
            }
        }
    }
}
