package com.example.bookstore.controller;

import com.example.bookstore.entity.*;
import com.example.bookstore.repository.*;
import com.example.bookstore.service.LikeService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/like")
public class LikeController {

    private final LikeService likeService;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;

    public LikeController(LikeService likeService,
                          UserRepository userRepository,
                          BookRepository bookRepository) {
        this.likeService = likeService;
        this.userRepository = userRepository;
        this.bookRepository = bookRepository;
    }

    @PostMapping("/{bookId}/{type}")
    public String vote(@PathVariable Long bookId,
                       @PathVariable String type,
                       @AuthenticationPrincipal UserDetails userDetails) {

        User user = userRepository.findByEmail(userDetails.getUsername()).get();
        Book book = bookRepository.findById(bookId).get();

        likeService.vote(user, book, type.equals("like"));

        return "redirect:/user";
    }
}
