package com.apbley.btshutter.feature.devicelist

sealed interface DeviceListUiState
{
    data object Loading : DeviceListUiState
    data object Empty : DeviceListUiState
    data class Success(val devices : List<String>) : DeviceListUiState
}