package com.example.librarywidget.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import kotlinx.coroutines.launch
import kotlin.math.abs
import kotlin.math.sin

val PageTurnEasing = CubicBezierEasing(0.45f, 0.05f, 0.25f, 1f)

@Composable
fun BookPage3DFold(
    currentPage: Int,
    totalPages: Int,
    onPageChanged: (Int) -> Unit,
    modifier: Modifier = Modifier,
    pageContent: @Composable (page: Int) -> Unit
) {
    val density = LocalDensity.current.density
    val scope = rememberCoroutineScope()
    val turnAnim = remember { Animatable(0f) }

    val dragModifier = Modifier.pointerInput(currentPage, totalPages) {
        detectHorizontalDragGestures(
            onDragEnd = {
                scope.launch {
                    if (turnAnim.value > 0.35f && currentPage < totalPages) {
                        turnAnim.animateTo(
                            targetValue = 1f,
                            animationSpec = tween(durationMillis = 500, easing = PageTurnEasing)
                        )
                        onPageChanged(currentPage + 1)
                        turnAnim.snapTo(0f)
                    } else if (turnAnim.value < -0.35f && currentPage > 1) {
                        turnAnim.animateTo(
                            targetValue = -1f,
                            animationSpec = tween(durationMillis = 500, easing = PageTurnEasing)
                        )
                        onPageChanged(currentPage - 1)
                        turnAnim.snapTo(0f)
                    } else {
                        turnAnim.animateTo(
                            targetValue = 0f,
                            animationSpec = tween(durationMillis = 300, easing = PageTurnEasing)
                        )
                    }
                }
            },
            onHorizontalDrag = { _, dragAmount ->
                scope.launch {
                    val delta = -dragAmount / 1000f
                    val newTarget = (turnAnim.value + delta).coerceIn(-1f, 1f)
                    turnAnim.snapTo(newTarget)
                }
            }
        )
    }

    Box(modifier = modifier.then(dragModifier)) {
        val progress = turnAnim.value

        if (progress >= 0f) {
            if (currentPage < totalPages) {
                Box(modifier = Modifier.fillMaxSize()) {
                    pageContent(currentPage + 1)
                }
            }

            val bendFactor = sin(progress * Math.PI.toFloat())
            val baseRotationY = -168f * progress
            val flexRotationZ = -6f * bendFactor
            val archScaleX = 1f - (0.16f * bendFactor)
            val archScaleY = 1f + (0.03f * bendFactor)
            val shiftX = -20f * bendFactor * density

            val highlightPos = (progress * 1.2f).coerceIn(0.05f, 0.95f)
            val paperCurveShader = Brush.horizontalGradient(
                0.0f to Color.Black.copy(alpha = 0.38f * bendFactor),
                (highlightPos * 0.3f) to Color.Transparent,
                (highlightPos * 0.65f) to Color.White.copy(alpha = 0.35f * bendFactor),
                (highlightPos * 0.85f) to Color.Transparent,
                1.0f to Color.Black.copy(alpha = 0.32f * bendFactor)
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer {
                        this.rotationY = baseRotationY
                        this.rotationZ = flexRotationZ
                        this.scaleX = archScaleX
                        this.scaleY = archScaleY
                        this.translationX = shiftX
                        this.cameraDistance = 12f * density
                        this.transformOrigin = TransformOrigin(0f, 0.5f)
                    }
            ) {
                if (progress < 0.5f) {
                    pageContent(currentPage)
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(paperCurveShader)
                    )
                } else {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .graphicsLayer { this.rotationY = 180f }
                    ) {
                        pageContent((currentPage + 1).coerceAtMost(totalPages))
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(paperCurveShader)
                        )
                    }
                }
            }
        } else {
            val absProgress = abs(progress)
            val bendFactor = sin(absProgress * Math.PI.toFloat())

            Box(modifier = Modifier.fillMaxSize()) {
                pageContent(currentPage)
            }

            if (currentPage > 1) {
                val baseRotationY = -168f + (168f * absProgress)
                val flexRotationZ = 6f * bendFactor
                val archScaleX = 1f - (0.16f * bendFactor)
                val archScaleY = 1f + (0.03f * bendFactor)
                val shiftX = 20f * bendFactor * density

                val highlightPos = (absProgress * 1.2f).coerceIn(0.05f, 0.95f)
                val paperCurveShader = Brush.horizontalGradient(
                    0.0f to Color.Black.copy(alpha = 0.38f * bendFactor),
                    (highlightPos * 0.3f) to Color.Transparent,
                    (highlightPos * 0.65f) to Color.White.copy(alpha = 0.35f * bendFactor),
                    (highlightPos * 0.85f) to Color.Transparent,
                    1.0f to Color.Black.copy(alpha = 0.32f * bendFactor)
                )

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            this.rotationY = baseRotationY
                            this.rotationZ = flexRotationZ
                            this.scaleX = archScaleX
                            this.scaleY = archScaleY
                            this.translationX = shiftX
                            this.cameraDistance = 12f * density
                            this.transformOrigin = TransformOrigin(0f, 0.5f)
                        }
                ) {
                    if (absProgress > 0.5f) {
                        pageContent(currentPage - 1)
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(paperCurveShader)
                        )
                    } else {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .graphicsLayer { this.rotationY = 180f }
                        ) {
                            pageContent(currentPage)
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(paperCurveShader)
                            )
                        }
                    }
                }
            }
        }
    }
}
