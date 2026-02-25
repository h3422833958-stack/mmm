package com.hupi.hrms.service.impl;

import com.hupi.hrms.entity.SalaryStatistics;
import com.hupi.hrms.entity.SalaryGradeStatistics;
import com.hupi.hrms.entity.DepartmentSalaryStatistics;
import com.hupi.hrms.entity.SalarySummaryStatistics;
import com.hupi.hrms.mapper.SalaryStatisticsMapper;
import com.hupi.hrms.service.SalaryStatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * 薪资统计服务实现类
 */
@Service
public class SalaryStatisticsServiceImpl implements SalaryStatisticsService {

    @Autowired
    private SalaryStatisticsMapper salaryStatisticsMapper;

    @Override
    public SalarySummaryStatistics getSalarySummaryStatistics(String salaryMonth) {
        return salaryStatisticsMapper.getSalarySummaryStatistics(salaryMonth);
    }

    @Override
    public List<SalaryGradeStatistics> getSalaryGradeStatistics(String salaryMonth) {
        return salaryStatisticsMapper.getSalaryGradeStatistics(salaryMonth);
    }

    @Override
    public List<DepartmentSalaryStatistics> getDepartmentSalaryStatistics(String salaryMonth) {
        return salaryStatisticsMapper.getDepartmentSalaryStatistics(salaryMonth);
    }

    @Override
    public List<SalaryStatistics> getEmployeeSalaryStatistics(String salaryMonth) {
        return salaryStatisticsMapper.getEmployeeSalaryStatistics(salaryMonth);
    }

    @Override
    public List<SalarySummaryStatistics> getSalaryTrendStatistics() {
        return salaryStatisticsMapper.getSalaryTrendStatistics();
    }

    @Override
    public List<SalaryStatistics> getRewardPunishStatistics(String salaryMonth) {
        return salaryStatisticsMapper.getRewardPunishStatistics(salaryMonth);
    }
}
