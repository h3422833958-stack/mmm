// EmployeeServiceImpl.java
package com.hupi.hrms.service.impl;

import com.hupi.hrms.entity.Employee;
import com.hupi.hrms.entity.EducationStatistics;
import com.hupi.hrms.entity.GenderStatistics;
import com.hupi.hrms.entity.WorkExperienceStatistics;
import com.hupi.hrms.entity.AgeStatistics;
import com.hupi.hrms.mapper.EmployeeMapper;
import com.hupi.hrms.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

// @Service：标记这是业务逻辑层组件
@Service
public class EmployeeServiceImpl implements EmployeeService {

    // 自动注入EmployeeMapper（MyBatis会生成实现类）
    @Autowired
    private EmployeeMapper employeeMapper;

    @Override
    public List<Employee> findAll() {
        return employeeMapper.findAll();
    }

    @Override
    public Employee findById(Integer id) {
        return employeeMapper.findById(id);
    }

    @Override
    public int insert(Employee employee) {
        return employeeMapper.insert(employee);
    }

    @Override
    public int update(Employee employee) {
        return employeeMapper.update(employee);
    }

    @Override
    public int delete(Integer id) {
        return employeeMapper.delete(id);
    }

    @Override
    public List<Employee> search(String keyword) {
        return employeeMapper.search(keyword);
    }

    @Override
    public List<GenderStatistics> getGenderStatistics() {
        // 获取性别统计基础数据
        List<GenderStatistics> statistics = employeeMapper.getGenderStatistics();
        
        // 计算总员工数量
        int totalCount = 0;
        for (GenderStatistics stat : statistics) {
            totalCount += stat.getCount();
        }
        
        // 计算每个性别的百分比
        for (GenderStatistics stat : statistics) {
            if (totalCount > 0) {
                double percentage = (double) stat.getCount() / totalCount * 100;
                // 保留一位小数
                stat.setPercentage(Math.round(percentage * 10) / 10.0);
            } else {
                stat.setPercentage(0.0);
            }
        }
        
        return statistics;
    }
    
    @Override
    public List<EducationStatistics> getEducationStatistics() {
        List<EducationStatistics> statistics = employeeMapper.getEducationStatistics();
        // 计算总人数
        int totalCount = statistics.stream().mapToInt(EducationStatistics::getCount).sum();
        // 计算百分比
        statistics.forEach(stat -> {
            double percentage = (double) stat.getCount() / totalCount * 100;
            stat.setPercentage(Math.round(percentage * 10) / 10.0); // 保留一位小数
        });
        return statistics;
    }
    
    @Override
    public List<WorkExperienceStatistics> getWorkExperienceStatistics() {
        List<WorkExperienceStatistics> statistics = employeeMapper.getWorkExperienceStatistics();
        // 计算总人数
        int totalCount = statistics.stream().mapToInt(WorkExperienceStatistics::getCount).sum();
        // 计算百分比
        statistics.forEach(stat -> {
            double percentage = (double) stat.getCount() / totalCount * 100;
            stat.setPercentage(Math.round(percentage * 10) / 10.0); // 保留一位小数
        });
        return statistics;
    }
    
    @Override
    public List<AgeStatistics> getAgeStatistics() {
        List<AgeStatistics> statistics = employeeMapper.getAgeStatistics();
        // 计算总人数
        int totalCount = statistics.stream().mapToInt(AgeStatistics::getCount).sum();
        // 计算百分比
        statistics.forEach(stat -> {
            if (totalCount > 0) {
                double percentage = (double) stat.getCount() / totalCount * 100;
                // 保留一位小数
                stat.setPercentage(String.format("%.1f", Math.round(percentage * 10) / 10.0));
            } else {
                stat.setPercentage("0.0");
            }
        });
        return statistics;
    }
}

