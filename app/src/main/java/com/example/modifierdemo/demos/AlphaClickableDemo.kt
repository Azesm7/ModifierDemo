package com.example.modifierdemo.demos

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.modifierdemo.DemoCard

/**
 * clickable обрабатывает нажатия, alpha управляет прозрачностью компонента.
 */
@Composable
fun AlphaClickableDemo() {
    var fullyOpaque by remember { mutableStateOf(true) }
    var clicks by remember { mutableIntStateOf(0) }

    DemoCard(
        title = "5. clickable и alpha",
        description = "Нажатие на квадрат увеличивает счётчик; кнопка переключает прозрачность через alpha."
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .alpha(if (fullyOpaque) 1f else 0.35f)
                    .background(Color(0xFFEF6C00))
                    .clickable { clicks++ },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Нажми",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
            Text("Количество нажатий: $clicks")
            TextButton(onClick = { fullyOpaque = !fullyOpaque }) {
                Text(
                    if (fullyOpaque) "Сделать полупрозрачным (alpha = 0.35f)"
                    else "Вернуть непрозрачность (alpha = 1f)"
                )
            }
        }
    }
}
