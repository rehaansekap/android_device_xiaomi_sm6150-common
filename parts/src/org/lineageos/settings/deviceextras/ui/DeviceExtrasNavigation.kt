/*
 * Copyright (C) 2026 Lunaris AOSP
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

@file:OptIn(androidx.compose.animation.ExperimentalAnimationApi::class)

package org.lineageos.settings.deviceextras.ui

import androidx.compose.animation.with

import org.lineageos.settings.ui.compat.*

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.unit.LayoutDirection
import org.lineageos.settings.ui.theme.ExpressiveMotion

@Composable
internal fun ExtrasPageTransition(
    page: String,
    canGoBack: Boolean,
    onBack: () -> Unit,
    content: @Composable (String) -> Unit,
) {
    val direction = if (LocalLayoutDirection.current == LayoutDirection.Ltr) 1 else -1

    Box(Modifier.fillMaxSize().clipToBounds().background(MaterialTheme.colorScheme.surfaceContainer)) {
        AnimatedContent(
            targetState = page,
            modifier = Modifier.fillMaxSize(),
            transitionSpec = {
                if (targetState == "home") {
                    (slideInHorizontally(ExpressiveMotion.spatialDefault()) { -direction * it / 4 } +
                        fadeIn(ExpressiveMotion.effectsDefault()))
                        .with(slideOutHorizontally(ExpressiveMotion.spatialDefault()) { direction * it })
                        .apply { targetContentZIndex = 0f }
                        .using(null)
                } else {
                    slideInHorizontally(ExpressiveMotion.spatialDefault()) { direction * it }
                        .with(slideOutHorizontally(ExpressiveMotion.spatialDefault()) { -direction * it / 4 } +
                            fadeOut(ExpressiveMotion.effectsDefault()))
                        .apply { targetContentZIndex = 1f }
                        .using(null)
                }
            },
        ) { destination ->
            val semantics = if (destination == page) Modifier else Modifier.clearAndSetSemantics {}
            Box(Modifier.fillMaxSize().then(semantics)) { content(destination) }
        }
    }
}
