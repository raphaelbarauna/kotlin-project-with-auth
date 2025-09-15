package com.taskmanager.repository

import com.taskmanager.model.Task
import com.taskmanager.model.User
import org.springframework.data.jpa.repository.JpaRepository
import java.time.LocalDateTime

interface TaskRepository : JpaRepository<Task, Long> {
    fun findByUser(user: User): List<Task>
    fun findByUserAndStartDateBetween(user: User, start: LocalDateTime, end: LocalDateTime): List<Task>
} 