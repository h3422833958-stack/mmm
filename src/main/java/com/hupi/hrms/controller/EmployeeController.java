package com.hupi.hrms.controller;

import com.hupi.hrms.common.Result;
import com.hupi.hrms.entity.Employee;
import com.hupi.hrms.entity.EducationStatistics;
import com.hupi.hrms.entity.GenderStatistics;
import com.hupi.hrms.entity.WorkExperienceStatistics;
import com.hupi.hrms.entity.AgeStatistics;
import com.hupi.hrms.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

// @RestController：标记这是接口层，返回JSON数据
// @RequestMapping：所有接口的统一前缀（如http://localhost:8080/api/employee）
@RestController
@RequestMapping("/api/employee")
@CrossOrigin // 允许跨域访问（解决前后端端口不同的访问限制）
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // 获取所有员工（GET请求）
    @GetMapping
    public Result<List<Employee>> findAll() {
        return Result.success(employeeService.findAll());
    }

    // 根据ID获取员工（GET请求，URL带参数）
    @GetMapping("/{id}")
    public Result<Employee> findById(@PathVariable Integer id) {
        Employee employee = employeeService.findById(id);
        if (employee != null) {
            return Result.success(employee);
        } else {
            return Result.error("员工不存在");
        }
    }

    // 添加员工（POST请求，数据在请求体中）
    @PostMapping
    public Result<?> insert(@RequestBody Employee employee) {
        // 默认状态为在职
        if (employee.getStatus() == null) {
            employee.setStatus(1);
        }
        int result = employeeService.insert(employee);
        return result > 0 ? Result.success() : Result.error("添加失败");
    }

    // 更新员工（PUT请求）
    @PutMapping
    public Result<?> update(@RequestBody Employee employee) {
        int result = employeeService.update(employee);
        return result > 0 ? Result.success() : Result.error("更新失败");
    }

    // 删除员工（DELETE请求）
    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Integer id) {
        int result = employeeService.delete(id);
        return result > 0 ? Result.success() : Result.error("删除失败");
    }

    // 搜索员工（GET请求，带查询参数）
    @GetMapping("/search")
    public Result<List<Employee>> search(@RequestParam String keyword) {
        return Result.success(employeeService.search(keyword));
    }
    
    // 获取员工性别统计数据（GET请求）
    @GetMapping("/gender-statistics")
    public Result<List<GenderStatistics>> getGenderStatistics() {
        return Result.success(employeeService.getGenderStatistics());
    }
    
    /**
     * 获取员工学历统计数据
     * @return 学历统计数据
     */
    @GetMapping("/education-statistics")
    public Result<List<EducationStatistics>> getEducationStatistics() {
        List<EducationStatistics> statistics = employeeService.getEducationStatistics();
        return Result.success(statistics);
    }
    
    /**
     * 获取员工工龄统计数据
     * @return 工龄统计数据
     */
    @GetMapping("/work-experience-statistics")
    public Result<List<WorkExperienceStatistics>> getWorkExperienceStatistics() {
        List<WorkExperienceStatistics> statistics = employeeService.getWorkExperienceStatistics();
        return Result.success(statistics);
    }
    
    /**
     * 获取员工年龄统计数据
     * @return 年龄统计数据
     */
    @GetMapping("/age-statistics")
    public Result<List<AgeStatistics>> getAgeStatistics() {
        List<AgeStatistics> statistics = employeeService.getAgeStatistics();
        return Result.success(statistics);
    }
}