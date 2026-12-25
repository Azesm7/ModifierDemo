package com.example.modifierdemo.demos

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.modifierdemo.DemoCard

/**
 * Геометрические преобразования: rotate, scale и offset.
 */
@Composable
fun TransformModifiersDemo() {
    DemoCard(
        title = "4. rotate, scale и offset",
        description = "rotate(25f) поворачивает, scale(1.3f) масштабирует, offset(x, y) смещает компонент."
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
                .background(Color(0xFFECEFF1)),
            contentAlignment = Alignment.Center
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(32.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .rotate(25f)
                        .background(Color(0xFF1E88E5))
                )
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .scale(1.25f)
                        .background(Color(0xFF43A047))
                )
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .offset(x = (-8).dp, y = 12.dp)
                        .background(Color(0xFFFB8C00))
                )
            }
        }
    }
}
