package me.aydgn.direksiyonakademi.app.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import me.aydgn.direksiyonakademi.app.ui.AppButton
import me.aydgn.direksiyonakademi.app.ui.AppCard
import me.aydgn.direksiyonakademi.app.ui.AppChip
import me.aydgn.direksiyonakademi.app.ui.AppTopBar

@Composable
fun LessonDetailScreen(
    categoryId: String,
    lessonId: Int,
    onPractice: () -> Unit,
    onBack: () -> Unit,
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 0.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item { AppTopBar(title = "Trafik Isaretleri", onBack = onBack) }

        item { AppChip(text = "Trafik ve Cevre Bilgisi") }

        item {
            Text(
                text = "Trafik isaretleri, surus sirasinda sizi yonlendiren ve bilgilendiren gorsel elemanlaridir. Uc ana gruba ayrilir:",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground,
            )
        }

        item {
            LessonSection(
                title = "Uyari Isaretleri",
                body = "Ilerideki tehlike veya degisikligi onceden bildirir. Genellikle ucgen seklindedir ve kirmizi kenarli beyaz zemin uzerine siyah sembol icerirler.",
            )
        }

        item {
            LessonSection(
                title = "Yasaklama Isaretleri",
                body = "Belirli bir hareketi yasaklar. Daire seklinde, kirmizi kenarli ve beyaz zemin uzerindedir.",
            )
        }

        item {
            LessonSection(
                title = "Bilgi Isaretleri",
                body = "Yol, yon ve mesafe gibi bilgiler verir. Genellikle dikdortgen veya kare seklindedir ve mavi veya yesil zemin uzerinde beyaz semboller icerir.",
            )
        }

        item { HorizontalDivider(color = MaterialTheme.colorScheme.outline, thickness = 1.dp) }

        item {
            AppButton(
                text = "Dersi Tamamla ve Sorulara Gec",
                onClick = onPractice,
                modifier = Modifier.fillMaxWidth()
            )
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

@Composable
private fun LessonSection(title: String, body: String) {
    AppCard(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurface,
            fontWeight = FontWeight.SemiBold,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = body,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
