package com.hupi.hrms.mapper;

import com.hupi.hrms.entity.Leave;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;
import java.util.Map;

@Mapper
public interface LeaveMapper {
    List<Leave> findAll();
    Leave findById(Integer id);
    int insert(Leave leave);
    int update(Leave leave);
    int delete(Integer id);
    List<Leave> search(Map<String, Object> params);
}