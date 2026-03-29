package com.tienthong.app.utils

import java.util.concurrent.TimeUnit

fun formatRelativeVi(createdAtMs: Long): String {
    val diff = System.currentTimeMillis() - createdAtMs
    val mins = TimeUnit.MILLISECONDS.toMinutes(diff)
    val hours = TimeUnit.MILLISECONDS.toHours(diff)
    val days = TimeUnit.MILLISECONDS.toDays(diff)
    return when {
        mins < 1 -> "Vừa xong"
        mins < 60 -> "$mins phút trước"
        hours < 24 -> "$hours giờ trước"
        days < 7 -> "$days ngày trước"
        else -> "${days / 7} tuần trước"
    }
}
