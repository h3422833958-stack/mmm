package com.hupi.hrms.service.impl;

import com.hupi.hrms.entity.Employee;
import com.hupi.hrms.entity.SocialSecurity;
import com.hupi.hrms.mapper.EmployeeMapper;
import com.hupi.hrms.mapper.SocialSecurityMapper;
import com.hupi.hrms.service.SocialSecurityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.List;

// @Service：标记这是业务逻辑层组件
@Service
public class SocialSecurityServiceImpl implements SocialSecurityService {

    // 自动注入SocialSecurityMapper（MyBatis会生成实现类）
    @Autowired
    private SocialSecurityMapper socialSecurityMapper;
    
    // 注入EmployeeMapper用于查询员工信息
    @Autowired
    private EmployeeMapper employeeMapper;

    @Override
    public List<SocialSecurity> findAll() {
        return socialSecurityMapper.findAll();
    }

    @Override
    public SocialSecurity findById(Integer id) {
        return socialSecurityMapper.findById(id);
    }

    @Override
    public int insert(SocialSecurity socialSecurity) {
        // 根据工号查询员工ID
        if (socialSecurity.getEmpNo() != null && !socialSecurity.getEmpNo().isEmpty()) {
            // 调用搜索方法查询工号对应的员工
            List<Employee> employees = employeeMapper.search(socialSecurity.getEmpNo());
            if (employees != null && !employees.isEmpty()) {
                // 设置员工ID
                socialSecurity.setEmpId(employees.get(0).getEmpId());
            } else {
                // 工号不存在，记录日志并返回失败
                return 0;
            }
        } else {
            // 工号为空，返回失败
            return 0;
        }
        
        // 设置创建时间
        socialSecurity.setCreateTime(new Date());
        socialSecurity.setUpdateTime(new Date());
        
        // 执行插入操作
        return socialSecurityMapper.insert(socialSecurity);
    }

    @Override
    public int update(SocialSecurity socialSecurity) {
        return socialSecurityMapper.update(socialSecurity);
    }

    @Override
    public int delete(Integer id) {
        return socialSecurityMapper.delete(id);
    }

    @Override
    public List<SocialSecurity> search(String keyword) {
        return socialSecurityMapper.search(keyword);
    }
}