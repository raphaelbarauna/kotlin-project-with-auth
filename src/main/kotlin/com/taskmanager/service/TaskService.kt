package com.taskmanager.service

import com.taskmanager.dto.TaskRequest
import com.taskmanager.dto.TaskResponse
import com.taskmanager.dto.TaskUpdateRequest
import com.taskmanager.model.Task
import com.taskmanager.model.TaskStatus
import com.taskmanager.repository.TaskRepository
import com.taskmanager.repository.UserRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime

@Service
class TaskService(
    private val taskRepository: TaskRepository,
    private val userRepository: UserRepository,
    private val taskAlertService: TaskAlertService
) {

    @Transactional
    fun createTask(userId: Long, request: TaskRequest): TaskResponse {
        val user = userRepository.findById(userId)
            .orElseThrow { IllegalArgumentException("User not found") }

        val task = Task(
            name = request.name,
            description = request.description,
            startDate = request.startDate,
            endDate = request.endDate,
            priority = request.priority,
            user = user
        )

        val savedTask = taskRepository.save(task)
        return convertToResponse(savedTask)
    }

    @Transactional
    fun updateTask(taskId: Long, request: TaskUpdateRequest): TaskResponse {
        val task = taskRepository.findById(taskId)
            .orElseThrow { IllegalArgumentException("Task not found") }

        request.name?.let { task.name = it }
        request.description?.let { task.description = it }
        request.status?.let { task.status = it }
        request.startDate?.let { task.startDate = it }
        request.endDate?.let { task.endDate = it }
        request.priority?.let { task.priority = it }

        val updatedTask = taskRepository.save(task)
        return convertToResponse(updatedTask)
    }

    fun getUserTasks(userId: Long): List<TaskResponse> {
        val user = userRepository.findById(userId)
            .orElseThrow { IllegalArgumentException("User not found") }

        return taskRepository.findByUser(user).map { convertToResponse(it) }
    }

    fun getUserTasksByDateRange(userId: Long, start: LocalDateTime, end: LocalDateTime): List<TaskResponse> {
        val user = userRepository.findById(userId)
            .orElseThrow { IllegalArgumentException("User not found") }

        return taskRepository.findByUserAndStartDateBetween(user, start, end)
            .map { convertToResponse(it) }
    }

    @Transactional
    fun completeTask(taskId: Long): TaskResponse {
        val task = taskRepository.findById(taskId)
            .orElseThrow { IllegalArgumentException("Task not found") }

        task.status = TaskStatus.COMPLETED
        task.endDate = LocalDateTime.now()

        val updatedTask = taskRepository.save(task)
        return convertToResponse(updatedTask)
    }

    private fun convertToResponse(task: Task): TaskResponse {
        return TaskResponse(
            id = task.id,
            name = task.name,
            description = task.description,
            status = task.status,
            startDate = task.startDate,
            endDate = task.endDate,
            priority = task.priority,
            createdAt = task.createdAt,
            alerts = taskAlertService.getTaskAlerts(task.id)
        )
    }
} 