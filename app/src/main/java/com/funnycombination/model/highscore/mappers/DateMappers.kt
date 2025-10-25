package com.funnycombination.model.highscore.mappers

import org.threeten.bp.Instant
import org.threeten.bp.ZoneId
import org.threeten.bp.format.DateTimeFormatter

private val dateFormatter: DateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")

fun formatDateMillisToYMD(dateMillis: Long, zoneId: ZoneId = ZoneId.systemDefault()): String {
    val instant = Instant.ofEpochMilli(dateMillis)
    return dateFormatter.format(instant.atZone(zoneId))
}