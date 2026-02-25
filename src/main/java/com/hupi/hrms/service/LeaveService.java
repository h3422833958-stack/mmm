package com.hupi.hrms.service;

import com.hupi.hrms.entity.Leave;
import java.util.List;
import java.util.Map;

public interface LeaveService {
    List<Leave> findAll();
    Leave findById(Integer id);
    int insert(Leave leave);
    int update(Leave leave);
    int delete(Integer id);
    List<Leave> search(Map<String, Object> params);
}