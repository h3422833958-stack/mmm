package com.hupi.hrms.entity;

import lombok.Data;

/**
 * 学历统计实体类
 */
@Data
public class EducationStatistics {
    private String education; // 学历
    private Integer count; // 人数
    private Double percentage; // 百分比
}