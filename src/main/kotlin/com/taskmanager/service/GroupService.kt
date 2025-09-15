package com.taskmanager.service

import com.taskmanager.dto.GroupRequest
import com.taskmanager.dto.GroupResponse
import com.taskmanager.model.Group
import com.taskmanager.repository.GroupRepository
import com.taskmanager.repository.UserRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class GroupService(
    private val groupRepository: GroupRepository,
    private val userRepository: UserRepository
) {

    @Transactional
    fun createGroup(request: GroupRequest): GroupResponse {
        val group = Group(
            name = request.name,
            description = request.description
        )

        val savedGroup = groupRepository.save(group)
        return convertToResponse(savedGroup)
    }

    @Transactional
    fun addUserToGroup(groupId: Long, userId: Long): GroupResponse {
        val group = groupRepository.findById(groupId)
            .orElseThrow { IllegalArgumentException("Group not found") }
        
        val user = userRepository.findById(userId)
            .orElseThrow { IllegalArgumentException("User not found") }

        group.users.add(user)
        val updatedGroup = groupRepository.save(group)
        return convertToResponse(updatedGroup)
    }

    fun getUserGroups(userId: Long): List<GroupResponse> {
        val user = userRepository.findById(userId)
            .orElseThrow { IllegalArgumentException("User not found") }

        return groupRepository.findByUsers(user).map { convertToResponse(it) }
    }

    private fun convertToResponse(group: Group): GroupResponse {
        return GroupResponse(
            id = group.id,
            name = group.name,
            description = group.description,
            userCount = group.users.size
        )
    }
} 