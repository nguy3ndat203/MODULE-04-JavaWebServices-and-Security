package com.example.spring_project.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@RestController
@RequestMapping("/api/files")
public class FileUploadController {

  private static final String UPLOAD_DIR = "uploads";

  @PostMapping("/upload")
  public ResponseEntity<String> uploadFile(@RequestParam("image") MultipartFile file) throws IOException {
    if (file.isEmpty()) {
      throw new IllegalArgumentException("Vui lòng chọn file để tải lên");
    }

    String originalFilename = file.getOriginalFilename();
    if (originalFilename == null ||
        !(originalFilename.toLowerCase().endsWith(".png") || originalFilename.toLowerCase().endsWith(".jpg"))) {
      throw new IllegalArgumentException("Chỉ chấp nhận file có định dạng .png hoặc .jpg");
    }

    // Tự động tạo thư mục uploads nếu chưa tồn tại
    Path uploadPath = Paths.get(UPLOAD_DIR);
    if (!Files.exists(uploadPath)) {
      Files.createDirectories(uploadPath);
    }

    // Lưu file giữ nguyên tên gốc
    Path filePath = uploadPath.resolve(originalFilename);
    Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

    return ResponseEntity.ok("Upload thành công! Đường dẫn: " + filePath.toString());
  }
}
