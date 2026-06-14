package me.aydgn.direksiyonakademi.app.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import me.aydgn.direksiyonakademi.app.theme.AppColors
import me.aydgn.direksiyonakademi.app.theme.LocalExtendedColors
import me.aydgn.direksiyonakademi.app.ui.AppButton
import me.aydgn.direksiyonakademi.app.ui.AppCard
import me.aydgn.direksiyonakademi.app.ui.AppOptionCard
import kotlin.math.PI

@Composable
fun OnboardingScreen(onFinish: () -> Unit) {
    var selectedGoal by remember { mutableStateOf(-1) }
    val ext = LocalExtendedColors.current

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // Hero illustration
        item {
            Spacer(modifier = Modifier.height(16.dp))
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center,
            ) {
                OnboardingIllustration()
            }
        }

        // Welcome text
        item {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = "Hosgeldin",
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Ehliyet teorik sinavi icin hedefini belirle\nve calismaya basla.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )
            }
        }

        // Step indicators
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                StepFeatureCard(
                    icon = Icons.Filled.School,
                    title = "4 Kategori",
                    description = "Trafik, Ilk Yardim, Motor, Adab",
                    color = AppColors.TrafficBlue,
                    containerColor = AppColors.TrafficBlueContainer,
                    modifier = Modifier.weight(1f),
                )
                StepFeatureCard(
                    icon = Icons.Filled.DirectionsCar,
                    title = "B Sinifi",
                    description = "Otomobil ehliyet hedefi",
                    color = AppColors.EtiquetteGreen,
                    containerColor = AppColors.EtiquetteGreenContainer,
                    modifier = Modifier.weight(1f),
                )
                StepFeatureCard(
                    icon = Icons.Filled.EmojiEvents,
                    title = "Deneme",
                    description = "Gercek sinav formati",
                    color = AppColors.VehicleOrange,
                    containerColor = AppColors.VehicleOrangeContainer,
                    modifier = Modifier.weight(1f),
                )
            }
        }

        // Goal section
        item {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Gunluk calisma hedefin",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground,
                fontWeight = FontWeight.SemiBold,
            )
        }

        val goals = listOf(
            "10 dakika" to "Hafif tempolu calisma",
            "15 dakika" to "Dengeli ve etkili calisma",
            "30 dakika" to "Yogun hazirlik",
            "45 dakika" to "Hizli sinav hedefi",
        )

        itemsIndexed(goals) { index, (title, desc) ->
            AppOptionCard(
                label = "${index + 1}",
                text = "$title — $desc",
                isSelected = selectedGoal == index,
                isCorrect = null,
                onClick = { selectedGoal = index },
            )
        }

        item {
            Spacer(modifier = Modifier.height(8.dp))
            AppButton(
                text = "Calismaya Basla",
                onClick = onFinish,
                enabled = selectedGoal >= 0,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun OnboardingIllustration() {
    val primary = MaterialTheme.colorScheme.primary
    val primaryContainer = MaterialTheme.colorScheme.primaryContainer
    val success = LocalExtendedColors.current.success
    val successContainer = LocalExtendedColors.current.successContainer

    Canvas(modifier = Modifier.size(140.dp)) {
        val cx = size.width / 2
        val cy = size.height / 2
        val radius = size.width * 0.42f
        val strokeWidth = 10f

        // Outer ring - progress arc
        drawArc(
            color = primaryContainer,
            startAngle = 0f,
            sweepAngle = 360f,
            useCenter = false,
            topLeft = Offset(cx - radius, cy - radius),
            size = Size(radius * 2, radius * 2),
            style = Stroke(width = strokeWidth, cap = StrokeCap.Round),
        )
        drawArc(
            color = primary,
            startAngle = -90f,
            sweepAngle = 270f,
            useCenter = false,
            topLeft = Offset(cx - radius, cy - radius),
            size = Size(radius * 2, radius * 2),
            style = Stroke(width = strokeWidth, cap = StrokeCap.Round),
        )

        // Inner ring
        val innerRadius = radius * 0.7f
        drawArc(
            color = successContainer,
            startAngle = 0f,
            sweepAngle = 360f,
            useCenter = false,
            topLeft = Offset(cx - innerRadius, cy - innerRadius),
            size = Size(innerRadius * 2, innerRadius * 2),
            style = Stroke(width = 6f, cap = StrokeCap.Round),
        )
        drawArc(
            color = success,
            startAngle = -90f,
            sweepAngle = 200f,
            useCenter = false,
            topLeft = Offset(cx - innerRadius, cy - innerRadius),
            size = Size(innerRadius * 2, innerRadius * 2),
            style = Stroke(width = 6f, cap = StrokeCap.Round),
        )

        // Center dot
        drawCircle(
            color = primary,
            radius = 12f,
            center = Offset(cx, cy),
        )

        // Decorative dots
        val dotRadius = 4f
        for (i in 0 until 4) {
            val angle = (i * 90.0 - 45.0) * PI / 180.0
            val dotX = cx + (radius + 16f) * kotlin.math.cos(angle).toFloat()
            val dotY = cy + (radius + 16f) * kotlin.math.sin(angle).toFloat()
            drawCircle(
                color = primary.copy(alpha = 0.3f),
                radius = dotRadius,
                center = Offset(dotX, dotY),
            )
        }
    }
}

@Composable
private fun StepFeatureCard(
    icon: ImageVector,
    title: String,
    description: String,
    color: androidx.compose.ui.graphics.Color,
    containerColor: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surface)
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(containerColor),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = color,
                modifier = Modifier.size(18.dp),
            )
        }
        Text(
            text = title,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurface,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center,
        )
        Text(
            text = description,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            maxLines = 2,
        )
    }
}
