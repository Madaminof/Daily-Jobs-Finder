package com.example.dailyjobsfinder.presentation.HomeScreen.WorkerHomescreen.Utils

import android.util.Log
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit
import kotlin.math.abs

fun formatJobDateFromCombinedString(combinedDateString: String): String {
    val parts = combinedDateString.split(", ", limit = 2)
    if (parts.size != 2) {
        return combinedDateString
    }

    val datePart = parts[0] // "4-11-2025"
    val timeRangePart = parts[1] // "18:00 - 17:00"

    val inputFormat = SimpleDateFormat("d-M-yyyy", Locale.getDefault())

    val outputFormat = SimpleDateFormat("d-MMMM", Locale("uz", "UZ"))

    return try {
        val date: Date? = inputFormat.parse(datePart)

        if (date != null) {
            val formattedDate = outputFormat.format(date)

            "${formattedDate.lowercase(Locale.getDefault())}, $timeRangePart"
        } else {
            combinedDateString
        }
    } catch (e: Exception) {
        e.printStackTrace()
        combinedDateString
    }
}

fun formatRelativeTime(postedTimeMillis: Long): String {
    val now = System.currentTimeMillis()

    val diff = abs(now - postedTimeMillis)

    return when {
        diff < TimeUnit.MINUTES.toMillis(1) -> "Hozircha"

        diff < TimeUnit.HOURS.toMillis(1) -> {
            val minutes = TimeUnit.MILLISECONDS.toMinutes(diff)
            "$minutes daqiqa oldin"
        }

        diff < TimeUnit.DAYS.toMillis(1) -> {
            val hours = TimeUnit.MILLISECONDS.toHours(diff)
            "$hours soat oldin"
        }
        diff < TimeUnit.DAYS.toMillis(2) -> "Kecha"
        diff < TimeUnit.DAYS.toMillis(30) -> {
            val days = TimeUnit.MILLISECONDS.toDays(diff)
            "$days kun oldin"
        }
        diff < TimeUnit.DAYS.toMillis(365) -> {
            val days = TimeUnit.MILLISECONDS.toDays(diff)

            val months = days / 30
            "$months oy oldin"
        }
        else -> {
            val years = TimeUnit.MILLISECONDS.toDays(diff) / 365
            "$years yil oldin"
        }
    }
}

fun getCurrentFormattedPostTime(): String {
    // API talab qiladigan format (Masalan: Nov 4, 2025 9:15:55 PM)
    val formatter = SimpleDateFormat("MMM d, yyyy h:mm:ss a", Locale.ENGLISH)
    return formatter.format(Date())
}

fun String?.toJobPostSortTime(): Long {
    if (this.isNullOrEmpty()) return 0L

    // Logcat ma'lumotlariga asoslangan barcha mumkin bo'lgan formatlar:
    val formats = listOf(
        // 1. Format: Nov 3, 2025 11:46:06 PM (AM/PM bilan)
        SimpleDateFormat("MMM d, yyyy h:mm:ss a", Locale.ENGLISH),
        // 2. Format: Nov 4, 2025 17:45:21 (24 soatlik)
        SimpleDateFormat("MMM d, yyyy HH:mm:ss", Locale.ENGLISH),
        // 3. Ehtimoliy Format: Faqat Vaqt va Sanani O'zbekcha qabul qilish
        SimpleDateFormat("MMM d, yyyy HH:mm:ss", Locale.getDefault())
    )

    for (format in formats) {
        try {
            val date: Date? = format.parse(this)
            if (date != null) {
                return date.time
            }
        } catch (e: Exception) {
            continue
        }
    }
    Log.e("DateConverter", "PostedAt: Vaqt formatini o'qishda xatolik yuz berdi: $this")

    return 0L
}
