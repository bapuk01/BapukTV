package com.bapuk.tv

import android.content.Context
import android.content.res.Configuration
import androidx.activity.ComponentActivity
import kotlin.math.roundToInt

/**
 * Базовый экран: применяет «Размер интерфейса» из настроек.
 * Масштабируется плотность экрана, поэтому вместе с размерами растёт и текст (dp и sp).
 */
open class BaseActivity : ComponentActivity() {

    private var appliedScale = 1f

    override fun attachBaseContext(newBase: Context) {
        val scale = Repo.uiScale
        appliedScale = scale
        if (scale == 1f) {
            super.attachBaseContext(newBase)
            return
        }
        val config = Configuration(newBase.resources.configuration)
        val base = config.densityDpi.takeIf { it > 0 } ?: newBase.resources.displayMetrics.densityDpi
        config.densityDpi = (base * scale).roundToInt()
        super.attachBaseContext(newBase.createConfigurationContext(config))
    }

    override fun onResume() {
        super.onResume()
        // Размер изменили в настройках, а этот экран был открыт раньше — перерисовываем
        if (Repo.uiScale != appliedScale) recreate()
    }
}
