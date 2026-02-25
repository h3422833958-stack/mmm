
package com.hupi.hrms.service;

import com.hupi.hrms.entity.Department;
import java.util.List;

public interface DepartmentService {
    // 查询所有部门
    List<Department> findAll();
    
    // 根据ID查询部门
    Department findById(Integer deptId);
    
    // 添加部门
    int insert(Department department);
    
    // 更新部门
    int update(Department department);
    
    // 删除部门
    int delete(Integer deptId);
}