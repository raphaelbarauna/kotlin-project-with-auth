package com.taskmanager.repository

import com.taskmanager.model.Task
import com.taskmanager.model.TaskAlert
import org.springframework.data.jpa.repository.JpaRepository
import java.time.LocalDateTime

interface TaskAlertRepository : JpaRepository<TaskAlert, Long> {
    fun findByTaskAndAlertTimeBefore(task: Task, time: LocalDateTime): List<TaskAlert>
    fun findByTaskAndIsRead(task: Task, isRead: Boolean): List<TaskAlert>
} 