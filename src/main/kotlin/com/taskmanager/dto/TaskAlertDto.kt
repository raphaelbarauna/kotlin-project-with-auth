package com.taskmanager.dto

import java.time.LocalDateTime

data class TaskAlertRequest(
    val taskId: Long,
    val alertTime: LocalDateTime,
    val message: String
)

data class TaskAlertResponse(
    val id: Long,
    val taskId: Long,
    val taskName: String,
    val alertTime: LocalDateTime,
    val message: String,
    val isRead: Boolean,
    val createdAt: LocalDateTime
) 