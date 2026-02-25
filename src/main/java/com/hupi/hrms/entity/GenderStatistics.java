package com.hupi.hrms.entity;

import lombok.Data;

/**
 * 性别统计结果实体类
 */
@Data
public class GenderStatistics {
    private String gender; // 性别（男/女）
    private Integer count; // 人数
    private Double percentage; // 百分比
}