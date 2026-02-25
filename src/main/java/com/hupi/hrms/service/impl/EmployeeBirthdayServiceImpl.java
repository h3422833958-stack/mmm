package com.hupi.hrms.service.impl;

import com.hupi.hrms.entity.Employee;
import com.hupi.hrms.entity.EmployeeBirthday;
import com.hupi.hrms.mapper.EmployeeMapper;
import com.hupi.hrms.service.EmployeeBirthdayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

// @Service：标记这是业务逻辑层组件
@Service
public class EmployeeBirthdayServiceImpl implements EmployeeBirthdayService {

    // 自动注入EmployeeMapper（MyBatis会生成实现类）
    @Autowired
    private EmployeeMapper employeeMapper;

    @Override
    public List<EmployeeBirthday> getMonthlyBirthdays() {
        // 查询所有员工
        List<Employee> employees = employeeMapper.findAll();
        
        // 获取当前月份
        Calendar cal = Calendar.getInstance();
        int currentMonth = cal.get(Calendar.MONTH) + 1; // 月份从0开始，所以+1
        
        // 筛选当月生日的员工并转换为EmployeeBirthday
        return employees.stream()
                .filter(emp -> emp.getBirthDate() != null)
                .filter(emp -> {
                    Calendar empCal = Calendar.getInstance();
                    empCal.setTime(emp.getBirthDate());
                    return empCal.get(Calendar.MONTH) + 1 == currentMonth;
                })
                .map(this::convertToEmployeeBirthday)
                .collect(Collectors.toList());
    }

    @Override
    public List<EmployeeBirthday> search(Map<String, Object> params) {
        // 查询所有员工
        List<Employee> employees = employeeMapper.findAll();
        
        // 根据参数进行过滤
        List<Employee> filteredEmployees = employees;
        
        // 按姓名关键词过滤
        if (params.containsKey("keyword") && params.get("keyword") != null) {
            String keyword = params.get("keyword").toString();
            filteredEmployees = filteredEmployees.stream()
                    .filter(emp -> emp.getEmpName() != null && emp.getEmpName().contains(keyword))
                    .collect(Collectors.toList());
        }
        
        // 按部门过滤（注意：这里需要根据实际的部门数据结构进行调整）
        // 当前Employee实体中只有deptId，没有部门名称，所以暂时不实现部门过滤
        
        // 转换为EmployeeBirthday并按生日排序
        return filteredEmployees.stream()
                .filter(emp -> emp.getBirthDate() != null)
                .map(this::convertToEmployeeBirthday)
                .sorted(Comparator.comparing(eb -> {
                    if (eb.getBirthDate() != null) {
                        Calendar cal = Calendar.getInstance();
                        cal.setTime(eb.getBirthDate());
                        return (cal.get(Calendar.MONTH) + 1) * 100 + cal.get(Calendar.DAY_OF_MONTH);
                    }
                    return Integer.MAX_VALUE;
                }))
                .collect(Collectors.toList());
    }

    @Override
    public boolean sendGreeting(Integer empId) {
        // 这里可以实现发送生日祝福的逻辑
        // 由于当前没有实际的发送机制，暂时返回true表示成功
        return true;
    }
    
    /**
     * 将Employee对象转换为EmployeeBirthday对象
     */
    private EmployeeBirthday convertToEmployeeBirthday(Employee employee) {
        EmployeeBirthday birthday = new EmployeeBirthday();
        birthday.setEmpId(employee.getEmpId());
        birthday.setEmpName(employee.getEmpName());
        birthday.setBirthDate(employee.getBirthDate());
        
        // 设置其他信息
        birthday.setDepartment(employee.getDeptName());
        birthday.setPosition(employee.getPosName());
        
        return birthday;
    }
}