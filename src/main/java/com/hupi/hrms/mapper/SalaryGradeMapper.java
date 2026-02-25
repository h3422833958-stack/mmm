package com.hupi.hrms.mapper;

import com.hupi.hrms.entity.SalaryGrade;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface SalaryGradeMapper {
    // 查询所有薪酬级别
    List<SalaryGrade> findAll();
    
    // 根据ID查询薪酬级别
    SalaryGrade findById(Integer gradeId);
    
    // 添加薪酬级别
    int insert(SalaryGrade salaryGrade);
    
    // 更新薪酬级别
    int update(SalaryGrade salaryGrade);
    
    // 删除薪酬级别
    int delete(Integer gradeId);
    
    // 根据岗位ID查询薪酬级别
    List<SalaryGrade> findByPosId(Integer posId);
    
    // 检查同一岗位下薪酬级别名称是否重复
    int checkDuplicate(SalaryGrade salaryGrade);
}