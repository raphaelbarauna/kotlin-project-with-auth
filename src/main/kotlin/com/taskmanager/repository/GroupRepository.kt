package com.taskmanager.repository

import com.taskmanager.model.Group
import com.taskmanager.model.User
import org.springframework.data.jpa.repository.JpaRepository

interface GroupRepository : JpaRepository<Group, Long> {
    fun findByUsers(user: User): List<Group>
} 