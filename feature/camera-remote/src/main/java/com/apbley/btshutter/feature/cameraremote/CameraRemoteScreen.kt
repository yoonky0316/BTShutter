package com.apbley.btshutter.feature.cameraremote

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.apbley.btshutter.core.designsystem.icon.BtShutterIcons
import com.apbley.btshutter.core.designsystem.theme.BTShutterTheme

@Composable
fun CameraRemoteScreen(
    modifier: Modifier,
    viewModel: CameraRemoteViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    CameraRemoteScreen(
        uiState = uiState,
        onSelectShutterKey = viewModel::onSelectShutterKey,
        onChangeTimerToggle = viewModel::onChangeTimerToggle,
        onChangeTimerSeconds = viewModel::onChangeTimerSeconds,
        onChangeIntervalToggle = viewModel::onChangeIntervalToggle,
        onChangeIntervalSeconds = viewModel::onChangeIntervalSeconds,
        onChangeIntervalShotCount = viewModel::onChangeIntervalShotCount,
        onClickShutterButton = viewModel::onClickShutterButton,
        modifier = modifier,
    )

}

@Composable
internal fun CameraRemoteScreen(
    uiState: CameraRemoteUiState,
    onSelectShutterKey : (ShutterKeyOption) -> Unit,
    onChangeTimerToggle : (Boolean) -> Unit,
    onChangeTimerSeconds : (String) -> Unit,
    onChangeIntervalToggle : (Boolean) -> Unit,
    onChangeIntervalSeconds : (String) -> Unit,
    onChangeIntervalShotCount : (String) -> Unit,
    onClickShutterButton : () -> Unit,
    modifier : Modifier = Modifier,
) {
    val controlsEnabled = !uiState.isShooting

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ConnectionSummaryBanner(
                connectedDeviceName = uiState.connectedDeviceName,
            )
        }
    }
}

@Composable
private fun ConnectionSummaryBanner(
    connectedDeviceName : String?,
    modifier: Modifier = Modifier,
) {
    val isConnected = connectedDeviceName != null

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = if (isConnected) {
            MaterialTheme.colorScheme.primaryContainer
        } else {
            MaterialTheme.colorScheme.surfaceVariant
        },
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                imageVector =  if (isConnected) {
                    BtShutterIcons.BluetoothConnected
                } else {
                    BtShutterIcons.BluetoothDisabled
                },
                contentDescription = null,
                tint = if (isConnected) {
                    MaterialTheme.colorScheme.onPrimaryContainer
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                },
            )

            Text(
                text = if (isConnected) {
                    "연결됨 : $connectedDeviceName"
                } else {
                    "연결된 단말기가 없습니다 (연결 탭에서 연결해주세요.)"
                },
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = if (isConnected) {
                    MaterialTheme.colorScheme.onPrimaryContainer
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                },
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CameraRemoteDefaultPreview() {
    BTShutterTheme {
        CameraRemoteScreen(
            uiState = CameraRemoteUiState(
                connectedDeviceName = "Galaxy S25",
            ),
            onSelectShutterKey = {},
            onChangeTimerToggle = {},
            onChangeTimerSeconds = {},
            onChangeIntervalToggle = {},
            onChangeIntervalSeconds = {},
            onChangeIntervalShotCount = {},
            onClickShutterButton = {},
        )
    }
}