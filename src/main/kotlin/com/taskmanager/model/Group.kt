package com.taskmanager.model

import jakarta.persistence.*

@Entity
@Table(name = "groups")
data class Group(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    val name: String,

    @Column
    val description: String? = null,

    @ManyToMany(mappedBy = "groups")
    val users: MutableSet<User> = mutableSetOf()
) 