package com.example.bookstore.controller;

import com.example.bookstore.entity.Book;
import com.example.bookstore.repository.BookRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class ReadController {

    private final BookRepository bookRepository;

    public ReadController(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @GetMapping("/read/{id}")
    public String read(@PathVariable Long id, Model model) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        // VIEW COUNT +1
        if (book.getViewCount() == null) {
            book.setViewCount(1L);
        } else {
            book.setViewCount(book.getViewCount() + 1);
        }

        bookRepository.save(book);

        model.addAttribute("book", book);
        return "read";
    }
}

