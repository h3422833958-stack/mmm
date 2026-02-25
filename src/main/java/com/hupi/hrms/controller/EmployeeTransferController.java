package com.hupi.hrms.controller;

import com.hupi.hrms.common.Result;
import com.hupi.hrms.dto.EmployeeTransferRequest;
import com.hupi.hrms.entity.EmployeeTransfer;
import com.hupi.hrms.mapper.EmployeeMapper;
import com.hupi.hrms.service.EmployeeTransferService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 职工调动控制器
 */
@RestController
@RequestMapping("/api/employee-transfer")
@CrossOrigin
public class EmployeeTransferController {

    // 注入EmployeeTransferService
    @Autowired
    private EmployeeTransferService employeeTransferService;

    @Autowired
    private EmployeeMapper employeeMapper;

    // 获取所有调动信息
    @GetMapping
    public Result<List<EmployeeTransfer>> findAll() {
        List<EmployeeTransfer> employeeTransfers = employeeTransferService.findAll();
        return Result.success(employeeTransfers);
    }

    // 根据ID获取调动信息
    @GetMapping("/{id}")
    public Result<EmployeeTransfer> findById(@PathVariable Integer id) {
        try {
            System.out.println("[DEBUG] findById called with id: " + id);
            EmployeeTransfer employeeTransfer = employeeTransferService.findById(id);
            System.out.println("[DEBUG] findById returned: " + (employeeTransfer != null ? "object" : "null"));
            if (employeeTransfer != null) {
                return Result.success(employeeTransfer);
            } else {
                return Result.error("调动记录不存在");
            }
        } catch (Exception e) {
            System.out.println("[ERROR] Exception in findById: " + e.getMessage());
            e.printStackTrace();
            return Result.error("获取调动记录失败: " + e.getMessage());
        }
    }

    // 添加调动信息
    @PostMapping
    public Result<?> insert(@RequestBody EmployeeTransferRequest request) {
        EmployeeTransfer employeeTransfer = mapRequest(request);
        if (employeeTransfer == null) {
            return Result.error("操作人不存在，请传有效工号/姓名");
        }
        int result = employeeTransferService.insert(employeeTransfer);
        if (result > 0) {
            return Result.success();
        } else {
            return Result.error("添加失败");
        }
    }

    // 更新调动信息
    @PutMapping
    public Result<?> update(@RequestBody EmployeeTransferRequest request) {
        try {
            System.out.println("[DEBUG] update - received request: " + request);
            EmployeeTransfer employeeTransfer = mapRequest(request);
            if (employeeTransfer == null) {
                return Result.error("操作人不存在，请传有效工号/姓名");
            }
            int result = employeeTransferService.update(employeeTransfer);
            System.out.println("[DEBUG] update - result: " + result);
            if (result > 0) {
                return Result.success();
            } else {
                return Result.error("更新失败");
            }
        } catch (Exception e) {
            System.out.println("[ERROR] Exception in update: " + e.getMessage());
            e.printStackTrace();
            return Result.error("更新失败: " + e.getMessage());
        }
    }

    // 删除调动信息
    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Integer id) {
        int result = employeeTransferService.delete(id);
        if (result > 0) {
            return Result.success();
        } else {
            return Result.error("删除失败");
        }
    }

    // 搜索调动信息
    @GetMapping("/search")
    public Result<List<EmployeeTransfer>> search(@RequestParam String keyword) {
        try {
            System.out.println("[DEBUG] search called with keyword: " + keyword);
            List<EmployeeTransfer> employeeTransfers = employeeTransferService.search(keyword);
            System.out.println("[DEBUG] search returned " + employeeTransfers.size() + " records");
            return Result.success(employeeTransfers);
        } catch (Exception e) {
            System.out.println("[ERROR] Exception in search: " + e.getMessage());
            e.printStackTrace();
            return Result.error("搜索失败: " + e.getMessage());
        }
    }
    private EmployeeTransfer mapRequest(EmployeeTransferRequest request) {
        if (request == null) {
            return null;
        }
        EmployeeTransfer employeeTransfer = new EmployeeTransfer();
        employeeTransfer.setEtId(request.getEtId());
        employeeTransfer.setEmpId(request.getEmpId());
        employeeTransfer.setOldDeptId(request.getOldDeptId());
        employeeTransfer.setNewDeptId(request.getNewDeptId());
        employeeTransfer.setOldPosId(request.getOldPosId());
        employeeTransfer.setNewPosId(request.getNewPosId());
        employeeTransfer.setOldDeptName(request.getOldDeptName());
        employeeTransfer.setNewDeptName(request.getNewDeptName());
        employeeTransfer.setOldPosName(request.getOldPosName());
        employeeTransfer.setNewPosName(request.getNewPosName());
        employeeTransfer.setEmpName(request.getEmpName());
        employeeTransfer.setEmpNo(request.getEmpNo());
        employeeTransfer.setTransferDate(request.getTransferDate());
        employeeTransfer.setTransferReason(request.getTransferReason());
        employeeTransfer.setTransferType(request.getTransferType());
        employeeTransfer.setCreateTime(request.getCreateTime());
        employeeTransfer.setUpdateTime(request.getUpdateTime());
        employeeTransfer.setRemark(request.getRemark());

        Integer createBy = resolveCreateBy(request.getCreateBy());
        if (request.getCreateBy() != null && createBy == null) {
            return null;
        }
        employeeTransfer.setCreateBy(createBy);
        return employeeTransfer;
    }

    private Integer resolveCreateBy(String createBy) {
        if (createBy == null || createBy.trim().isEmpty()) {
            return null;
        }
        String value = createBy.trim();
        if (value.matches("^\\d+$")) {
            try {
                return Integer.valueOf(value);
            } catch (NumberFormatException ex) {
                return null;
            }
        }
        Integer idByNo = employeeMapper.findIdByEmpNo(value);
        if (idByNo != null) {
            return idByNo;
        }
        return employeeMapper.findIdByEmpName(value);
    }
}
