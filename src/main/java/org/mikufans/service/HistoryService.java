package org.mikufans.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.mikufans.entity.History;
import org.mikufans.entity.Page;

import java.util.List;

/**
 * HistoryService接口
 * 定义历史记录相关的业务逻辑方法
 */
public interface HistoryService extends IService<History> {

  /**
   * 添加历史记录
   *
   * @param history 历史记录对象
   * @return 添加是否成功
   */
  boolean addHistory(History history);

  /**
   * 更新历史记录
   *
   * @param history 历史记录对象
   * @return 更新是否成功
   */
  boolean updateHistory(History history);

  /**
   * 根据用户ID查询历史记录
   *
   * @param userId 用户ID
   * @return 历史记录列表
   */
  List<History> getHistoryByUserId(Integer userId);

  /**
   * 根据ID查询历史记录
   *
   * @param id 历史记录ID
   * @return 历史记录对象
   */
  History getHistoryById(String id);

  Page<History> getHistoryBatch(Integer pageNum, Integer pageSize);

  Boolean updateHistoryBatch(List<History> historyList);
}
