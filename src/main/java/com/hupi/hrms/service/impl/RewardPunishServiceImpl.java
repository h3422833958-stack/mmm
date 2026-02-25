package com.hupi.hrms.service.impl;

import com.hupi.hrms.entity.RewardPunish;
import com.hupi.hrms.mapper.RewardPunishMapper;
import com.hupi.hrms.service.RewardPunishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// @Service：标记这是业务逻辑层组件
@Service
public class RewardPunishServiceImpl implements RewardPunishService {

    // 自动注入RewardPunishMapper（MyBatis会生成实现类）
    @Autowired
    private RewardPunishMapper rewardPunishMapper;

    @Override
    public List<RewardPunish> findAll() {
        return rewardPunishMapper.findAll();
    }

    @Override
    public RewardPunish findById(Integer id) {
        return rewardPunishMapper.findById(id);
    }

    @Override
    public int insert(RewardPunish rewardPunish) {
        return rewardPunishMapper.insert(rewardPunish);
    }

    @Override
    public int update(RewardPunish rewardPunish) {
        return rewardPunishMapper.update(rewardPunish);
    }

    @Override
    public int delete(Integer id) {
        return rewardPunishMapper.delete(id);
    }

    @Override
    public List<RewardPunish> search(String keyword, String type) {
        Map<String, Object> params = new HashMap<>();
        params.put("keyword", keyword);
        params.put("type", type);
        return rewardPunishMapper.search(params);
    }
}