package com.imcloud.imuser.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.imcloud.imuser.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
