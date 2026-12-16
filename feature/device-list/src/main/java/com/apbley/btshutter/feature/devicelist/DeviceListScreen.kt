package com.apbley.btshutter.feature.devicelist

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.apbley.btshutter.core.designsystem.theme.BTShutterTheme

@Composable
fun DeviceListRoute(
    onAddDeviceClick : () -> Unit,
    onDeviceClick : (String) -> Unit,
    viewModel : DeviceListViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    DeviceListScreen(
        uiState = uiState,
        onAddDeviceClick = onAddDeviceClick,
        onDeviceClick = onDeviceClick,
    )
} // 진입점

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun DeviceListScreen(
    uiState: DeviceListUiState,
    onAddDeviceClick: () -> Unit,
    onDeviceClick: (String) -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("BTShutter") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddDeviceClick) {
                Text("+")
            }
        },
    ) { innerPadding ->
        when(uiState)
        {
            DeviceListUiState.Loading -> {
                Box(
                    modifier = Modifier.fillMaxSize().padding(innerPadding),
                    contentAlignment = Alignment.Center,
                ) {
                    CircularProgressIndicator()
                }
            }

            DeviceListUiState.Empty -> {
                Box(
                    modifier = Modifier.fillMaxSize().padding(innerPadding),
                    contentAlignment = Alignment.Center,
                ) {
                    Text("연결된 기기가 없습니다.")
                }
            }

            is DeviceListUiState.Success -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().padding(innerPadding),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    items(items = uiState.devices, key = { it }) { deviceName ->
                        Card(
                            modifier = Modifier.fillMaxWidth().clickable {
                                onDeviceClick(deviceName)
                            },
                        ) {
                            Text(
                                text = deviceName,
                                style = MaterialTheme.typography.titleMedium,
                                modifier = Modifier.padding(16.dp),
                            )
                        }
                    }
                }

            }

        }
    }
}

// 3. Android Studio에서 바로 화면을 볼 수 있는 Preview
@Preview(showBackground = true)
@Composable
private fun DeviceListScreenPreview() {
    BTShutterTheme {
        DeviceListScreen(
            uiState = DeviceListUiState.Success(listOf("Phone1", "Phone2")),
            onAddDeviceClick = {},
            onDeviceClick = {},
        )
    }
}
