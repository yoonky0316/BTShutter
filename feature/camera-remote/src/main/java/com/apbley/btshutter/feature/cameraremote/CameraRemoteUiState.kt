package com.apbley.btshutter.feature.cameraremote


enum class ShutterKeyOption(val label : String)
{
    VOLUME_UP("볼륨 업"),
    VOLUME_DOWN("볼륨 다운"),
}

sealed interface ShootingUiStatus
{
    data object Idle : ShootingUiStatus
    data class Running(val message: String) : ShootingUiStatus
}

data class CameraRemoteUiState(
    val selectedShutterKey: ShutterKeyOption = ShutterKeyOption.VOLUME_UP,
    val isTimerEnabled: Boolean = false,
    val timerSecondsInput: String = DEFAULT_TIMER_SECONDS.toString(),
    val isIntervalEnabled: Boolean = false,
    val intervalSecondsInput: String = DEFAULT_INTERVAL_SECONDS.toString(),
    val intervalShotCountInput: String = DEFAULT_INTERVAL_SHOT_COUNT.toString(),
    val connectedDeviceName: String? = null,
    val shootingStatus: ShootingUiStatus = ShootingUiStatus.Idle,
)
{
    val isConnected: Boolean
        get() = connectedDeviceName != null

    val isShooting: Boolean
        get() = shootingStatus is ShootingUiStatus.Running

    val isTimerSecondsValid: Boolean
        get() = (timerSecondsInput.toIntOrNull() ?: 0) >= DEFAULT_TIMER_SECONDS

    val isIntervalSecondsValid: Boolean
        get() = (intervalSecondsInput.toIntOrNull() ?: 0) >= DEFAULT_INTERVAL_SECONDS

    val isIntervalShotCountValid: Boolean
        get() = (intervalShotCountInput.toIntOrNull() ?: 0) >= DEFAULT_INTERVAL_SHOT_COUNT

    fun isTimerValid(): Boolean = !isTimerEnabled || isTimerSecondsValid

    fun isIntervalValid(): Boolean =
        !isIntervalEnabled || (isIntervalSecondsValid && isIntervalShotCountValid)

    // 최종 입력 검증
    val isInputValid: Boolean
        get() = isTimerValid() && isIntervalValid()

    companion object {
        const val DEFAULT_TIMER_SECONDS = 5
        const val DEFAULT_INTERVAL_SECONDS = 3
        const val DEFAULT_INTERVAL_SHOT_COUNT = 1
    }
}