package com.hupi.hrms.service.impl;

import com.hupi.hrms.entity.UtilityFee;
import com.hupi.hrms.mapper.UtilityFeeMapper;
import com.hupi.hrms.service.UtilityFeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UtilityFeeServiceImpl implements UtilityFeeService {

    @Autowired
    private UtilityFeeMapper utilityFeeMapper;

    @Override
    public List<UtilityFee> findAll() {
        return utilityFeeMapper.findAll();
    }

    @Override
    public UtilityFee findById(Integer ufId) {
        return utilityFeeMapper.findById(ufId);
    }

    @Override
    public int insert(UtilityFee utilityFee) {
        // 检查同一员工同一月份是否存在重复记录
        int count = utilityFeeMapper.checkDuplicate(utilityFee);
        if (count > 0) {
            throw new RuntimeException("该员工当月水电费记录已存在");
        }
        // 计算总费用
        utilityFee.setTotalFee(utilityFee.getWaterFee().add(utilityFee.getElectricityFee()));
        return utilityFeeMapper.insert(utilityFee);
    }

    @Override
    public int update(UtilityFee utilityFee) {
        // 检查同一员工同一月份是否存在重复记录（排除自身）
        int count = utilityFeeMapper.checkDuplicate(utilityFee);
        if (count > 0) {
            throw new RuntimeException("该员工当月水电费记录已存在");
        }
        // 计算总费用
        utilityFee.setTotalFee(utilityFee.getWaterFee().add(utilityFee.getElectricityFee()));
        return utilityFeeMapper.update(utilityFee);
    }

    @Override
    public int delete(Integer ufId) {
        return utilityFeeMapper.delete(ufId);
    }

    @Override
    public List<UtilityFee> findByEmpId(Integer empId) {
        return utilityFeeMapper.findByEmpId(empId);
    }

    @Override
    public List<UtilityFee> findByMonth(String feeMonth) {
        return utilityFeeMapper.findByMonth(feeMonth);
    }

    @Override
    public int updatePaymentStatus(Integer ufId, Integer paymentStatus, Integer deductionId) {
        return utilityFeeMapper.updatePaymentStatus(ufId, paymentStatus, deductionId);
    }
}