package com.imcloud.imgroup.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.imcloud.imgroup.entity.Group;
import com.imcloud.imgroup.entity.GroupMember;
import com.imcloud.imgroup.mapper.GroupMapper;
import com.imcloud.imgroup.mapper.GroupMemberMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GroupService extends ServiceImpl<GroupMapper, Group> {

    private final GroupMapper groupMapper;
    private final GroupMemberMapper groupMemberMapper;

    public Group createGroup(String groupName, Long ownerId, Integer type) {
        Group group = new Group();
        group.setGroupName(groupName);
        group.setOwnerId(ownerId);
        group.setType(type);
        group.setMemberCount(1);
        groupMapper.insert(group);
        
        GroupMember member = new GroupMember();
        member.setGroupId(group.getId());
        member.setUserId(ownerId);
        member.setRole(1);
        groupMemberMapper.insert(member);
        
        return group;
    }

    public void addMember(Long groupId, Long userId) {
        GroupMember member = new GroupMember();
        member.setGroupId(groupId);
        member.setUserId(userId);
        member.setRole(0);
        groupMemberMapper.insert(member);
        
        Group group = groupMapper.selectById(groupId);
        group.setMemberCount(group.getMemberCount() + 1);
        groupMapper.updateById(group);
    }

    public void removeMember(Long groupId, Long userId) {
        groupMemberMapper.delete(new QueryWrapper<GroupMember>().eq("group_id", groupId).eq("user_id", userId));
    }

    public List<GroupMember> getMembers(Long groupId) {
        return groupMemberMapper.selectList(new QueryWrapper<GroupMember>().eq("group_id", groupId));
    }

    public List<Group> getUserGroups(Long userId) {
        return groupMapper.selectList(new QueryWrapper<Group>().sql("SELECT g.* FROM im_group g JOIN im_group_member gm ON g.id = gm.group_id WHERE gm.user_id = " + userId));
    }
}
