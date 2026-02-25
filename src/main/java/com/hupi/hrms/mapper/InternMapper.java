package com.hupi.hrms.mapper;

import com.hupi.hrms.entity.Intern;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface InternMapper {
    List<Intern> findAll();
    Intern findById(Integer id);
    int insert(Intern intern);
    int update(Intern intern);
    int delete(Integer id);
    List<Intern> search(String keyword);
}