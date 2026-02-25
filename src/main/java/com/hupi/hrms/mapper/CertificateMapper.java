package com.hupi.hrms.mapper;

import com.hupi.hrms.entity.Certificate;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

// @Mapper：告诉MyBatis这是操作数据库的接口
@Mapper
public interface CertificateMapper {
    // 查询所有证书信息
    List<Certificate> findAll();

    // 根据ID查询证书信息
    Certificate findById(Integer id);

    // 添加证书信息
    int insert(Certificate certificate);

    // 更新证书信息
    int update(Certificate certificate);

    // 删除证书信息
    int delete(Integer id);

    // 搜索证书信息
    List<Certificate> search(String keyword);
}