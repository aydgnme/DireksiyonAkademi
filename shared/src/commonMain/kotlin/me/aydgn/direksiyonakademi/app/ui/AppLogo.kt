package me.aydgn.direksiyonakademi.app.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun SteeringWheelIcon(
    modifier: Modifier = Modifier,
    size: Dp = 64.dp,
    color: Color = MaterialTheme.colorScheme.onPrimary,
) {
    Canvas(
        modifier = modifier
            .size(size)
            .semantics { contentDescription = "Direksiyon Akademi logosu" }
    ) {
        val center = Offset(this.size.width / 2f, this.size.height / 2f)
        val outerRadius = this.size.minDimension / 2f * 0.88f
        val innerRadius = outerRadius * 0.35f
        val strokeWidth = this.size.minDimension * 0.08f
        val spokeStroke = this.size.minDimension * 0.07f

        drawCircle(
            color = color,
            radius = outerRadius,
            center = center,
            style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
        )

        drawCircle(
            color = color,
            radius = innerRadius,
            center = center,
            style = Stroke(width = strokeWidth * 0.7f, cap = StrokeCap.Round)
        )

        val spokeAngles = listOf(90f, 210f, 330f)
        spokeAngles.forEach { angleDeg ->
            val angleRad = angleDeg.toDouble() * PI / 180.0
            val startX = center.x + innerRadius * cos(angleRad).toFloat()
            val startY = center.y + innerRadius * sin(angleRad).toFloat()
            val endX = center.x + (outerRadius - strokeWidth / 2f) * cos(angleRad).toFloat()
            val endY = center.y + (outerRadius - strokeWidth / 2f) * sin(angleRad).toFloat()

            drawLine(
                color = color,
                start = Offset(startX, startY),
                end = Offset(endX, endY),
                strokeWidth = spokeStroke,
                cap = StrokeCap.Round
            )
        }

        drawCircle(
            color = color,
            radius = innerRadius * 0.35f,
            center = center,
        )
    }
}

@Composable
fun AppLogo(
    modifier: Modifier = Modifier,
    iconSize: Dp = 56.dp,
    color: Color = MaterialTheme.colorScheme.onPrimary,
    textColor: Color = MaterialTheme.colorScheme.onPrimary,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        SteeringWheelIcon(size = iconSize, color = color)
        Spacer(modifier = Modifier.width(14.dp))
        Column(verticalArrangement = Arrangement.spacedBy(0.dp)) {
            Text(
                text = "Direksiyon",
                style = MaterialTheme.typography.headlineMedium,
                color = textColor,
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = "Akademi",
                style = MaterialTheme.typography.titleLarge,
                color = textColor.copy(alpha = 0.8f),
                fontWeight = FontWeight.Normal,
            )
        }
    }
}

@Composable
fun AppLogoVertical(
    modifier: Modifier = Modifier,
    iconSize: Dp = 72.dp,
    color: Color = MaterialTheme.colorScheme.onPrimary,
    textColor: Color = MaterialTheme.colorScheme.onPrimary,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        SteeringWheelIcon(size = iconSize, color = color)
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "Direksiyon",
                style = MaterialTheme.typography.headlineLarge,
                color = textColor,
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = "Akademi",
                style = MaterialTheme.typography.titleLarge,
                color = textColor.copy(alpha = 0.8f),
                fontWeight = FontWeight.Normal,
            )
        }
    }
}
