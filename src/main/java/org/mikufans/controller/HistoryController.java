package org.mikufans.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.mikufans.entity.History;
import org.mikufans.entity.Page;
import org.mikufans.entity.Result;
import org.mikufans.service.HistoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * HistoryController类
 * 实现历史记录相关的API接口
 */
@RestController
@RequestMapping("/api/history")
@AllArgsConstructor
@Tag(name = "历史记录管理", description = "历史记录相关的API接口")
public class HistoryController {

  private final HistoryService historyService;

  /**
   * 添加历史记录
   *
   * @param history 历史记录对象
   * @return 添加结果
   */
  @PostMapping("/")
  @Operation(summary = "添加历史记录", description = "添加历史记录接口")
  public Result<String> addHistory(@RequestBody History history, @RequestAttribute("userId") Integer userId) {
    // 确保历史记录属于当前用户
    history.setUserId(userId);
    boolean success = historyService.addHistory(history);
    if (success) {
      return Result.success("添加成功");
    } else {
      return Result.error("添加失败", 500);
    }
  }

  /**
   * 更新历史记录
   *
   * @param history 历史记录对象
   * @return 更新结果
   */
  @PutMapping("/")
  @Operation(summary = "更新历史记录", description = "更新历史记录接口")
  public Result<String> updateHistory(@RequestBody History history, @RequestAttribute("userId") Integer userId) {
    // 验证历史记录是否属于当前用户
    History existingHistory = historyService.getHistoryById(history.getId());
    if (existingHistory == null || !existingHistory.getUserId().equals(userId)) {
      return Result.error("无权限操作", 403);
    }

    boolean success = historyService.updateHistory(history);
    if (success) {
      return Result.success("更新成功");
    } else {
      return Result.error("更新失败", 500);
    }
  }

  /**
   * 获取当前用户的历史记录
   *
   * @param userId 当前用户ID
   * @return 历史记录列表
   */
  @GetMapping("/")
  @Operation(summary = "获取用户历史记录", description = "获取当前用户的历史记录列表")
  public Result<?> getHistory(@RequestAttribute("userId") Integer userId) {
    List<History> historyList = historyService.getHistoryByUserId(userId);
    return Result.success(historyList);
  }

  /**
   * 根据ID获取历史记录
   *
   * @param id     历史记录ID
   * @param userId 当前用户ID
   * @return 历史记录对象
   */
  @GetMapping("/{id}")
  @Operation(summary = "获取历史记录详情", description = "根据ID获取历史记录详情")
  public Result<?> getHistoryById(@PathVariable String id, @RequestAttribute("userId") Integer userId) {
    History history = historyService.getHistoryById(id);
    if (history == null) {
      return Result.error("历史记录不存在", 404);
    }

    // 验证历史记录是否属于当前用户
    if (!history.getUserId().equals(userId)) {
      return Result.error("无权限访问", 403);
    }

    return Result.success(history);
  }

  /**
   * 获取当前用户的历史记录列表（批量）
   *
   * @param pageNum  页码
   * @param pageSize 每页大小
   * @return 历史记录列表
   */
  @GetMapping("/batch")
  @Operation(summary = "获取用户历史记录", description = "获取当前用户的历史记录列表")
  public Result<Page<History>> getHistoryBatch(@RequestParam("pageNum") Integer pageNum,
                                               @RequestParam("pageSize") Integer pageSize) {
    Page<History> historyList = historyService.getHistoryBatch(pageNum, pageSize);
    return Result.success(historyList);
  }

  /**
   * 获取当前用户的历史记录列表（批量）
   *
   * @param historyList 历史记录列表
   * @return 历史记录列表
   */
  @PostMapping("/batch")
  @Operation(summary = "获取用户历史记录", description = "获取当前用户的历史记录列表")
  public Result<Boolean> updateHistoryBatch(@RequestBody List<History> historyList) {
    return Result.success(historyService.updateHistoryBatch(historyList));
  }
}
