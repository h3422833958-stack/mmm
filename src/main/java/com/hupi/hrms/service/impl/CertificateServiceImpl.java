package com.hupi.hrms.service.impl;

import com.hupi.hrms.mapper.CertificateMapper;
import com.hupi.hrms.entity.Certificate;
import com.hupi.hrms.service.CertificateService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class CertificateServiceImpl implements CertificateService {

    @Resource
    private CertificateMapper certificateMapper;

    @Override
    public List<Certificate> findAll() {
        try {
            return certificateMapper.findAll();
        } catch (Exception e) {
            throw new RuntimeException("查询所有证书信息失败", e);
        }
    }

    @Override
    public Certificate findById(Integer id) {
        try {
            if (id == null || id <= 0) {
                throw new IllegalArgumentException("证书ID无效");
            }
            Certificate certificate = certificateMapper.findById(id);
            if (certificate == null) {
                throw new RuntimeException("未找到ID为" + id + "的证书信息");
            }
            return certificate;
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("根据ID查询证书信息失败", e);
        }
    }

    @Override
    public int insert(Certificate certificate) {
        try {
            if (certificate == null) {
                throw new IllegalArgumentException("证书信息不能为空");
            }
            // 业务逻辑验证
            validateCertificateData(certificate);
            
    
            
            int result = certificateMapper.insert(certificate);
            if (result <= 0) {
                throw new RuntimeException("插入证书信息到数据库失败");
            }
            return result;
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("添加证书信息失败", e);
        }
    }

    @Override
    public int update(Certificate certificate) {
        try {
            if (certificate == null) {
                throw new IllegalArgumentException("证书信息不能为空");
            }
            if (certificate.getEcId() == null || certificate.getEcId() <= 0) {
                throw new IllegalArgumentException("证书ID无效");
            }
            
            // 检查证书是否存在
            Certificate existingCert = certificateMapper.findById(certificate.getEcId());
            if (existingCert == null) {
                throw new RuntimeException("未找到ID为" + certificate.getEcId() + "的证书信息");
            }
            
            // 业务逻辑验证
            validateCertificateData(certificate);
            

            
            return certificateMapper.update(certificate);
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("更新证书信息失败", e);
        }
    }

    @Override
    public int delete(Integer id) {
        try {
            if (id == null || id <= 0) {
                throw new IllegalArgumentException("证书ID无效");
            }
            
            // 检查证书是否存在
            Certificate certificate = certificateMapper.findById(id);
            if (certificate == null) {
                throw new RuntimeException("未找到ID为" + id + "的证书信息");
            }
            
            int result = certificateMapper.delete(id);
            if (result <= 0) {
                throw new RuntimeException("删除证书信息失败");
            }
            return result;
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("删除证书信息失败", e);
        }
    }

    @Override
    public List<Certificate> search(String keyword) {
        try {
            if (keyword == null || keyword.trim().isEmpty()) {
                return certificateMapper.findAll();
            }
            return certificateMapper.search(keyword.trim());
        } catch (Exception e) {
            throw new RuntimeException("搜索证书信息失败", e);
        }
    }
    
    /**
     * 验证证书数据的有效性
     */
    private void validateCertificateData(Certificate certificate) {
        if (certificate.getEmpId() == null || certificate.getEmpId() <= 0) {
            throw new IllegalArgumentException("员工ID无效");
        }
        if (certificate.getCertName() == null || certificate.getCertName().trim().isEmpty()) {
            throw new IllegalArgumentException("证书名称不能为空");
        }
        if (certificate.getIssueDate() == null) {
            throw new IllegalArgumentException("发证日期不能为空");
        }
        // 验证证书有效期不能早于发证日期
        if (certificate.getExpireDate() != null && certificate.getExpireDate().before(certificate.getIssueDate())) {
            throw new IllegalArgumentException("证书有效期不能早于发证日期");
        }
        // 验证发证机构
        if (certificate.getIssuingAuth() != null && certificate.getIssuingAuth().trim().isEmpty()) {
            throw new IllegalArgumentException("发证机构不能为空");
        }
    }
}