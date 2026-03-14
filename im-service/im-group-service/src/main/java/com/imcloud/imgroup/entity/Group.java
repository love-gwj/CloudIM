package com.imcloud.imgroup.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("im_group")
public class Group {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String groupName;
    private String avatar;
    private Long ownerId;
    private Integer type;
    private Integer memberCount;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
