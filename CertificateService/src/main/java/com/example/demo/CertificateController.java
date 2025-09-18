package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/certificates")
public class CertificateController {

    @Autowired
    private ICertificateService service;

    // Create
    @PostMapping
    public Certificate add(@RequestBody Certificate certificate) {
        return service.addCertificate(certificate);
    }

    // Read all
    @GetMapping
    public List<Certificate> list() {
        return service.getAllCertificates();
    }

    // Read by ID
    @GetMapping("/{id}")
    public ResponseEntity<Certificate> get(@PathVariable("id") Long id) {
        try {
            Certificate certificate = service.getCertificateById(id);
            return new ResponseEntity<>(certificate, HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<Certificate> update(@PathVariable("id") Long id, @RequestBody Certificate certificate) {
        try {
            Certificate updated = service.updateCertificate(id, certificate);
            return new ResponseEntity<>(updated, HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Delete
    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Long id) {
        service.deleteCertificate(id);
    }
}
