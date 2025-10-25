package org.mikufans.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.mikufans.entity.History;
import org.mikufans.entity.Page;
import org.mikufans.mapper.HistoryMapper;
import org.mikufans.service.HistoryService;
import org.mikufans.util.UserContent;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * HistoryService实现类
 * 实现历史记录相关的业务逻辑
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class HistoryServiceImpl extends ServiceImpl<HistoryMapper, History> implements HistoryService {

  private final HistoryMapper historyMapper;

  @Override
  public boolean addHistory(History history) {
    history.setUserId(UserContent.getUserId());
    return save(history);
  }

  @Override
  public boolean updateHistory(History history) {
    LambdaQueryWrapper<History> queryWrapper = new LambdaQueryWrapper<>();
    queryWrapper.eq(History::getId, history.getId()).eq(History::getUserId, UserContent.getUserId());
    return update(history, queryWrapper);
  }

  @Override
  public List<History> getHistoryByUserId(Integer userId) {
    // 根据用户ID查询历史记录
    return historyMapper.selectByUserId(userId);
  }

  @Override
  public History getHistoryById(String id) {
    // 根据ID查询历史记录
    return getById(id);
  }

  @Override
  public Page<History> getHistoryBatch(Integer pageNum, Integer pageSize) {
    com.baomidou.mybatisplus.extension.plugins.pagination.Page<History> page = new com.baomidou.mybatisplus.extension.plugins.pagination.Page<>(pageNum, pageSize);
    // 分页查询历史记录
    LambdaQueryWrapper<History> queryWrapper = new LambdaQueryWrapper<>();
    queryWrapper.eq(History::getUserId, UserContent.getUserId());
    queryWrapper.orderByDesc(History::getTime);
    com.baomidou.mybatisplus.extension.plugins.pagination.Page<History> historyPage = historyMapper.selectPage(page, queryWrapper);
    Page<History> result = new Page<>();
    result.setData(historyPage.getRecords());
    result.setTotalPage(historyPage.getPages());
    result.setTotal(historyPage.getTotal());
    result.setPageNum(pageNum);
    result.setPageSize(historyPage.getSize());
    return result;
  }

  @Override
  public Boolean updateHistoryBatch(List<History> historyList) {
    try {
      historyList.forEach(history -> {
        LambdaQueryWrapper<History> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(History::getId, history.getId()).eq(History::getUserId, UserContent.getUserId());
        update(history, queryWrapper);
      });
    } catch (Exception e) {
      log.error("更新历史记录失败,userId:{},error:{}", UserContent.getUserId(), e.getMessage());
      return false;
    }
    return true;
  }
}
