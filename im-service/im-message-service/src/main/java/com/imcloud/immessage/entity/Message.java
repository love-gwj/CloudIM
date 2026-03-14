package com.imcloud.immessage.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("im_message")
public class Message {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long senderId;
    private Long receiverId;
    private Integer type;
    private String content;
    private Long timestamp;
    private Integer status;
    private String extra;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
