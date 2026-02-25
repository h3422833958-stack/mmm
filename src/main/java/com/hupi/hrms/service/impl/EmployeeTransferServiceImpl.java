package com.hupi.hrms.service.impl;

import com.hupi.hrms.entity.EmployeeTransfer;
import com.hupi.hrms.mapper.EmployeeTransferMapper;
import com.hupi.hrms.service.EmployeeTransferService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

// @Service：标记这是业务逻辑层组件
@Service
public class EmployeeTransferServiceImpl implements EmployeeTransferService {

    // 自动注入EmployeeTransferMapper（MyBatis会生成实现类）
    @Autowired
    private EmployeeTransferMapper employeeTransferMapper;

    @Override
    public List<EmployeeTransfer> findAll() {
        return employeeTransferMapper.findAll();
    }

    @Override
    public EmployeeTransfer findById(Integer id) {
        return employeeTransferMapper.findById(id);
    }

    @Override
    public int insert(EmployeeTransfer employeeTransfer) {
        return employeeTransferMapper.insert(employeeTransfer);
    }

    @Override
    public int update(EmployeeTransfer employeeTransfer) {
        return employeeTransferMapper.update(employeeTransfer);
    }

    @Override
    public int delete(Integer id) {
        return employeeTransferMapper.delete(id);
    }

    @Override
    public List<EmployeeTransfer> search(String keyword) {
        return employeeTransferMapper.search(keyword);
    }
}