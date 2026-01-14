package com.example.bookstore.repository;

import com.example.bookstore.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BookLikeRepository extends JpaRepository<BookLike, Long> {

    Optional<BookLike> findByUserAndBook(User user, Book book);

    long countByBookAndLiked(Book book, boolean liked);
}
