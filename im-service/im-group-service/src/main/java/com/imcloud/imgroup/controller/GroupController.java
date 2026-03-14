package com.imcloud.imgroup.controller;

import com.imcloud.imcommon.result.Result;
import com.imcloud.imgroup.entity.Group;
import com.imcloud.imgroup.entity.GroupMember;
import com.imcloud.imgroup.service.GroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/group")
@RequiredArgsConstructor
public class GroupController {

    private final GroupService groupService;

    @PostMapping("/create")
    public Result<Group> createGroup(@RequestBody Group group) {
        return Result.success(groupService.createGroup(group.getGroupName(), group.getOwnerId(), group.getType()));
    }

    @PostMapping("/member")
    public Result<Void> addMember(@RequestParam Long groupId, @RequestParam Long userId) {
        groupService.addMember(groupId, userId);
        return Result.success();
    }

    @DeleteMapping("/{groupId}/member/{userId}")
    public Result<Void> removeMember(@PathVariable Long groupId, @PathVariable Long userId) {
        groupService.removeMember(groupId, userId);
        return Result.success();
    }

    @GetMapping("/{groupId}/members")
    public Result<List<GroupMember>> getMembers(@PathVariable Long groupId) {
        return Result.success(groupService.getMembers(groupId));
    }

    @GetMapping("/user/{userId}")
    public Result<List<Group>> getUserGroups(@PathVariable Long userId) {
        return Result.success(groupService.getUserGroups(userId));
    }
}
