package com.oleksandrov.cmp.arch.playground.presentation.core.ui

import android.graphics.BlurMaskFilter
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.nativePaint

internal actual fun Paint.setMaskFilter(blurRadius: Float) {
    this.nativePaint.maskFilter = BlurMaskFilter(blurRadius, BlurMaskFilter.Blur.NORMAL)
}
