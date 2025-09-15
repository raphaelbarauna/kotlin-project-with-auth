package com.taskmanager.controller

import com.taskmanager.dto.TaskRequest
import com.taskmanager.dto.TaskResponse
import com.taskmanager.dto.TaskUpdateRequest
import com.taskmanager.security.UserPrincipal
import com.taskmanager.service.TaskService
import org.springframework.format.annotation.DateTimeFormat
import org.springframework.http.ResponseEntity
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.web.bind.annotation.*
import java.time.LocalDateTime

@RestController
@RequestMapping("/api/tasks")
class TaskController(
    private val taskService: TaskService
) {

    @PostMapping
    fun createTask(
        @AuthenticationPrincipal userPrincipal: UserPrincipal,
        @RequestBody request: TaskRequest
    ): ResponseEntity<TaskResponse> {
        val task = taskService.createTask(userPrincipal.id, request)
        return ResponseEntity.ok(task)
    }

    @PutMapping("/{taskId}")
    fun updateTask(
        @PathVariable taskId: Long,
        @RequestBody request: TaskUpdateRequest
    ): ResponseEntity<TaskResponse> {
        val task = taskService.updateTask(taskId, request)
        return ResponseEntity.ok(task)
    }

    @GetMapping
    fun getUserTasks(
        @AuthenticationPrincipal userPrincipal: UserPrincipal,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) startDate: LocalDateTime?,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) endDate: LocalDateTime?
    ): ResponseEntity<List<TaskResponse>> {
        val tasks = if (startDate != null && endDate != null) {
            taskService.getUserTasksByDateRange(userPrincipal.id, startDate, endDate)
        } else {
            taskService.getUserTasks(userPrincipal.id)
        }
        return ResponseEntity.ok(tasks)
    }

    @PostMapping("/{taskId}/complete")
    fun completeTask(@PathVariable taskId: Long): ResponseEntity<TaskResponse> {
        val task = taskService.completeTask(taskId)
        return ResponseEntity.ok(task)
    }
} 