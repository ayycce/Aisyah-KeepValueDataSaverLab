package id.antasari.p5datasave_aisyah.ui.components // <-- Package-mu

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GradientCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    chips: List<String> = emptyList(),
    from: Color, // Warna awal gradasi
    to: Color,   // Warna akhir gradasi
    onClick: () -> Unit
) {
    val grad = Brush.linearGradient(listOf(from, to)) // Membuat gradasi
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp)) // Bikin lebih bulat/lucu
            .clickable(onClick = onClick),
        tonalElevation = 2.dp
    ) {
        Box(
            modifier = Modifier
                .background(grad) // Terapkan gradasi
                .padding(20.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(28.dp))
                    Text(title, color = Color.White, style = MaterialTheme.typography.titleMedium)
                }
                if (subtitle.isNotEmpty()) {
                    Text(
                        subtitle,
                        color = Color.White.copy(alpha = 0.85f),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
                if (chips.isNotEmpty()) {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        chips.forEach { AisyahChip(it, onGradient = true) } // <-- Pakai AisyahChip
                    }
                }
            }
        }
    }
}