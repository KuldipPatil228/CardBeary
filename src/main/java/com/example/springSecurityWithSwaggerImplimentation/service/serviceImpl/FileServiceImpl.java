package com.example.springSecurityWithSwaggerImplimentation.service.serviceImpl;

import com.example.springSecurityWithSwaggerImplimentation.entity.File;
import com.example.springSecurityWithSwaggerImplimentation.repo.FileRepository;
import com.example.springSecurityWithSwaggerImplimentation.service.FileService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Optional;


@Service
public class FileServiceImpl implements FileService {

    private final FileRepository fileRepository;

    public FileServiceImpl(FileRepository fileRepository) {
        this.fileRepository = fileRepository;
    }

    @Override
    public ResponseEntity<String> uploadFile(MultipartFile multipartFile) {
        if (multipartFile.isEmpty()) {
            return ResponseEntity.badRequest().body("Please select a file to upload.");
        }

        File file = new File();
        file.setFileName(multipartFile.getOriginalFilename());
        file.setFileType(multipartFile.getContentType());

        try {
            file.setFileData(multipartFile.getBytes());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        fileRepository.save(file);
        return null;
    }

    @Override
    public Optional<File> downloadFileById(Long id) {
        return fileRepository.findById(id);
    }


    @Override
    public File downloadFileByFileName(String fileName) {
        return fileRepository.findByfileName(fileName);

    }

}
