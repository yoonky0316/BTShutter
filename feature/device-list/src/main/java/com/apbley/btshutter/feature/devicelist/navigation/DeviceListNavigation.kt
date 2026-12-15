package com.apbley.btshutter.feature.devicelist.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.apbley.btshutter.feature.devicelist.DeviceListRoute
import kotlinx.serialization.Serializable


@Serializable
data object DeviceListRouteKey

fun NavGraphBuilder.deviceListScreen(
    onAddDeviceClick : () -> Unit,
    onDeviceClick : (String) -> Unit,
) {
    composable<DeviceListRouteKey> {
        DeviceListRoute(
            onAddDeviceClick = onAddDeviceClick,
            onDeviceClick = onDeviceClick,
        )
    }
}