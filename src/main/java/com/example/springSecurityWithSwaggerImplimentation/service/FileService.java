package com.example.springSecurityWithSwaggerImplimentation.service;

import com.example.springSecurityWithSwaggerImplimentation.entity.File;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Optional;

@Service
public interface FileService {
    ResponseEntity<String> uploadFile(MultipartFile multipartFile);

    Optional<File> downloadFileById(Long id);

    File downloadFileByFileName(String fileName);
}
