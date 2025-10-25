package org.mikufans.handler;


import lombok.extern.slf4j.Slf4j;
import org.mikufans.entity.Result;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.NoSuchElementException;

/**
 * 全局异常处理器
 * 用于捕获并统一处理系统中的所有异常
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

  /**
   * 处理空指针异常
   *
   * @param e 异常对象
   * @return 统一格式的错误响应
   */
  @ExceptionHandler(NullPointerException.class)
  public Result<?> handleNullPointerException(NullPointerException e) {
    return Result.error("空指针异常: " + e.getMessage(), 500);
  }

  /**
   * 处理数据未找到异常
   *
   * @param e 异常对象
   * @return 统一格式的错误响应
   */
  @ExceptionHandler(NoSuchElementException.class)
  public Result<?> handleNoSuchElementException(NoSuchElementException e) {
    return Result.error("请求的数据不存在: " + e.getMessage(), 404);
  }

  /**
   * 处理SQL异常
   *
   * @param e 异常对象
   * @return 统一格式的错误响应
   */
  @ExceptionHandler(SQLException.class)
  public Result<?> handleSQLException(SQLException e) {
    return Result.error("数据库操作异常: " + e.getMessage(), 500);
  }

  /**
   * 处理SQL完整性约束异常（如唯一约束冲突）
   *
   * @param e 异常对象
   * @return 统一格式的错误响应
   */
  @ExceptionHandler(SQLIntegrityConstraintViolationException.class)
  public Result<?> handleSQLIntegrityConstraintViolationException(SQLIntegrityConstraintViolationException e) {
    return Result.error("数据完整性约束冲突: " + e.getMessage(), 400);
  }

  /**
   * 处理所有其他异常
   *
   * @param e 异常对象
   * @return 统一格式的错误响应
   */
  @ExceptionHandler(Exception.class)
  public Result<?> handleException(Exception e) {
    // 记录异常信息，便于调试
    log.error("服务器内部错误: {}", e.getMessage(), e);
    return Result.error("服务器内部错误: " + e.getMessage(), 500);
  }
}