package com.hupi.hrms.entity;

import lombok.Data;

/**
 * 工龄统计实体类
 */
@Data
public class WorkExperienceStatistics {
    private String workExperienceRange; // 工龄范围（如：0-1年, 1-3年, 3-5年, 5年以上）
    private Integer count; // 人数
    private Double percentage; // 百分比
}