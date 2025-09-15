package com.taskmanager.controller

import com.taskmanager.dto.GroupRequest
import com.taskmanager.dto.GroupResponse
import com.taskmanager.dto.GroupMembershipRequest
import com.taskmanager.security.UserPrincipal
import com.taskmanager.service.GroupService
import org.springframework.http.ResponseEntity
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/groups")
class GroupController(
    private val groupService: GroupService
) {

    @PostMapping
    fun createGroup(
        @RequestBody request: GroupRequest
    ): ResponseEntity<GroupResponse> {
        val group = groupService.createGroup(request)
        return ResponseEntity.ok(group)
    }

    @GetMapping
    fun getUserGroups(
        @AuthenticationPrincipal userPrincipal: UserPrincipal
    ): ResponseEntity<List<GroupResponse>> {
        val groups = groupService.getUserGroups(userPrincipal.id)
        return ResponseEntity.ok(groups)
    }

    @PostMapping("/{groupId}/users")
    fun addUserToGroup(
        @PathVariable groupId: Long,
        @RequestBody request: GroupMembershipRequest
    ): ResponseEntity<GroupResponse> {
        val group = groupService.addUserToGroup(groupId, request.userId)
        return ResponseEntity.ok(group)
    }
} 