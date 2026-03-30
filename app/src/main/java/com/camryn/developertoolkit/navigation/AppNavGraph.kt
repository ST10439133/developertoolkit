package com.camryn.developertoolkit.navigation

import DeviceScreen
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.camryn.developertoolkit.model.Device
import com.camryn.developertoolkit.ui.AddDeviceScreen
import com.camryn.developertoolkit.ui.DeviceInfoScreen
import com.camryn.developertoolkit.ui.DeviceViewModel
import com.camryn.developertoolkit.ui.FormScreen
import com.camryn.developertoolkit.ui.HelloScreen
import com.camryn.developertoolkit.ui.HomeScreen
import com.camryn.developertoolkit.ui.LinksScreen
import com.camryn.developertoolkit.ui.NotesScreen
import com.camryn.developertoolkit.viewmodel.ClientViewModel
import com.camryn.developertoolkit.viewmodel.LinksViewModel
import com.camryn.developertoolkit.viewmodel.NotesViewModel

@Composable
fun AppNavGraph(
    onExit: () -> Unit
) {
    val clientVm: ClientViewModel = viewModel()
    val deviceVm: DeviceViewModel = viewModel()
    val notesVm: NotesViewModel = viewModel()
    val linksVm: LinksViewModel = viewModel()

    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.HOME) {

        composable(Routes.HOME) {
            HomeScreen(
                onOpenForm = { navController.navigate(Routes.FORM) },
                onOpenDevices = { navController.navigate(Routes.DEVICES) },
                onOpenDeviceInfo = { navController.navigate(Routes.DEVICE_INFO) },
                onOpenNotes = { navController.navigate(Routes.NOTES) },
                onOpenLinks = { navController.navigate(Routes.LINKS) },
                onExit = onExit
            )
        }

        composable(Routes.FORM) {
            FormScreen(
                clientVm = clientVm,
                onContinue = { navController.navigate(Routes.HELLO) },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.HELLO) {
            HelloScreen(
                clientVm = clientVm,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.DEVICES) {
            DeviceScreen(
                deviceVm = deviceVm,
                onBack = { navController.popBackStack() },
                onAdd = { navController.navigate(Routes.ADD_DEVICE) }
            )
        }

        composable(Routes.ADD_DEVICE) {
            AddDeviceScreen(
                onBack = { navController.popBackStack() },
                onSave = { newDevice: Device ->
                    deviceVm.addDevice(newDevice)
                    navController.popBackStack()
                }
            )
        }

        // ✅ NEW SCREENS ADDED HERE
        composable(Routes.DEVICE_INFO) {
            DeviceInfoScreen()
        }

        composable(Routes.NOTES) {
            NotesScreen(notesVm)
        }

        composable(Routes.LINKS) {
            LinksScreen(linksVm)
        }
    }
}