package com.apbley.btshutter.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.apbley.btshutter.feature.devicelist.navigation.DeviceListRouteKey
import com.apbley.btshutter.feature.devicelist.navigation.deviceListScreen


@Composable
fun BtShutterNavHost(navController : NavHostController = rememberNavController())
{
    NavHost(
        navController = navController,
        startDestination = DeviceListRouteKey,
    ) {
        deviceListScreen(
            onAddDeviceClick = {},
            onDeviceClick = {},
        )
    }
}


