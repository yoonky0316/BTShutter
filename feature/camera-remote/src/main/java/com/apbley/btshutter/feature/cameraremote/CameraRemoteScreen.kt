package com.apbley.btshutter.feature.cameraremote

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.apbley.btshutter.core.designsystem.component.ExpandableToggleCard
import com.apbley.btshutter.core.designsystem.icon.BtShutterIcons
import com.apbley.btshutter.core.designsystem.theme.BTShutterTheme

@Composable
fun CameraRemoteRoute(
    modifier: Modifier = Modifier,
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
    onSelectShutterKey: (ShutterKeyOption) -> Unit,
    onChangeTimerToggle: (Boolean) -> Unit,
    onChangeTimerSeconds: (String) -> Unit,
    onChangeIntervalToggle: (Boolean) -> Unit,
    onChangeIntervalSeconds: (String) -> Unit,
    onChangeIntervalShotCount: (String) -> Unit,
    onClickShutterButton: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val controlsEnabled = !uiState.isShooting

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            ConnectionSummaryBanner(
                connectedDeviceName = uiState.connectedDeviceName,
            )

            ShutterKeySection(
                selectedKey = uiState.selectedShutterKey,
                enabled = controlsEnabled,
                onSelect = onSelectShutterKey,
            )

            TimerSection(
                isEnabled = uiState.isTimerEnabled,
                secondsInput = uiState.timerSecondsInput,
                isSecondsValid = uiState.isTimerSecondsValid,
                controlsEnabled = controlsEnabled,
                onToggle = onChangeTimerToggle,
                onSecondsChange = onChangeTimerSeconds,
            )

            IntervalSection(
                isEnabled = uiState.isIntervalEnabled,
                intervalSecondsInput = uiState.intervalSecondsInput,
                isIntervalSecondsValid = uiState.isIntervalSecondsValid,
                shotCountInput = uiState.intervalShotCountInput,
                isShotCountValid = uiState.isIntervalShotCountValid,
                controlsEnabled = controlsEnabled,
                onToggle = onChangeIntervalToggle,
                onIntervalSecondsChange = onChangeIntervalSeconds,
                onShotCountChange = onChangeIntervalShotCount,
            )
        }

        ShutterActionArea(
            uiState = uiState,
            onClickShutterButton = onClickShutterButton,
            modifier = Modifier.padding(vertical = 16.dp),
        )
    }
}

@Composable
private fun ConnectionSummaryBanner(
    connectedDeviceName: String?,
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
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Icon(
                imageVector = if (isConnected) {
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ShutterKeySection(
    selectedKey: ShutterKeyOption,
    enabled: Boolean,
    onSelect: (ShutterKeyOption) -> Unit,
    modifier: Modifier = Modifier,
) {
    var expanded by remember { mutableStateOf(false) }
    val isMenuExpanded = expanded && enabled

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
        ),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = "셔터키 선택",
                style = MaterialTheme.typography.titleMedium,
            )

            ExposedDropdownMenuBox(
                expanded = isMenuExpanded,
                onExpandedChange = { if (enabled) expanded = it },
                modifier = Modifier.fillMaxWidth(),
            ) {
                OutlinedTextField(
                    value = selectedKey.label,
                    onValueChange = {},
                    readOnly = true,
                    enabled = enabled,
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = isMenuExpanded)
                    },
                    colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(
                            type = ExposedDropdownMenuAnchorType.PrimaryNotEditable,
                            enabled = enabled,
                        ),
                )

                ExposedDropdownMenu(
                    expanded = isMenuExpanded,
                    onDismissRequest = { expanded = false },
                ) {
                    ShutterKeyOption.entries.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option.label) },
                            onClick = {
                                onSelect(option)
                                expanded = false
                            },
                            contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TimerSection(
    isEnabled: Boolean,
    secondsInput: String,
    isSecondsValid: Boolean,
    controlsEnabled: Boolean,
    onToggle: (Boolean) -> Unit,
    onSecondsChange: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    ExpandableToggleCard(
        title = "타이머",
        subtitle = if (isEnabled) "${secondsInput.ifEmpty { "0" }}초 후 촬영" else "사용 안 함",
        icon = BtShutterIcons.Timer,
        checked = isEnabled,
        onCheckedChange = onToggle,
        enabled = controlsEnabled,
        modifier = modifier,
    ) {
        OutlinedTextField(
            value = secondsInput,
            onValueChange = onSecondsChange,
            label = { Text("촬영 대기 시간") },
            suffix = { Text("초 후 촬영") },
            singleLine = true,
            enabled = controlsEnabled,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            isError = !isSecondsValid,
            supportingText = if (!isSecondsValid) {
                { Text("유효한 시간을 입력해 주세요") }
            } else {
                null
            },
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

@Composable
private fun IntervalSection(
    isEnabled: Boolean,
    intervalSecondsInput: String,
    isIntervalSecondsValid: Boolean,
    shotCountInput: String,
    isShotCountValid: Boolean,
    controlsEnabled: Boolean,
    onToggle: (Boolean) -> Unit,
    onIntervalSecondsChange: (String) -> Unit,
    onShotCountChange: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    ExpandableToggleCard(
        title = "인터벌 촬영",
        subtitle = if (isEnabled) {
            "${intervalSecondsInput.ifEmpty { "0" }}초 간격 · 총 ${shotCountInput.ifEmpty { "0" }}장"
        } else {
            "사용 안 함"
        },
        icon = BtShutterIcons.Interval,
        checked = isEnabled,
        onCheckedChange = onToggle,
        enabled = controlsEnabled,
        modifier = modifier,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            OutlinedTextField(
                value = intervalSecondsInput,
                onValueChange = onIntervalSecondsChange,
                label = { Text("촬영 간격") },
                suffix = { Text("초") },
                singleLine = true,
                enabled = controlsEnabled,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = !isIntervalSecondsValid,
                supportingText = if (!isIntervalSecondsValid) {
                    { Text("유효한 간격 입력") }
                } else {
                    null
                },
                modifier = Modifier.weight(1f),
            )
            OutlinedTextField(
                value = shotCountInput,
                onValueChange = onShotCountChange,
                label = { Text("총 매수") },
                suffix = { Text("장") },
                singleLine = true,
                enabled = controlsEnabled,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = !isShotCountValid,
                supportingText = if (!isShotCountValid) {
                    { Text("1장 이상 입력") }
                } else {
                    null
                },
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun ShutterActionArea(
    uiState: CameraRemoteUiState,
    onClickShutterButton: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        val runningState = uiState.shootingStatus as? ShootingUiStatus.Running
        if (runningState != null) {
            Text(
                text = runningState.message,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
            )
        }

        Button(
            onClick = onClickShutterButton,
            enabled = uiState.isShooting || (uiState.isConnected && uiState.isInputValid),
            colors = if (uiState.isShooting) {
                ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error,
                    contentColor = MaterialTheme.colorScheme.onError,
                )
            } else {
                ButtonDefaults.buttonColors()
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
        ) {
            Icon(
                imageVector = if (uiState.isShooting) {
                    BtShutterIcons.Stop
                } else {
                    BtShutterIcons.Camera
                },
                contentDescription = null,
                modifier = Modifier.size(22.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = if (uiState.isShooting) "촬영 중지" else "촬영하기",
                style = MaterialTheme.typography.titleMedium,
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

@Preview(showBackground = true)
@Composable
private fun CameraRemoteExpandedPreview() {
    BTShutterTheme {
        CameraRemoteScreen(
            uiState = CameraRemoteUiState(
                selectedShutterKey = ShutterKeyOption.VOLUME_DOWN,
                isTimerEnabled = true,
                timerSecondsInput = "5",
                isIntervalEnabled = true,
                intervalSecondsInput = "3",
                intervalShotCountInput = "10",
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

@Preview(showBackground = true)
@Composable
private fun CameraRemoteShootingPreview() {
    BTShutterTheme {
        CameraRemoteScreen(
            uiState = CameraRemoteUiState(
                isTimerEnabled = true,
                isIntervalEnabled = true,
                connectedDeviceName = "Galaxy S25",
                shootingStatus = ShootingUiStatus.Running("2 / 5 장 촬영 중"),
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