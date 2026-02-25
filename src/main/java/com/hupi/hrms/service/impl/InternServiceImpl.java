package com.hupi.hrms.service.impl;

import com.hupi.hrms.entity.Intern;
import com.hupi.hrms.mapper.InternMapper;
import com.hupi.hrms.service.InternService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

// @Service：标记这是业务逻辑层组件
@Service
public class InternServiceImpl implements InternService {

    // 自动注入InternMapper（MyBatis会生成实现类）
    @Autowired
    private InternMapper internMapper;

    @Override
    public List<Intern> findAll() {
        return internMapper.findAll();
    }

    @Override
    public Intern findById(Integer id) {
        return internMapper.findById(id);
    }

    @Override
    public int insert(Intern intern) {
        return internMapper.insert(intern);
    }

    @Override
    public int update(Intern intern) {
        return internMapper.update(intern);
    }

    @Override
    public int delete(Integer id) {
        return internMapper.delete(id);
    }

    @Override
    public List<Intern> search(String keyword) {
        return internMapper.search(keyword);
    }
}