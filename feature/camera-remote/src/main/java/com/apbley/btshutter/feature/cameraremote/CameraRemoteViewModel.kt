package com.apbley.btshutter.feature.cameraremote

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds

@HiltViewModel
class CameraRemoteViewModel @Inject constructor() : ViewModel()
{
    private val _uiState = MutableStateFlow(CameraRemoteUiState(connectedDeviceName = "테스트 기기 (더미)"))

    val uiState : StateFlow<CameraRemoteUiState> = _uiState.asStateFlow()

    private var shootingJob : Job? = null

    fun onSelectShutterKey(key : ShutterKeyOption)
    {
        _uiState.update {
            it.copy(selectedShutterKey = key)
        }
    }

    fun onChangeTimerToggle(enabled : Boolean)
    {
        _uiState.update {
            it.copy(isTimerEnabled = enabled)
        }
    }

    fun onChangeTimerSeconds(input : String)
    {
        val filtered = input.filter {
            it.isDigit()
        }.take(MAX_NUMBER_LENGTH)

        _uiState.update {
            it.copy(timerSecondsInput = filtered)
        }
    }

    fun onChangeIntervalSeconds(input: String)
    {
        if (!isAllowedPositiveInput(input)) return

        _uiState.update {
            it.copy(intervalSecondsInput = input)
        }
    }

    fun onChangeIntervalShotCount(input: String)
    {
        if (!isAllowedPositiveInput(input)) return

        _uiState.update {
            it.copy(intervalShotCountInput = input)
        }
    }

    fun onClickShutterButton()
    {
        val current = _uiState.value
        if (current.isShooting) {
            stopShooting()
            return
        }

        if (!current.isInputValid) return

        shootingJob = viewModelScope.launch {
            if (current.isTimerEnabled)
            {
                val delaySeconds = current.timerSecondsInput.toIntOrNull() ?: CameraRemoteUiState.DEFAULT_TIMER_SECONDS
                for (remaining in delaySeconds downTo 1)
                {
                    _uiState.update {
                        it.copy(shootingStatus = ShootingUiStatus.Running("${remaining}초 후 촬영"))
                    }
                    delay(ONE_SECOND_MILLIONS)
                }
            }

            if (current.isIntervalEnabled)
            {
                val intervalSecond = current.intervalSecondsInput.toIntOrNull()
                    ?: CameraRemoteUiState.DEFAULT_INTERVAL_SECONDS
                val totalShotCount = current.intervalShotCountInput.toIntOrNull()
                    ?: CameraRemoteUiState.DEFAULT_INTERVAL_SHOT_COUNT
                for (shot in 1..totalShotCount)
                {
                    _uiState.update {
                        it.copy(
                            shootingStatus = ShootingUiStatus.Running("$shot / $totalShotCount 장 촬영 중"),
                        )
                    }
                    if (shot < totalShotCount)
                        delay(intervalSecond * ONE_SECOND_MILLIONS)
                }
            }
            else
            {
                _uiState.update {
                    it.copy(
                        shootingStatus = ShootingUiStatus.Running(
                            "${current.selectedShutterKey.label} 셔터 전송!",
                        ),
                    )
                }
                delay(SINGLE_SHOT_FEEDBACK_MILLIONS)
            }

            _uiState.update {
                it.copy(shootingStatus = ShootingUiStatus.Idle)
            }
        }
    }

    private fun stopShooting()
    {
        shootingJob?.cancel()
        shootingJob = null
        _uiState.update {
            it.copy(shootingStatus = ShootingUiStatus.Idle)
        }
    }

    private fun isAllowedPositiveInput(input: String): Boolean
    {
        if (input.isEmpty()) return true
        if (input.length > MAX_NUMBER_LENGTH) return false
        if (!input.all { it.isDigit() }) return false
        return !input.startsWith('0')
    }

    companion object
    {
        private const val MAX_NUMBER_LENGTH = 3
        private const val ONE_SECOND_MILLIONS = 1000L
        private const val SINGLE_SHOT_FEEDBACK_MILLIONS = 600L
    }
}