package com.example.modifierdemo.demos

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.modifierdemo.DemoCard

/**
 * Порядок применения модификаторов важен: background перед padding
 * закрашивает и область отступа, а padding перед background — только содержимое.
 */
@Composable
fun PaddingOrderDemo() {
    DemoCard(
        title = "2. Порядок background и padding",
        description = "Слева фон закрашивает отступ (background → padding), справа отступ остаётся прозрачным (padding → background)."
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Box(
                    modifier = Modifier
                        .background(Color(0xFF00897B))
                        .padding(16.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .background(Color.White)
                    )
                }
                Text("background → padding", style = MaterialTheme.typography.labelSmall)
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Box(
                    modifier = Modifier
                        .padding(16.dp)
                        .background(Color(0xFF00897B))
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .background(Color.White)
                    )
                }
                Text("padding → background", style = MaterialTheme.typography.labelSmall)
            }
        }
    }
}
