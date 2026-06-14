package me.aydgn.direksiyonakademi.app.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import me.aydgn.direksiyonakademi.app.data.SampleData
import me.aydgn.direksiyonakademi.app.theme.LocalExtendedColors
import me.aydgn.direksiyonakademi.app.ui.AppButton
import me.aydgn.direksiyonakademi.app.ui.AppCard
import me.aydgn.direksiyonakademi.app.ui.AppChip
import me.aydgn.direksiyonakademi.app.ui.AppOptionCard
import me.aydgn.direksiyonakademi.app.ui.AppProgressBar
import me.aydgn.direksiyonakademi.app.ui.AppTopBar

private const val EXAM_DURATION_SECONDS = 45 * 60
private const val TOTAL_QUESTIONS = 50

@Composable
fun MockExamScreen(
    onFinish: (score: Int, correct: Int, wrong: Int) -> Unit,
    onBack: () -> Unit,
) {
    val ext = LocalExtendedColors.current
    var started by remember { mutableStateOf(false) }
    var remainingSeconds by remember { mutableStateOf(EXAM_DURATION_SECONDS) }
    var currentQuestion by remember { mutableStateOf(0) }
    var selectedOption by remember { mutableStateOf(-1) }
    var correctCount by remember { mutableStateOf(0) }
    var wrongCount by remember { mutableStateOf(0) }

    LaunchedEffect(started) {
        if (started) {
            while (remainingSeconds > 0) {
                delay(1000L)
                remainingSeconds--
            }
            val score = if (TOTAL_QUESTIONS > 0) (correctCount * 100) / TOTAL_QUESTIONS else 0
            onFinish(score, correctCount, wrongCount)
        }
    }

    if (!started) {
        ExamInfoScreen(
            onStart = { started = true },
            onBack = onBack,
        )
    } else {
        ExamQuestionScreen(
            questionIndex = currentQuestion,
            totalQuestions = TOTAL_QUESTIONS,
            remainingSeconds = remainingSeconds,
            selectedOption = selectedOption,
            onSelectOption = { selectedOption = it },
            onNext = {
                if (selectedOption == SampleData.practiceCorrectIndex) correctCount++ else wrongCount++
                if (currentQuestion + 1 >= TOTAL_QUESTIONS) {
                    val score = if (TOTAL_QUESTIONS > 0) ((correctCount + if (selectedOption == SampleData.practiceCorrectIndex) 0 else 0) * 100) / TOTAL_QUESTIONS else 0
                    onFinish(
                        ((correctCount) * 100) / TOTAL_QUESTIONS,
                        correctCount,
                        wrongCount,
                    )
                } else {
                    currentQuestion++
                    selectedOption = -1
                }
            },
            onFinishEarly = {
                val unanswered = TOTAL_QUESTIONS - currentQuestion
                onFinish(
                    (correctCount * 100) / TOTAL_QUESTIONS,
                    correctCount,
                    wrongCount + unanswered,
                )
            },
            onBack = onBack,
        )
    }
}

@Composable
private fun ExamInfoScreen(
    onStart: () -> Unit,
    onBack: () -> Unit,
) {
    val ext = LocalExtendedColors.current

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 0.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item { AppTopBar(title = "Deneme Sinavi", onBack = onBack) }

        item {
            AppCard(modifier = Modifier.fillMaxWidth()) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        text = "Sinav Bilgisi",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.SemiBold,
                    )
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline, thickness = 1.dp)
                    InfoRow("Soru Sayisi", "$TOTAL_QUESTIONS")
                    InfoRow("Sure", "45 dakika")
                    InfoRow("Gecme Puani", "70")
                    InfoRow("Kategoriler", "Tum kategoriler")
                }
            }
        }

        item {
            AppCard(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    AppChip(
                        text = "Premium",
                        containerColor = ext.premiumContainer,
                        contentColor = ext.premium,
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Sinirsiz Deneme",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Text(
                            text = "Premium ile sinirsiz deneme sinavi coz",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }

        item {
            AppButton(
                text = "Sinavi Baslat",
                onClick = onStart,
                modifier = Modifier.fillMaxWidth()
            )
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

@Composable
private fun ExamQuestionScreen(
    questionIndex: Int,
    totalQuestions: Int,
    remainingSeconds: Int,
    selectedOption: Int,
    onSelectOption: (Int) -> Unit,
    onNext: () -> Unit,
    onFinishEarly: () -> Unit,
    onBack: () -> Unit,
) {
    val minutes = remainingSeconds / 60
    val seconds = remainingSeconds % 60
    val timeText = "${minutes.toString().padStart(2, '0')}:${seconds.toString().padStart(2, '0')}"
    val isTimeWarning = remainingSeconds < 300

    val timerColor by animateColorAsState(
        targetValue = if (isTimeWarning) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
        animationSpec = tween(300),
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 0.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            AppTopBar(
                title = "Soru ${questionIndex + 1} / $totalQuestions",
                onBack = onBack,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(
                            if (isTimeWarning) MaterialTheme.colorScheme.errorContainer
                            else MaterialTheme.colorScheme.primaryContainer
                        )
                        .padding(horizontal = 10.dp, vertical = 6.dp),
                ) {
                    Icon(
                        imageVector = Icons.Filled.Timer,
                        contentDescription = null,
                        tint = timerColor,
                        modifier = Modifier.size(16.dp),
                    )
                    Text(
                        text = timeText,
                        style = MaterialTheme.typography.labelLarge,
                        color = timerColor,
                        fontWeight = FontWeight.Bold,
                    )
                }
            }
        }

        item {
            AppProgressBar(
                progress = (questionIndex + 1).toFloat() / totalQuestions,
            )
        }

        item {
            Text(
                text = "Asagidaki trafik isareti ne anlama gelir?",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
            )
        }

        itemsIndexed(SampleData.practiceOptions) { index, option ->
            AppOptionCard(
                label = SampleData.optionLabels[index],
                text = option,
                isSelected = selectedOption == index,
                isCorrect = null,
                onClick = { onSelectOption(index) },
            )
        }

        item {
            Spacer(modifier = Modifier.height(8.dp))
            if (selectedOption >= 0) {
                AppButton(
                    text = if (questionIndex + 1 >= totalQuestions) "Sinavi Bitir" else "Sonraki Soru",
                    onClick = onNext,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(text = label, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(text = value, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface, fontWeight = FontWeight.Medium)
    }
}
