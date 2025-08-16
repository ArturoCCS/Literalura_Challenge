package com.challenge.alura.literalura.repository;

import com.challenge.alura.literalura.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByTitleAndLanguage(String title, String language);
}