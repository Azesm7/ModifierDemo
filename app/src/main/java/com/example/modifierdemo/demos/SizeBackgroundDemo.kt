package com.example.modifierdemo.demos

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.modifierdemo.DemoCard

/**
 * Модификаторы size и background: задаём фиксированный размер квадрата
 * и заливаем его цветом.
 */
@Composable
fun SizeBackgroundDemo() {
    DemoCard(
        title = "1. size и background",
        description = "size(120.dp) задаёт размеры компонента, background(Color) рисует фон."
    ) {
        Box(
            modifier = Modifier
                .size(120.dp)
                .background(Color(0xFF1565C0))
        )
    }
}
