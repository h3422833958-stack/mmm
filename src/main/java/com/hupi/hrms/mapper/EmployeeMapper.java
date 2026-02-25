package com.hupi.hrms.mapper;

import com.hupi.hrms.entity.Employee;
import com.hupi.hrms.entity.EducationStatistics;
import com.hupi.hrms.entity.GenderStatistics;
import com.hupi.hrms.entity.WorkExperienceStatistics;
import com.hupi.hrms.entity.AgeStatistics;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

// @Mapper：告诉MyBatis这是操作数据库的接口
@Mapper
public interface EmployeeMapper {
    // 查询所有员工（不含离职）
    List<Employee> findAll();

    // 根据ID查询员工
    Employee findById(Integer id);

    // 添加员工
    int insert(Employee employee);

    // 更新员工
    int update(Employee employee);

    // 删除员工（逻辑删除，修改状态为离职）
    int delete(Integer id);

    // 搜索员工（按姓名、工号等）
    List<Employee> search(String keyword);

    // 根据工号查询员工ID
    Integer findIdByEmpNo(String empNo);

    // 根据姓名查询员工ID
    Integer findIdByEmpName(String empName);
    
    // 统计员工性别分布
    @Select("SELECT gender, COUNT(*) AS count FROM employee GROUP BY gender")
    List<GenderStatistics> getGenderStatistics();
    
    /**
     * 统计员工学历分布
     * @return 学历统计数据列表
     */
    @Select("SELECT education, COUNT(*) AS count FROM employee WHERE education IS NOT NULL GROUP BY education")
    List<EducationStatistics> getEducationStatistics();
    
    /**
     * 统计员工工龄分布
     * @return 工龄统计数据列表
     */
    @Select("SELECT "
            + "CASE "
            + "WHEN TIMESTAMPDIFF(YEAR, hire_date, NOW()) < 1 THEN '0-1年' "
            + "WHEN TIMESTAMPDIFF(YEAR, hire_date, NOW()) < 3 THEN '1-3年' "
            + "WHEN TIMESTAMPDIFF(YEAR, hire_date, NOW()) < 5 THEN '3-5年' "
            + "ELSE '5年以上' "
            + "END AS workExperienceRange, "
            + "COUNT(*) AS count "
            + "FROM employee "
            + "WHERE hire_date IS NOT NULL AND status = 1 "
            + "GROUP BY workExperienceRange "
            + "ORDER BY workExperienceRange")
    List<WorkExperienceStatistics> getWorkExperienceStatistics();
    
    /**
     * 统计员工年龄分布
     * @return 年龄统计数据列表
     */
    @Select("SELECT "
            + "CASE "
            + "WHEN TIMESTAMPDIFF(YEAR, birth_date, NOW()) < 20 THEN '20岁以下' "
            + "WHEN TIMESTAMPDIFF(YEAR, birth_date, NOW()) < 30 THEN '20-30岁' "
            + "WHEN TIMESTAMPDIFF(YEAR, birth_date, NOW()) < 40 THEN '30-40岁' "
            + "WHEN TIMESTAMPDIFF(YEAR, birth_date, NOW()) < 50 THEN '40-50岁' "
            + "ELSE '50岁以上' "
            + "END AS ageRange, "
            + "COUNT(*) AS count "
            + "FROM employee "
            + "WHERE birth_date IS NOT NULL AND status = 1 "
            + "GROUP BY ageRange "
            + "ORDER BY FIELD(ageRange, '20岁以下', '20-30岁', '30-40岁', '40-50岁', '50岁以上')")
    List<AgeStatistics> getAgeStatistics();
}
