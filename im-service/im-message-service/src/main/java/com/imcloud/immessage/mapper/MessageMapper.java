package com.imcloud.immessage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.imcloud.immessage.entity.Message;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface MessageMapper extends BaseMapper<Message> {
}
