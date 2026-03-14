package com.imcloud.imfriend.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.imcloud.imcommon.core.exception.BusinessException;
import com.imcloud.imcommon.result.ResultCode;
import com.imcloud.imfriend.entity.Friend;
import com.imcloud.imfriend.entity.FriendRequest;
import com.imcloud.imfriend.mapper.FriendMapper;
import com.imcloud.imfriend.mapper.FriendRequestMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FriendService extends ServiceImpl<FriendMapper, Friend> {

    private final FriendMapper friendMapper;
    private final FriendRequestMapper friendRequestMapper;

    public void sendFriendRequest(Long fromUserId, Long toUserId, String message) {
        FriendRequest request = new FriendRequest();
        request.setFromUserId(fromUserId);
        request.setToUserId(toUserId);
        request.setMessage(message);
        request.setStatus(0);
        friendRequestMapper.insert(request);
    }

    public void acceptFriendRequest(Long requestId) {
        FriendRequest request = friendRequestMapper.selectById(requestId);
        if (request == null) throw new BusinessException(ResultCode.PARAM_ERROR);
        
        Friend friend1 = new Friend();
        friend1.setUserId(request.getFromUserId());
        friend1.setFriendId(request.getToUserId());
        friend1.setStatus(1);
        friendMapper.insert(friend1);
        
        Friend friend2 = new Friend();
        friend2.setUserId(request.getToUserId());
        friend2.setFriendId(request.getFromUserId());
        friend2.setStatus(1);
        friendMapper.insert(friend2);
        
        request.setStatus(1);
        friendRequestMapper.updateById(request);
    }

    public List<Friend> getFriends(Long userId) {
        return friendMapper.selectList(new QueryWrapper<Friend>().eq("user_id", userId));
    }

    public void deleteFriend(Long userId, Long friendId) {
        friendMapper.delete(new QueryWrapper<Friend>().eq("user_id", userId).eq("friend_id", friendId));
        friendMapper.delete(new QueryWrapper<Friend>().eq("user_id", friendId).eq("friend_id", userId));
    }
}
