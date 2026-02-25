package com.hupi.hrms.mapper;

import com.hupi.hrms.entity.UtilityFee;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface UtilityFeeMapper {
    // 查询所有水电费记录
    List<UtilityFee> findAll();
    
    // 根据ID查询水电费记录
    UtilityFee findById(Integer ufId);
    
    // 添加水电费记录
    int insert(UtilityFee utilityFee);
    
    // 更新水电费记录
    int update(UtilityFee utilityFee);
    
    // 删除水电费记录
    int delete(Integer ufId);
    
    // 根据员工ID查询水电费记录
    List<UtilityFee> findByEmpId(Integer empId);
    
    // 根据月份查询水电费记录
    List<UtilityFee> findByMonth(String feeMonth);
    
    // 检查同一员工同一月份是否存在重复记录
    int checkDuplicate(UtilityFee utilityFee);
    
    // 更新代扣状态
    int updatePaymentStatus(Integer ufId, Integer paymentStatus, Integer deductionId);
}