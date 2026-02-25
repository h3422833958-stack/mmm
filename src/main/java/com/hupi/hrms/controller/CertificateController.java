package com.hupi.hrms.controller;

import com.hupi.hrms.common.Result;
import com.hupi.hrms.entity.Certificate;
import com.hupi.hrms.service.CertificateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 证书管理控制器
 */
@RestController
@RequestMapping("/api/certificate")
@CrossOrigin
public class CertificateController {

    // 注入CertificateService
    @Autowired
    private CertificateService certificateService;

    // 获取所有证书信息
    @GetMapping
    public Result<List<Certificate>> findAll() {
        List<Certificate> certificates = certificateService.findAll();
        return Result.success(certificates);
    }

    // 根据ID获取证书信息
    @GetMapping("/{id}")
    public Result<Certificate> findById(@PathVariable Integer id) {
        Certificate certificate = certificateService.findById(id);
        return Result.success(certificate);
    }

    // 添加证书信息
    @PostMapping
    public Result<?> insert(@RequestBody Certificate certificate) {
        try {
            // 参数校验
            if (certificate == null) {
                return Result.error("证书信息不能为空");
            }
            if (certificate.getEmpId() == null) {
                return Result.error("员工ID不能为空");
            }
            if (certificate.getCertName() == null || certificate.getCertName().trim().isEmpty()) {
                return Result.error("证书名称不能为空");
            }
            if (certificate.getIssueDate() == null) {
                return Result.error("发证日期不能为空");
            }
            
            int result = certificateService.insert(certificate);
            if (result > 0) {
                return Result.success("添加成功");
            } else {
                return Result.error("添加失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("添加证书时发生错误：" + e.getMessage());
        }
    }

    // 更新证书信息
    @PutMapping
    public Result<?> update(@RequestBody Certificate certificate) {
        try {
            // 参数校验
            if (certificate == null) {
                return Result.error("证书信息不能为空");
            }
            if (certificate.getEcId() == null) {
                return Result.error("证书ID不能为空");
            }
            if (certificate.getEmpId() == null) {
                return Result.error("员工ID不能为空");
            }
            if (certificate.getCertName() == null || certificate.getCertName().trim().isEmpty()) {
                return Result.error("证书名称不能为空");
            }
            if (certificate.getIssueDate() == null) {
                return Result.error("发证日期不能为空");
            }
            
            int result = certificateService.update(certificate);
            if (result > 0) {
                return Result.success("更新成功");
            } else {
                return Result.error("更新失败，证书不存在或未做任何修改");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("更新证书时发生错误：" + e.getMessage());
        }
    }

    // 删除证书信息
    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Integer id) {
        try {
            // 参数校验
            if (id == null || id <= 0) {
                return Result.error("证书ID无效");
            }
            
            int result = certificateService.delete(id);
            if (result > 0) {
                return Result.success("删除成功");
            } else {
                return Result.error("删除失败，证书不存在");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("删除证书时发生错误：" + e.getMessage());
        }
    }

    // 搜索证书信息
    @GetMapping("/search")
    public Result<List<Certificate>> search(@RequestParam String keyword) {
        try {
            // 参数校验
            if (keyword == null || keyword.trim().isEmpty()) {
                return Result.success(certificateService.findAll());
            }
            
            List<Certificate> certificates = certificateService.search(keyword.trim());
            return Result.success(certificates);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("搜索证书时发生错误：" + e.getMessage());
        }
    }
}