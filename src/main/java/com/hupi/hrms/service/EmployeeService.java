// EmployeeService.java
package com.hupi.hrms.service;

import com.hupi.hrms.entity.Employee;
import com.hupi.hrms.entity.EducationStatistics;
import com.hupi.hrms.entity.GenderStatistics;
import com.hupi.hrms.entity.WorkExperienceStatistics;
import com.hupi.hrms.entity.AgeStatistics;

import java.util.List;

public interface EmployeeService {
    List<Employee> findAll();
    Employee findById(Integer id);
    int insert(Employee employee);
    int update(Employee employee);
    int delete(Integer id);
    List<Employee> search(String keyword);
    
    // 统计员工性别分布
    List<GenderStatistics> getGenderStatistics();
    
    /**
     * 统计员工学历分布
     * @return 学历统计数据列表
     */
    List<EducationStatistics> getEducationStatistics();
    
    /**
     * 统计员工工龄分布
     * @return 工龄统计数据列表
     */
    List<WorkExperienceStatistics> getWorkExperienceStatistics();
    
    /**
     * 统计员工年龄分布
     * @return 年龄统计数据列表
     */
    List<AgeStatistics> getAgeStatistics();
}

