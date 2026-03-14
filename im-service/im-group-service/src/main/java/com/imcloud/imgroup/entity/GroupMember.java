package com.imcloud.imgroup.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("im_group_member")
public class GroupMember {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long groupId;
    private Long userId;
    private String nickname;
    private Integer role;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime joinTime;
}
