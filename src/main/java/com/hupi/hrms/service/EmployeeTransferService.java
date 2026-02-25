package com.hupi.hrms.service;

import com.hupi.hrms.entity.EmployeeTransfer;
import java.util.List;

public interface EmployeeTransferService {
    List<EmployeeTransfer> findAll();
    EmployeeTransfer findById(Integer id);
    int insert(EmployeeTransfer employeeTransfer);
    int update(EmployeeTransfer employeeTransfer);
    int delete(Integer id);
    List<EmployeeTransfer> search(String keyword);
}