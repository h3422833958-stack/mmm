package com.hupi.hrms.service;

import com.hupi.hrms.entity.SocialSecurity;
import java.util.List;

public interface SocialSecurityService {
    List<SocialSecurity> findAll();
    SocialSecurity findById(Integer id);
    int insert(SocialSecurity socialSecurity);
    int update(SocialSecurity socialSecurity);
    int delete(Integer id);
    List<SocialSecurity> search(String keyword);
}