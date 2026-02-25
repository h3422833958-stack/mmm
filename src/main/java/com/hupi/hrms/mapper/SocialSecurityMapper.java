package com.hupi.hrms.mapper;

import com.hupi.hrms.entity.SocialSecurity;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

// @Mapper：告诉MyBatis这是操作数据库的接口
@Mapper
public interface SocialSecurityMapper {
    // 查询所有社保信息
    List<SocialSecurity> findAll();

    // 根据ID查询社保信息
    SocialSecurity findById(Integer id);

    // 添加社保信息
    int insert(SocialSecurity socialSecurity);

    // 更新社保信息
    int update(SocialSecurity socialSecurity);

    // 删除社保信息
    int delete(Integer id);

    // 搜索社保信息
    List<SocialSecurity> search(String keyword);
}