package org.mikufans.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.mikufans.entity.Result;
import org.mikufans.entity.User;
import org.mikufans.service.UserService;
import org.springframework.web.bind.annotation.*;

/**
 * UserController类
 * 实现用户相关的API接口
 */
@RestController
@RequestMapping("/api/user")
@AllArgsConstructor
@Tag(name = "用户管理", description = "用户相关的API接口")
public class UserController {

  private final UserService userService;


  /**
   * 用户注册接口
   *
   * @param user 用户对象
   * @return 注册结果
   */
  @PostMapping("/register")
  @Operation(summary = "用户注册", description = "用户注册接口")
  public Result<String> register(@RequestBody User user) {
    user.setId(null);
    boolean success = userService.register(user);
    if (success) {
      return Result.success("注册成功");
    } else {
      return Result.error("邮箱已存在", 400);
    }
  }


  /**
   * 用户登录接口
   *
   * @param user 用户对象
   * @return 登录结果，包含token
   */
  @PostMapping("/login")
  @Operation(summary = "用户登录", description = "用户登录接口")
  public Result<String> login(@RequestBody User user) {
    String token = userService.login(user.getEmail(), user.getPassword());
    if (token != null) {
      return Result.success("登录成功", token);
    } else {
      return Result.error("邮箱或密码错误", 401);
    }
  }

  /**
   * 获取用户信息接口
   *
   * @param id 用户ID
   * @return 用户信息
   */
  @GetMapping("/{id}")
  @Operation(summary = "获取用户信息", description = "根据ID获取用户信息")
  public Result<User> getUserById(@PathVariable Integer id) {
    User user = userService.findById(id);
    if (user != null) {
      // 不返回密码
      user.setPassword(null);
      return Result.success(user);
    } else {
      return Result.error("用户不存在", 404);
    }
  }

  /**
   * 更新用户信息接口
   *
   * @param user 用户对象
   * @return 更新结果
   */
  @PutMapping("/update")
  @Operation(summary = "更新用户信息", description = "更新用户信息接口")
  public Result<String> updateUser(@RequestBody User user) {
    boolean success = userService.updateUser(user);
    if (success) {
      return Result.success("更新成功");
    } else {
      return Result.error("更新失败", 500);
    }
  }

  /**
   * 获取当前登录用户信息
   *
   * @param userId 当前登录用户ID
   * @return 当前用户信息
   */
  @GetMapping("/current")
  @Operation(summary = "获取当前用户信息", description = "获取当前登录用户的信息")
  public Result<?> getCurrentUser(@RequestAttribute("userId") Integer userId) {
    User user = userService.findById(userId);
    if (user != null) {
      // 不返回密码
      user.setPassword(null);
      return Result.success(user);
    } else {
      return Result.error("用户不存在", 404);
    }
  }
}
