package com.hupi.hrms.mapper;

import com.hupi.hrms.entity.EmployeeBirthday;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;
import java.util.Map;

@Mapper
public interface EmployeeBirthdayMapper {
    List<EmployeeBirthday> getMonthlyBirthdays();
    List<EmployeeBirthday> search(Map<String, Object> params);
    int sendGreeting(Integer empId);
}