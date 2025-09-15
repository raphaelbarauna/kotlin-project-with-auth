package com.taskmanager.dto

import com.taskmanager.model.TaskPriority
import com.taskmanager.model.TaskStatus
import java.time.LocalDateTime

data class TaskRequest(
    val name: String,
    val description: String?,
    val startDate: LocalDateTime,
    val endDate: LocalDateTime?,
    val priority: TaskPriority
)

data class TaskResponse(
    val id: Long,
    val name: String,
    val description: String?,
    val status: TaskStatus,
    val startDate: LocalDateTime,
    val endDate: LocalDateTime?,
    val priority: TaskPriority,
    val createdAt: LocalDateTime,
    val alerts: List<TaskAlertResponse>
)

data class TaskUpdateRequest(
    val name: String?,
    val description: String?,
    val status: TaskStatus?,
    val startDate: LocalDateTime?,
    val endDate: LocalDateTime?,
    val priority: TaskPriority?
) 