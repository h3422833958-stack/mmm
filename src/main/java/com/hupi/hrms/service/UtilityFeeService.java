package com.hupi.hrms.service;

import com.hupi.hrms.entity.UtilityFee;
import java.util.List;

public interface UtilityFeeService {
    List<UtilityFee> findAll();
    UtilityFee findById(Integer ufId);
    int insert(UtilityFee utilityFee);
    int update(UtilityFee utilityFee);
    int delete(Integer ufId);
    List<UtilityFee> findByEmpId(Integer empId);
    List<UtilityFee> findByMonth(String feeMonth);
    int updatePaymentStatus(Integer ufId, Integer paymentStatus, Integer deductionId);
}