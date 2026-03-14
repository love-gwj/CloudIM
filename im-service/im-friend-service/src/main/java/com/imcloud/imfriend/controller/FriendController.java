package com.imcloud.imfriend.controller;

import com.imcloud.imcommon.result.Result;
import com.imcloud.imfriend.entity.Friend;
import com.imcloud.imfriend.entity.FriendRequest;
import com.imcloud.imfriend.mapper.FriendRequestMapper;
import com.imcloud.imfriend.service.FriendService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/friend")
@RequiredArgsConstructor
public class FriendController {

    private final FriendService friendService;
    private final FriendRequestMapper friendRequestMapper;

    @PostMapping("/request")
    public Result<Void> sendRequest(@RequestBody FriendRequest request) {
        friendService.sendFriendRequest(request.getFromUserId(), request.getToUserId(), request.getMessage());
        return Result.success();
    }

    @PutMapping("/request/{id}/accept")
    public Result<Void> acceptRequest(@PathVariable Long id) {
        friendService.acceptFriendRequest(id);
        return Result.success();
    }

    @GetMapping("/list/{userId}")
    public Result<List<Friend>> getFriends(@PathVariable Long userId) {
        return Result.success(friendService.getFriends(userId));
    }

    @DeleteMapping("/{userId}/{friendId}")
    public Result<Void> deleteFriend(@PathVariable Long userId, @PathVariable Long friendId) {
        friendService.deleteFriend(userId, friendId);
        return Result.success();
    }

    @GetMapping("/request/{userId}")
    public Result<List<FriendRequest>> getPendingRequests(@PathVariable Long userId) {
        return Result.success(friendRequestMapper.selectList(
            new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<FriendRequest>()
                .eq("to_user_id", userId).eq("status", 0)));
    }
}
