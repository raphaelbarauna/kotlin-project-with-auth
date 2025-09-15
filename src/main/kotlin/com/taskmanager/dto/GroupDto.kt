package com.taskmanager.dto

data class GroupRequest(
    val name: String,
    val description: String?
)

data class GroupResponse(
    val id: Long,
    val name: String,
    val description: String?,
    val userCount: Int
)

data class GroupMembershipRequest(
    val userId: Long
) 