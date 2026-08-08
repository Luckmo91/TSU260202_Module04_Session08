package com.re.tsu.baitap5.controller;

import com.re.tsu.baitap5.model.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    // Giả lập database bằng một List trong bộ nhớ
    private final List<Product> productDatabase = new ArrayList<>();

    // Thư mục lưu trữ ảnh
    private final String UPLOAD_DIR = "uploads/";

    @PostMapping
    public ResponseEntity<?> createProduct(
            @RequestParam("name") String name,
            @RequestParam("price") Double price,
            @RequestParam(value = "image", required = false) MultipartFile image) {

        // 1. Kiểm tra validate dữ liệu đầu vào
        if (name == null || name.trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Tên sản phẩm là bắt buộc");
        }
        if (price == null || price <= 0) {
            return ResponseEntity.badRequest().body("Giá sản phẩm phải lớn hơn 0");
        }
        if (image == null || image.isEmpty()) {
            return ResponseEntity.badRequest().body("Ảnh sản phẩm là bắt buộc");
        }

        try {
            // 2. Tạo thư mục 'uploads' nếu chưa tồn tại
            File directory = new File(UPLOAD_DIR);
            if (!directory.exists()) {
                directory.mkdirs();
            }

            // 3. Đổi tên file ảnh thành chuỗi ngẫu nhiên UUID để tránh trùng lặp
            String originalFilename = image.getOriginalFilename();
            String extension = "";
            if (originalFilename != null && originalFilename.contains(".")) {
                extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            }
            String newImageName = UUID.randomUUID().toString() + extension;

            // 4. Lưu ảnh vào thư mục uploads
            Path path = Paths.get(UPLOAD_DIR + newImageName);
            Files.write(path, image.getBytes());

            // 5. Giả lập lưu thông tin vào "Database"
            String productId = UUID.randomUUID().toString().substring(0, 8); // Tạo ID ngắn
            Product newProduct = new Product(productId, name, price, UPLOAD_DIR + newImageName);
            productDatabase.add(newProduct);

            // 6. Trả về thông tin sản phẩm vừa tạo thành công
            return ResponseEntity.status(HttpStatus.CREATED).body(newProduct);

        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Lỗi khi lưu file ảnh");
        }
    }
}
