package com.example.demo;

import java.util.List;

public interface ICertificateService {
    Certificate addCertificate(Certificate certificate);
    Certificate updateCertificate(Long id, Certificate certificate);
    Certificate getCertificateById(Long id);
    List<Certificate> getAllCertificates();
    void deleteCertificate(Long id);
}
