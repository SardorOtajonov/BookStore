package com.example.bookstore.controller;

import com.example.bookstore.entity.Book;
import com.example.bookstore.service.BookService;
import com.example.bookstore.service.FileService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final BookService bookService;
    private final FileService fileService;

    // 🔴 IKKALASINI HAM CONSTRUCTOR'DA INJECT QILAMIZ
    public AdminController(BookService bookService,
                           FileService fileService) {
        this.bookService = bookService;
        this.fileService = fileService;
    }

    @GetMapping
    public String adminPage(Model model) {
        model.addAttribute("books", bookService.findAll());
        return "admin";
    }

    @GetMapping("/add-book")
    public String addBookForm(Model model) {
        model.addAttribute("book", new Book());
        return "add-book";
    }

    @PostMapping("/add-book")
    public String addBook(@RequestParam String title,
                          @RequestParam String author,
                          @RequestParam MultipartFile image,
                          @RequestParam MultipartFile file) throws Exception {

        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setImageUrl(fileService.save(image));
        book.setFileUrl(fileService.save(file));

        bookService.save(book);
        return "redirect:/admin";
    }

    @GetMapping("/search")
    public String search(@RequestParam String keyword, Model model) {
        model.addAttribute("books", bookService.search(keyword));
        return "admin";
    }
    @PostMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteById(id);
        return "redirect:/admin";
    }
}
