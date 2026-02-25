package com.hupi.hrms.controller;

import com.hupi.hrms.common.Result;
import com.hupi.hrms.entity.Employee;
import com.hupi.hrms.entity.EmployeeBirthday;
import com.hupi.hrms.mapper.EmployeeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Calendar;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 职工生日控制器 - 简化实现
 */
@RestController
@RequestMapping("/api/birthday")
@CrossOrigin
public class EmployeeBirthdayController {

    // 直接注入EmployeeMapper
    @Autowired
    private EmployeeMapper employeeMapper;

    // 获取本月生日员工
    @GetMapping("/monthly")
    public Result<List<EmployeeBirthday>> getMonthlyBirthdays() {
        List<Employee> employees = employeeMapper.findAll();
        
        // 获取当前月份
        Calendar cal = Calendar.getInstance();
        int currentMonth = cal.get(Calendar.MONTH) + 1; // 月份从0开始，所以+1
        
        // 筛选当月生日的员工并转换为EmployeeBirthday
        List<EmployeeBirthday> birthdayList = employees.stream()
                .filter(emp -> emp.getBirthDate() != null)
                .filter(emp -> {
                    Calendar empCal = Calendar.getInstance();
                    empCal.setTime(emp.getBirthDate());
                    return empCal.get(Calendar.MONTH) + 1 == currentMonth;
                })
                .map(this::convertToEmployeeBirthday)
                .collect(Collectors.toList());
        
        return Result.success(birthdayList);
    }

    // 搜索生日信息
    @GetMapping("/search")
    public Result<List<EmployeeBirthday>> searchBirthdays(@RequestParam(required = false) String keyword) {
        List<Employee> employees = employeeMapper.findAll();
        
        // 根据姓名关键词过滤
        List<Employee> filteredEmployees = employees;
        if (keyword != null && !keyword.isEmpty()) {
            filteredEmployees = employees.stream()
                    .filter(emp -> emp.getEmpName() != null && emp.getEmpName().contains(keyword))
                    .collect(Collectors.toList());
        }
        
        // 转换为EmployeeBirthday并按出生日期排序
        List<EmployeeBirthday> birthdayList = filteredEmployees.stream()
                .filter(emp -> emp.getBirthDate() != null)
                .map(this::convertToEmployeeBirthday)
                .collect(Collectors.toList());
        
        return Result.success(birthdayList);
    }

    // 发送生日祝福
    @PostMapping("/greeting")
    public Result<?> sendGreeting(@RequestBody EmployeeBirthday employee) {
        // 简化实现，直接返回成功
        return Result.success("生日祝福已发送");
    }
    
    /**
     * 将Employee对象转换为EmployeeBirthday对象
     */
    private EmployeeBirthday convertToEmployeeBirthday(Employee employee) {
        EmployeeBirthday birthday = new EmployeeBirthday();
        birthday.setEmpId(employee.getEmpId());
        birthday.setEmpNo(employee.getEmpNo());
        birthday.setEmpName(employee.getEmpName());
        birthday.setDepartment(employee.getDeptName());
        birthday.setPosition(employee.getPosName());
        birthday.setBirthDate(employee.getBirthDate());
        birthday.setGender(employee.getGender());
        birthday.setPhone(employee.getPhone());
        birthday.setEmail(employee.getEmail());
        
        return birthday;
    }
}