package com.hupi.hrms.service.impl;

import com.hupi.hrms.entity.Leave;
import com.hupi.hrms.mapper.LeaveMapper;
import com.hupi.hrms.service.LeaveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;

// @Service：标记这是业务逻辑层组件
@Service
public class LeaveServiceImpl implements LeaveService {

    // 自动注入LeaveMapper（MyBatis会生成实现类）
    @Autowired
    private LeaveMapper leaveMapper;

    @Override
    public List<Leave> findAll() {
        return leaveMapper.findAll();
    }

    @Override
    public Leave findById(Integer id) {
        return leaveMapper.findById(id);
    }

    @Override
    public int insert(Leave leave) {
        fillLeaveDaysIfMissing(leave);
        return leaveMapper.insert(leave);
    }

    @Override
    public int update(Leave leave) {
        fillLeaveDaysIfMissing(leave);
        return leaveMapper.update(leave);
    }

    @Override
    public int delete(Integer id) {
        return leaveMapper.delete(id);
    }

    @Override
    public List<Leave> search(Map<String, Object> params) {
        return leaveMapper.search(params);
    }

    private void fillLeaveDaysIfMissing(Leave leave) {
        if (leave == null || leave.getDays() != null) {
            return;
        }
        if (leave.getStartDate() == null || leave.getEndDate() == null) {
            return;
        }
        long daysBetween = ChronoUnit.DAYS.between(
                leave.getStartDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate(),
                leave.getEndDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate()
        );
        double days = daysBetween >= 0 ? (double) daysBetween + 1.0 : 0.0;
        leave.setDays(days);
    }
}
