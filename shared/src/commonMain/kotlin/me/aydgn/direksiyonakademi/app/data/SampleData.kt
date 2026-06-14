package me.aydgn.direksiyonakademi.app.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Handshake
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.Settings
import me.aydgn.direksiyonakademi.app.domain.Category
import me.aydgn.direksiyonakademi.app.theme.AppColors

object SampleData {

    val categories = listOf(
        Category(
            "traffic_environment", "Trafik ve Cevre Bilgisi", "Kurallar, isaretler ve guvenli trafik.",
            icon = Icons.Filled.DirectionsCar,
            accentColor = AppColors.TrafficBlue,
            accentContainerColor = AppColors.TrafficBlueContainer,
        ),
        Category(
            "first_aid", "Ilk Yardim", "Kaza aninda temel mudahale bilgileri.",
            icon = Icons.Filled.LocalHospital,
            accentColor = AppColors.FirstAidRed,
            accentContainerColor = AppColors.FirstAidRedContainer,
        ),
        Category(
            "vehicle_technical", "Motor ve Arac Teknigi", "Arac bakimi ve temel teknik bilgiler.",
            icon = Icons.Filled.Settings,
            accentColor = AppColors.VehicleOrange,
            accentContainerColor = AppColors.VehicleOrangeContainer,
        ),
        Category(
            "traffic_etiquette", "Trafik Adabi", "Saygili ve sorumlu surus davranislari.",
            icon = Icons.Filled.Handshake,
            accentColor = AppColors.EtiquetteGreen,
            accentContainerColor = AppColors.EtiquetteGreenContainer,
        ),
    )

    val categoryProgress = mapOf(
        "traffic_environment" to 0.80f,
        "first_aid" to 0.45f,
        "vehicle_technical" to 0.30f,
        "traffic_etiquette" to 0.65f,
    )

    val categoryQuestions = mapOf(
        "traffic_environment" to 48,
        "first_aid" to 24,
        "vehicle_technical" to 18,
        "traffic_etiquette" to 12,
    )

    val lessons = listOf(
        1 to "Trafik Isaretleri",
        2 to "Yol Cizgileri ve Anlamlari",
        3 to "Gecis Ustunlugu Kurallari",
        4 to "Hiz Sinirlamalari",
        5 to "Durakma ve Park Etme",
        6 to "Kavsaklar ve Donemecler",
    )

    val mistakes = listOf(
        Triple("Trafik", "Duraklamak yasaktir isareti...", "aktif"),
        Triple("Ilk Yardim", "Suni solunum nasil yapilir?", "aktif"),
        Triple("Motor", "Fren balatasi ne ise yarar?", "iyilesiyor"),
        Triple("Trafik", "Kavsakta gecis onceligi...", "aktif"),
        Triple("Adab", "Okul bolgelerinde hiz siniri...", "cozuldu"),
    )

    val practiceOptions = listOf(
        "Park etmek yasaktir",
        "Duraklamak yasaktir",
        "Yol ver",
        "Giris yasaktir",
    )

    const val practiceCorrectIndex = 1

    val optionLabels = listOf("A", "B", "C", "D")
}
