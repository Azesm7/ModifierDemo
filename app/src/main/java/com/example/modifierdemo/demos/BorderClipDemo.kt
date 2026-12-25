package com.example.modifierdemo.demos

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.modifierdemo.DemoCard

/**
 * clip обрезает содержимое по форме, border рисует рамку по той же форме.
 */
@Composable
fun BorderClipDemo() {
    val roundedShape = RoundedCornerShape(24.dp)

    DemoCard(
        title = "3. clip и border",
        description = "clip(RoundedCornerShape) и clip(CircleShape) обрезают фон, border рисует рамку по форме."
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .clip(roundedShape)
                    .background(Color(0xFF6A1B9A))
                    .border(3.dp, Color(0xFFFFC107), roundedShape)
            )
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFAD1457))
                    .border(3.dp, Color.White, CircleShape)
            )
        }
    }
}
