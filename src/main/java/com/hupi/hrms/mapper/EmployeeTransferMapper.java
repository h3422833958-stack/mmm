package com.hupi.hrms.mapper;

import com.hupi.hrms.entity.EmployeeTransfer;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

// @Mapper：告诉MyBatis这是操作数据库的接口
@Mapper
public interface EmployeeTransferMapper {
    // 查询所有职工调动信息
    List<EmployeeTransfer> findAll();

    // 根据ID查询职工调动信息
    EmployeeTransfer findById(Integer id);

    // 添加职工调动信息
    int insert(EmployeeTransfer employeeTransfer);

    // 更新职工调动信息
    int update(EmployeeTransfer employeeTransfer);

    // 删除职工调动信息
    int delete(Integer id);

    // 搜索职工调动信息
    List<EmployeeTransfer> search(String keyword);
}