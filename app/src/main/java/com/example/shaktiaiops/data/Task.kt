package com.example.shaktiaiops.data

import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.UUID

data class Task(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val category: String, // Health, Logistics, Personnel, Security
    val priority: String, // normal, high, critical
    val due: String,      // ISO datetime or formatted string
    val done: Boolean = false
)

object SampleTasks {
    fun defaultTasks(): List<Task> {
        val now = LocalDateTime.now()
        return listOf(
            Task(
                title = "Inspect medical supplies & trauma kits",
                category = "Health",
                priority = "critical",
                due = now.plusHours(3).format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
            ),
            Task(
                title = "Coordinate logistics transport for Sector 4",
                category = "Logistics",
                priority = "high",
                due = now.plusHours(7).format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
            ),
            Task(
                title = "Personnel readiness briefing - Team Falcon",
                category = "Personnel",
                priority = "normal",
                due = now.plusDays(1).format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
            )
        )
    }
}
