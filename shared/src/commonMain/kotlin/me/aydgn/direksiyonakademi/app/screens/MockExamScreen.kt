package me.aydgn.direksiyonakademi.app.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import me.aydgn.direksiyonakademi.app.theme.LocalExtendedColors
import me.aydgn.direksiyonakademi.app.ui.AppButton
import me.aydgn.direksiyonakademi.app.ui.AppCard
import me.aydgn.direksiyonakademi.app.ui.AppChip
import me.aydgn.direksiyonakademi.app.ui.AppOptionCard
import me.aydgn.direksiyonakademi.app.ui.AppProgressBar
import me.aydgn.direksiyonakademi.app.ui.AppTopBar
import me.aydgn.direksiyonakademi.app.viewmodel.ExamUiState

private val optionLabels = listOf("A", "B", "C", "D")

@Composable
fun MockExamScreen(
    state: ExamUiState,
    onStart: () -> Unit,
    onSelectOption: (Int) -> Unit,
    onNextQuestion: () -> Unit,
    onFinishEarly: () -> Unit,
    onFinish: () -> Unit,
    onTick: () -> Unit,
    onBack: () -> Unit,
) {
    if (state.finished) {
        onFinish()
        return
    }

    LaunchedEffect(state.started, state.finished) {
        if (state.started && !state.finished) {
            while (true) {
                delay(1000L)
                onTick()
            }
        }
    }

    if (!state.started) {
        ExamInfoScreen(onStart = onStart, onBack = onBack)
    } else {
        ExamQuestionScreen(
            state = state,
            onSelectOption = onSelectOption,
            onNextQuestion = onNextQuestion,
            onFinishEarly = onFinishEarly,
            onBack = onBack,
        )
    }
}

@Composable
private fun ExamInfoScreen(onStart: () -> Unit, onBack: () -> Unit) {
    val ext = LocalExtendedColors.current

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 0.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item { AppTopBar(title = "Deneme Sinavi", onBack = onBack) }

        item {
            AppCard(modifier = Modifier.fillMaxWidth()) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Sinav Bilgisi", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onSurface, fontWeight = FontWeight.SemiBold)
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline, thickness = 1.dp)
                    InfoRow("Soru Sayisi", "50")
                    InfoRow("Sure", "45 dakika")
                    InfoRow("Gecme Puani", "70")
                    InfoRow("Kategoriler", "Tum kategoriler")
                }
            }
        }

        item {
            AppCard(modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    AppChip(text = "Premium", containerColor = ext.premiumContainer, contentColor = ext.premium)
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Sinirsiz Deneme", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onSurface)
                        Text("Premium ile sinirsiz deneme sinavi coz", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }

        item { AppButton(text = "Sinavi Baslat", onClick = onStart, modifier = Modifier.fillMaxWidth()) }
        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

@Composable
private fun ExamQuestionScreen(
    state: ExamUiState,
    onSelectOption: (Int) -> Unit,
    onNextQuestion: () -> Unit,
    onFinishEarly: () -> Unit,
    onBack: () -> Unit,
) {
    val question = state.currentQuestion ?: return
    val minutes = state.remainingSeconds / 60
    val seconds = state.remainingSeconds % 60
    val timeText = "${minutes.toString().padStart(2, '0')}:${seconds.toString().padStart(2, '0')}"
    val isTimeWarning = state.remainingSeconds < 300
    val options = listOf(question.optionA, question.optionB, question.optionC, question.optionD)

    val timerColor by animateColorAsState(
        targetValue = if (isTimeWarning) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
        animationSpec = tween(300),
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 0.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            AppTopBar(title = "Soru ${state.currentIndex + 1} / ${state.totalQuestions}", onBack = onBack) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (isTimeWarning) MaterialTheme.colorScheme.errorContainer else MaterialTheme.colorScheme.primaryContainer)
                        .padding(horizontal = 10.dp, vertical = 6.dp),
                ) {
                    Icon(Icons.Filled.Timer, null, tint = timerColor, modifier = Modifier.size(16.dp))
                    Text(timeText, style = MaterialTheme.typography.labelLarge, color = timerColor, fontWeight = FontWeight.Bold)
                }
            }
        }

        item { AppProgressBar(progress = state.progress) }

        item {
            Text(question.questionText, style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.onBackground)
        }

        itemsIndexed(options) { index, option ->
            AppOptionCard(
                label = optionLabels[index],
                text = option,
                isSelected = state.selectedOption == index,
                isCorrect = null,
                onClick = { onSelectOption(index) },
            )
        }

        item {
            Spacer(modifier = Modifier.height(8.dp))
            if (state.selectedOption >= 0) {
                AppButton(
                    text = if (state.currentIndex + 1 >= state.totalQuestions) "Sinavi Bitir" else "Sonraki Soru",
                    onClick = onNextQuestion,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface, fontWeight = FontWeight.Medium)
    }
}
