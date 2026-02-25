package com.hupi.hrms.service;

import com.hupi.hrms.entity.RewardPunish;
import java.util.List;

public interface RewardPunishService {
    List<RewardPunish> findAll();
    RewardPunish findById(Integer id);
    int insert(RewardPunish rewardPunish);
    int update(RewardPunish rewardPunish);
    int delete(Integer id);
    List<RewardPunish> search(String keyword, String type);
}