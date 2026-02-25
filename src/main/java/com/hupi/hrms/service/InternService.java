package com.hupi.hrms.service;

import com.hupi.hrms.entity.Intern;
import java.util.List;

public interface InternService {
    List<Intern> findAll();
    Intern findById(Integer id);
    int insert(Intern intern);
    int update(Intern intern);
    int delete(Integer id);
    List<Intern> search(String keyword);
}