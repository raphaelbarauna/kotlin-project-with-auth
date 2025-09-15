package com.taskmanager.model

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "task_alerts")
data class TaskAlert(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "task_id", nullable = false)
    val task: Task,

    @Column(nullable = false)
    val alertTime: LocalDateTime,

    @Column(nullable = false)
    var isRead: Boolean = false,

    @Column(nullable = false)
    val message: String,

    @Column(nullable = false)
    val createdAt: LocalDateTime = LocalDateTime.now()
) 