package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class CertificateServiceImpl implements ICertificateService {

    @Autowired
    private ICertificateRepository repo;

    @Override
    public Certificate addCertificate(Certificate certificate) {
        return repo.save(certificate);
    }

    @Override
    public Certificate updateCertificate(Long id, Certificate certificate) {
        Certificate existing = repo.findById(id).orElseThrow(NoSuchElementException::new);
        existing.setYear(certificate.getYear());
        existing.setCollege(certificate.getCollege());
        return repo.save(existing);
    }

    @Override
    public Certificate getCertificateById(Long id) {
        return repo.findById(id).orElseThrow(NoSuchElementException::new);
    }

    @Override
    public List<Certificate> getAllCertificates() {
        return repo.findAll();
    }

    @Override
    public void deleteCertificate(Long id) {
        repo.deleteById(id);
    }
}
