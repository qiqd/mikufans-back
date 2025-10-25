package org.mikufans.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.mikufans.entity.User;
import org.mikufans.mapper.UserMapper;
import org.mikufans.service.UserService;
import org.mikufans.util.JwtUtil;
import org.mikufans.util.UserContent;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.time.LocalDateTime;

/**
 * UserService实现类
 * 实现用户相关的业务逻辑
 */
@Service
@RequiredArgsConstructor
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

  private final UserMapper userMapper;

  private final JwtUtil jwtUtil;

  @Override
  public boolean register(User user) {
    // 检查邮箱是否已存在
    User existingUser = userMapper.selectByEmail(user.getEmail());
    if (existingUser != null) {
      return false;
    }

    // 对密码进行MD5加密
    user.setPassword(DigestUtils.md5DigestAsHex(user.getPassword().getBytes()));

    // 设置创建和更新时间
    user.setCreateTime(LocalDateTime.now());
    user.setUpdateTime(LocalDateTime.now());

    // 保存用户
    return save(user);
  }

  @Override
  public String login(String email, String password) {
    // 根据邮箱查询用户
    User user = userMapper.selectByEmail(email);
    if (user == null) {
      return null;
    }

    // 验证密码
    String encryptedPassword = DigestUtils.md5DigestAsHex(password.getBytes());
    if (!encryptedPassword.equals(user.getPassword())) {
      return null;
    }

    // 生成JWT令牌
    return jwtUtil.generateToken(user.getId(), user.getEmail());
  }

  @Override
  public User findByEmail(String email) {
    return userMapper.selectByEmail(email);
  }

  @Override
  public boolean updateUser(User user) {
    // 设置更新时间
    user.setUpdateTime(LocalDateTime.now());
    user.setId(UserContent.getUserId());
    // 更新用户信息
    return updateById(user);
  }

  @Override
  public User findById(Integer id) {
    return getById(id);
  }
}
