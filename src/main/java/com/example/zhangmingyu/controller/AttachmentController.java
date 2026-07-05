package com.example.zhangmingyu.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

@Controller
public class AttachmentController {

    @Value("${file.upload-dir:./uploads/pet/}")
    private String uploadDir;

    @GetMapping("/pet/{filename:.+}")
    public ResponseEntity<Resource> getPetFile(@PathVariable String filename) throws IOException {
        return getFile(filename);
    }

    @GetMapping("/uploads/pet/{filename:.+}")
    public ResponseEntity<Resource> getUploadsFile(@PathVariable String filename) throws IOException {
        return getFile(filename);
    }

    private ResponseEntity<Resource> getFile(String filename) throws IOException {
        // 将相对路径转为绝对路径，防止路径错误
        File file = new File(uploadDir, filename);
        if (!file.exists()) {
            // 尝试从项目根目录查找
            File rootFile = new File("./uploads/pet/", filename);
            if (rootFile.exists()) {
                file = rootFile;
            } else {
                return ResponseEntity.notFound().build();
            }
        }

        Resource resource = new FileSystemResource(file);
        String contentType = Files.probeContentType(file.toPath());
        if (contentType == null) {
            contentType = "application/octet-stream";
        }
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(contentType))
                .body(resource);
    }
}