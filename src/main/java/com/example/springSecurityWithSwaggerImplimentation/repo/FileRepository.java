package com.example.springSecurityWithSwaggerImplimentation.repo;

import com.example.springSecurityWithSwaggerImplimentation.entity.File;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FileRepository extends JpaRepository<File,Long> {

    File findByfileName(String fileName);
}
