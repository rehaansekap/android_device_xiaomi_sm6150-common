/*
 * Copyright (C) 2026 The LineageOS Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.lineageos.settings.ui.compat

import androidx.compose.animation.core.SpringSpec
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import org.lineageos.settings.ui.theme.ExpressiveMotion
import org.lineageos.settings.ui.theme.ExpressiveTypography

/*
 * Compatibility layer so XiaomiParts Compose UI (written against Material3 1.3
 * Expressive) can compile against the Compose 1.4 / Material3 1.1.0-alpha06
 * prebuilts available in the ArrowOS 13 tree.
 */

// ColorScheme roles introduced in Material3 1.2+ (surface container tones).
val ColorScheme.surfaceBright: Color get() = surface
val ColorScheme.surfaceDim: Color get() = surface
val ColorScheme.surfaceContainerLowest: Color get() = surface
val ColorScheme.surfaceContainerLow: Color get() = surfaceVariant
val ColorScheme.surfaceContainer: Color get() = surfaceVariant
val ColorScheme.surfaceContainerHigh: Color get() = surfaceVariant
val ColorScheme.surfaceContainerHighest: Color get() = surfaceVariant

// M3 Expressive emphasized typography tokens.
val Typography.displaySmallEmphasized: TextStyle
    get() = ExpressiveTypography.DisplaySmall.copy(fontWeight = FontWeight.Medium)
val Typography.headlineLargeEmphasized: TextStyle
    get() = ExpressiveTypography.HeadlineLargeEmphasized
val Typography.headlineMediumEmphasized: TextStyle
    get() = ExpressiveTypography.HeadlineMediumEmphasized
val Typography.headlineSmallEmphasized: TextStyle
    get() = ExpressiveTypography.HeadlineSmallEmphasized
val Typography.titleLargeEmphasized: TextStyle
    get() = ExpressiveTypography.TitleLargeEmphasized
val Typography.titleMediumEmphasized: TextStyle
    get() = ExpressiveTypography.TitleMediumEmphasized
val Typography.titleSmallEmphasized: TextStyle
    get() = ExpressiveTypography.TitleSmallEmphasized
val Typography.bodyLargeEmphasized: TextStyle
    get() = ExpressiveTypography.BodyLargeEmphasized
val Typography.bodyMediumEmphasized: TextStyle
    get() = ExpressiveTypography.BodyMediumEmphasized
val Typography.bodySmallEmphasized: TextStyle
    get() = ExpressiveTypography.BodySmallEmphasized
val Typography.labelLargeEmphasized: TextStyle
    get() = ExpressiveTypography.LabelLargeEmphasized
val Typography.labelMediumEmphasized: TextStyle
    get() = ExpressiveTypography.LabelMediumEmphasized
val Typography.labelSmallEmphasized: TextStyle
    get() = ExpressiveTypography.LabelSmallEmphasized

// Material3 1.3 MotionScheme compatibility, backed by ExpressiveMotion tokens.
object MotionSchemeCompat {
    fun <T> defaultSpatialSpec(): SpringSpec<T> = ExpressiveMotion.spatialDefault()
    fun <T> fastSpatialSpec(): SpringSpec<T> = ExpressiveMotion.spatialFast()
    fun <T> slowSpatialSpec(): SpringSpec<T> = ExpressiveMotion.spatialSlow()
    fun <T> defaultEffectsSpec(): SpringSpec<T> = ExpressiveMotion.effectsDefault()
    fun <T> fastEffectsSpec(): SpringSpec<T> = ExpressiveMotion.effectsFast()
    fun <T> slowEffectsSpec(): SpringSpec<T> = ExpressiveMotion.effectsSlow()
}

val MaterialTheme.motionScheme: MotionSchemeCompat get() = MotionSchemeCompat

// androidx.activity 1.8+ enableEdgeToEdge() compatibility for activity 1.5.
fun androidx.activity.ComponentActivity.enableEdgeToEdge() {
    androidx.core.view.WindowCompat.setDecorFitsSystemWindows(window, false)
    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.Q) {
        window.isStatusBarContrastEnforced = false
        window.isNavigationBarContrastEnforced = false
    }
    window.statusBarColor = android.graphics.Color.TRANSPARENT
    window.navigationBarColor = android.graphics.Color.TRANSPARENT
}

// Compose runtime 1.5+ mutableIntStateOf / mutableFloatStateOf compatibility.
fun mutableIntStateOf(value: Int): androidx.compose.runtime.MutableState<Int> =
    androidx.compose.runtime.mutableStateOf(value)

fun mutableFloatStateOf(value: Float): androidx.compose.runtime.MutableState<Float> =
    androidx.compose.runtime.mutableStateOf(value)
