package com.hupi.hrms.mapper;

import com.hupi.hrms.entity.RewardPunish;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;
import java.util.Map;

// @Mapper：告诉MyBatis这是操作数据库的接口
@Mapper
public interface RewardPunishMapper {
    // 查询所有奖罚信息
    List<RewardPunish> findAll();

    // 根据ID查询奖罚信息
    RewardPunish findById(Integer id);

    // 添加奖罚信息
    int insert(RewardPunish rewardPunish);

    // 更新奖罚信息
    int update(RewardPunish rewardPunish);

    // 删除奖罚信息
    int delete(Integer id);

    // 搜索奖罚信息
    List<RewardPunish> search(Map<String, Object> params);
}