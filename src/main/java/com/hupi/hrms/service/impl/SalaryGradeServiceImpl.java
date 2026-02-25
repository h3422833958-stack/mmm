package com.hupi.hrms.service.impl;

import com.hupi.hrms.entity.SalaryGrade;
import com.hupi.hrms.mapper.SalaryGradeMapper;
import com.hupi.hrms.service.SalaryGradeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SalaryGradeServiceImpl implements SalaryGradeService {

    @Autowired
    private SalaryGradeMapper salaryGradeMapper;

    @Override
    public List<SalaryGrade> findAll() {
        return salaryGradeMapper.findAll();
    }

    @Override
    public SalaryGrade findById(Integer gradeId) {
        return salaryGradeMapper.findById(gradeId);
    }

    @Override
    public int insert(SalaryGrade salaryGrade) {
        // 检查同一岗位下薪酬级别名称是否重复
        int count = salaryGradeMapper.checkDuplicate(salaryGrade);
        if (count > 0) {
            throw new RuntimeException("同一岗位下薪酬级别名称不能重复");
        }
        // 检查工资区间是否合理
        if (salaryGrade.getMinSalary().compareTo(salaryGrade.getMaxSalary()) >= 0) {
            throw new RuntimeException("最低工资不能大于或等于最高工资");
        }
        // 检查比例之和是否为1
        if (salaryGrade.getBasicRatio().add(salaryGrade.getPerformanceRatio()).add(salaryGrade.getAllowanceRatio()).compareTo(new java.math.BigDecimal(1)) != 0) {
            throw new RuntimeException("基本工资、绩效工资和津贴占比之和必须为1");
        }
        return salaryGradeMapper.insert(salaryGrade);
    }

    @Override
    public int update(SalaryGrade salaryGrade) {
        // 检查同一岗位下薪酬级别名称是否重复（排除自身）
        int count = salaryGradeMapper.checkDuplicate(salaryGrade);
        if (count > 0) {
            throw new RuntimeException("同一岗位下薪酬级别名称不能重复");
        }
        // 检查工资区间是否合理
        if (salaryGrade.getMinSalary().compareTo(salaryGrade.getMaxSalary()) >= 0) {
            throw new RuntimeException("最低工资不能大于或等于最高工资");
        }
        // 检查比例之和是否为1
        if (salaryGrade.getBasicRatio().add(salaryGrade.getPerformanceRatio()).add(salaryGrade.getAllowanceRatio()).compareTo(new java.math.BigDecimal(1)) != 0) {
            throw new RuntimeException("基本工资、绩效工资和津贴占比之和必须为1");
        }
        return salaryGradeMapper.update(salaryGrade);
    }

    @Override
    public int delete(Integer gradeId) {
        // 删除前可以添加检查，例如是否有员工正在使用此级别
        return salaryGradeMapper.delete(gradeId);
    }

    @Override
    public List<SalaryGrade> findByPosId(Integer posId) {
        return salaryGradeMapper.findByPosId(posId);
    }
}