package com.hupi.hrms.entity;

import lombok.Data;

/**
 * 年龄统计实体类
 * 用于封装员工年龄统计数据
 */
@Data
public class AgeStatistics {
    
    /**
     * 年龄区间
     */
    private String ageRange;
    
    /**
     * 人数
     */
    private Integer count;
    
    /**
     * 百分比
     */
    private String percentage;
}