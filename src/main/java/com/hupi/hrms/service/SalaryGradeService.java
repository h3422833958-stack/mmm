package com.hupi.hrms.service;

import com.hupi.hrms.entity.SalaryGrade;
import java.util.List;

public interface SalaryGradeService {
    List<SalaryGrade> findAll();
    SalaryGrade findById(Integer gradeId);
    int insert(SalaryGrade salaryGrade);
    int update(SalaryGrade salaryGrade);
    int delete(Integer gradeId);
    List<SalaryGrade> findByPosId(Integer posId);
}