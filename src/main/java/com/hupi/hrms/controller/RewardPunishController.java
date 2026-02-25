package com.hupi.hrms.controller;

import com.hupi.hrms.common.Result;
import com.hupi.hrms.entity.RewardPunish;
import com.hupi.hrms.service.RewardPunishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 奖罚登记控制器
 */
@RestController
@RequestMapping("/api/reward-punish")
@CrossOrigin
public class RewardPunishController {

    // 注入RewardPunishService
    @Autowired
    private RewardPunishService rewardPunishService;

    // 获取所有奖罚信息
    @GetMapping
    public Result<List<RewardPunish>> findAll() {
        List<RewardPunish> rewardPunishes = rewardPunishService.findAll();
        return Result.success(rewardPunishes);
    }

    // 根据ID获取奖罚信息
    @GetMapping("/{id}")
    public Result<RewardPunish> findById(@PathVariable Integer id) {
        RewardPunish rewardPunish = rewardPunishService.findById(id);
        return Result.success(rewardPunish);
    }

    // 添加奖罚信息
    @PostMapping
    public Result<?> insert(@RequestBody RewardPunish rewardPunish) {
        int result = rewardPunishService.insert(rewardPunish);
        if (result > 0) {
            return Result.success();
        } else {
            return Result.error("添加失败");
        }
    }

    // 更新奖罚信息
    @PutMapping
    public Result<?> update(@RequestBody RewardPunish rewardPunish) {
        int result = rewardPunishService.update(rewardPunish);
        if (result > 0) {
            return Result.success();
        } else {
            return Result.error("更新失败");
        }
    }

    // 删除奖罚信息
    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Integer id) {
        int result = rewardPunishService.delete(id);
        if (result > 0) {
            return Result.success();
        } else {
            return Result.error("删除失败");
        }
    }

    // 搜索奖罚信息
    @GetMapping("/search")
    public Result<List<RewardPunish>> search(@RequestParam String keyword, @RequestParam(required = false) String type) {
        List<RewardPunish> rewardPunishes = rewardPunishService.search(keyword, type);
        return Result.success(rewardPunishes);
    }
}