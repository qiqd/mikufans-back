package org.mikufans.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.mikufans.entity.User;

/**
 * UserService接口
 * 定义用户相关的业务逻辑方法
 */
public interface UserService extends IService<User> {

    /**
     * 用户注册
     * @param user 用户对象
     * @return 注册是否成功
     */
    boolean register(User user);

    /**
     * 用户登录
     * @param email 邮箱
     * @param password 密码
     * @return 登录成功返回token，失败返回null
     */
    String login(String email, String password);

    /**
     * 根据邮箱查询用户
     * @param email 用户邮箱
     * @return 用户对象
     */
    User findByEmail(String email);

    /**
     * 更新用户信息
     * @param user 用户对象
     * @return 更新是否成功
     */
    boolean updateUser(User user);

    /**
     * 根据ID查询用户
     * @param id 用户ID
     * @return 用户对象
     */
    User findById(Integer id);
}
