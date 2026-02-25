package com.hupi.hrms.service;

import com.hupi.hrms.entity.Certificate;
import java.util.List;

public interface CertificateService {
    List<Certificate> findAll();
    Certificate findById(Integer id);
    int insert(Certificate certificate);
    int update(Certificate certificate);
    int delete(Integer id);
    List<Certificate> search(String keyword);
}