package com.example.bookstore.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service //  ENG MUHIM QATOR
public class FileService {

    private static final String BOOK_DIR = "uploads/books/";

    public String save(MultipartFile file) throws IOException {

        if (file.isEmpty()) {
            throw new RuntimeException("File is empty");
        }

        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
        Path path = Paths.get(BOOK_DIR + fileName);

        Files.createDirectories(path.getParent());
        Files.copy(file.getInputStream(), path);

        return "/uploads/books/" + fileName;
    }
}
