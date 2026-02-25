
package com.hupi.hrms.service.impl;

import com.hupi.hrms.entity.Department;
import com.hupi.hrms.mapper.DepartmentMapper;
import com.hupi.hrms.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {
    @Autowired
    private DepartmentMapper departmentMapper;

    @Override
    public List<Department> findAll() {
        return departmentMapper.findAll();
    }

    @Override
    public Department findById(Integer deptId) {
        return departmentMapper.findById(deptId);
    }

    @Override
    public int insert(Department department) {
        return departmentMapper.insert(department);
    }

    @Override
    public int update(Department department) {
        return departmentMapper.update(department);
    }

    @Override
    public int delete(Integer deptId) {
        return departmentMapper.delete(deptId);
    }
}