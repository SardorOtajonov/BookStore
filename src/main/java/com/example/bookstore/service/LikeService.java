package com.example.bookstore.service;

import com.example.bookstore.entity.*;
import com.example.bookstore.repository.*;
import org.springframework.stereotype.Service;

@Service
public class LikeService {

    private final BookLikeRepository likeRepository;

    public LikeService(BookLikeRepository likeRepository) {
        this.likeRepository = likeRepository;
    }

    public void vote(User user, Book book, boolean liked) {

        likeRepository.findByUserAndBook(user, book)
                .ifPresentOrElse(
                        bl -> {
                            bl.setLiked(liked);
                            likeRepository.save(bl);
                        },
                        () -> {
                            BookLike bl = new BookLike();
                            bl.setUser(user);
                            bl.setBook(book);
                            bl.setLiked(liked);
                            likeRepository.save(bl);
                        }
                );
    }

    public long likes(Book book) {
        return likeRepository.countByBookAndLiked(book, true);
    }

    public long dislikes(Book book) {
        return likeRepository.countByBookAndLiked(book, false);
    }
}
