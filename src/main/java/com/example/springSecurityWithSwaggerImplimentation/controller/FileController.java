package com.example.springSecurityWithSwaggerImplimentation.controller;

import com.example.springSecurityWithSwaggerImplimentation.entity.File;
import com.example.springSecurityWithSwaggerImplimentation.service.serviceImpl.FileServiceImpl;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Optional;

@RestController
public class FileController {

    private final FileServiceImpl fileServiceImpl;

    public FileController(FileServiceImpl fileServiceImpl) {
        this.fileServiceImpl = fileServiceImpl;
    }

    @PostMapping("/upload/file")
    public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile multipartFile) {
        fileServiceImpl.uploadFile(multipartFile);
        return ResponseEntity.status(200).body("File upload Successfully" + multipartFile.getOriginalFilename());
    }

    @GetMapping("/downloadFile/id/{id}")
    public Optional<File> downloadFileById(@PathVariable Long id) {
        return fileServiceImpl.downloadFileById(id);
    }



//    @GetMapping("/downloadFile")
//    public byte[] downloadFileByFileName(@PathVariable String name ) {
//        byte[] downloadFile = fileServiceImpl.downloadFileByFileName(name);
//        System.out.println("File Downloaded successfully");
//        return downloadFile;
//    }


    @GetMapping("/downloadFile")
    public ResponseEntity<byte[]> downloadFileByFileName(@RequestParam String name) {
        File downloadFile = fileServiceImpl.downloadFileByFileName(name);
        System.out.println("File Downloaded successfully");
        return  ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + downloadFile.getFileName())
            .contentType(MediaType.parseMediaType(downloadFile.getFileType()))
            .body(downloadFile.getFileData());

    }



}
