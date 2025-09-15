package com.taskmanager.service

import com.taskmanager.dto.TaskAlertRequest
import com.taskmanager.dto.TaskAlertResponse
import com.taskmanager.model.TaskAlert
import com.taskmanager.repository.TaskAlertRepository
import com.taskmanager.repository.TaskRepository
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime

@Service
class TaskAlertService(
    private val taskAlertRepository: TaskAlertRepository,
    private val taskRepository: TaskRepository
) {

    @Transactional
    fun createTaskAlert(request: TaskAlertRequest): TaskAlertResponse {
        val task = taskRepository.findById(request.taskId)
            .orElseThrow { IllegalArgumentException("Task not found") }

        val alert = TaskAlert(
            task = task,
            alertTime = request.alertTime,
            message = request.message
        )

        val savedAlert = taskAlertRepository.save(alert)
        return convertToResponse(savedAlert)
    }

    fun getTaskAlerts(taskId: Long): List<TaskAlertResponse> {
        val task = taskRepository.findById(taskId)
            .orElseThrow { IllegalArgumentException("Task not found") }

        return taskAlertRepository.findByTaskAndIsRead(task, false)
            .map { convertToResponse(it) }
    }

    @Transactional
    fun markAlertAsRead(alertId: Long) {
        val alert = taskAlertRepository.findById(alertId)
            .orElseThrow { IllegalArgumentException("Alert not found") }

        alert.isRead = true
        taskAlertRepository.save(alert)
    }

    @Scheduled(fixedRateString = "\${task.notification.check-interval}")
    fun checkAndSendAlerts() {
        val now = LocalDateTime.now()
        taskRepository.findAll().forEach { task ->
            taskAlertRepository.findByTaskAndAlertTimeBefore(task, now)
                .filter { !it.isRead }
                .forEach { alert ->
                    // Here you would implement the actual notification sending logic
                    // This could be through email, push notifications, etc.
                    println("Sending alert for task ${task.name}: ${alert.message}")
                }
        }
    }

    private fun convertToResponse(alert: TaskAlert): TaskAlertResponse {
        return TaskAlertResponse(
            id = alert.id,
            taskId = alert.task.id,
            taskName = alert.task.name,
            alertTime = alert.alertTime,
            message = alert.message,
            isRead = alert.isRead,
            createdAt = alert.createdAt
        )
    }
} 