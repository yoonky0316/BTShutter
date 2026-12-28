package com.apbley.btshutter.core.designsystem.component

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.apbley.btshutter.core.designsystem.icon.BtShutterIcons
import com.apbley.btshutter.core.designsystem.theme.BTShutterTheme

@Composable
fun BtShutterNavigationBar(
    modifier: Modifier = Modifier,
    content: @Composable RowScope.() -> Unit,
) {
    NavigationBar(
        modifier = modifier,
        tonalElevation = 2.dp,
        content = content,
    )
}

@Composable
fun RowScope.BtShutterNavigationBarItem(
    selected: Boolean,
    onClick: () -> Unit,
    icon: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    label: @Composable (() -> Unit)? = null,
    alwaysShowLabel: Boolean = true,
) {
    NavigationBarItem(
        selected = selected,
        onClick = onClick,
        icon = icon,
        modifier = modifier,
        enabled = enabled,
        label = label,
        alwaysShowLabel = alwaysShowLabel,
    )
}

@Preview(showBackground = true)
@Composable
private fun BtShutterNavigationBarPreview() {
    BTShutterTheme {
        BtShutterNavigationBar {
            BtShutterNavigationBarItem(
                selected = true,
                onClick = {},
                icon = { Icon(BtShutterIcons.Camera, contentDescription = "촬영") },
                label = { Text("촬영") },
            )
            BtShutterNavigationBarItem(
                selected = false,
                onClick = {},
                icon = { Icon(BtShutterIcons.Bluetooth, contentDescription = "연결") },
                label = { Text("연결") },
            )
        }
    }
}
