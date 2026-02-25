package com.hupi.hrms.service;

import com.hupi.hrms.entity.EmployeeBirthday;
import java.util.List;
import java.util.Map;

/**
 * 员工生日服务接口
 */
public interface EmployeeBirthdayService {

    // 查询当月生日员工
    List<EmployeeBirthday> getMonthlyBirthdays();

    // 搜索生日信息
    List<EmployeeBirthday> search(Map<String, Object> params);

    // 发送生日祝福
    boolean sendGreeting(Integer empId);
}