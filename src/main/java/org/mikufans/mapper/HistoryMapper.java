package org.mikufans.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.mikufans.entity.History;

import java.util.List;

/**
 * HistoryMapper接口
 * 继承BaseMapper，提供基本的增删改查功能
 */
@Mapper
public interface HistoryMapper extends BaseMapper<History> {
    
    /**
     * 根据用户ID查询历史记录
     * @param userId 用户ID
     * @return 历史记录列表
     */
    List<History> selectByUserId(Integer userId);
}
