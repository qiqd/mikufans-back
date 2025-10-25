package org.mikufans.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.mikufans.entity.User;

/**
 * UserMapper接口
 * 继承BaseMapper，提供基本的增删改查功能
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {
    
    /**
     * 根据邮箱查询用户
     * @param email 用户邮箱
     * @return 用户对象
     */
    User selectByEmail(String email);
}
