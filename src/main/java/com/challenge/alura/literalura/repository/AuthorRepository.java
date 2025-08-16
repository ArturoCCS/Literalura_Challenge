package com.challenge.alura.literalura.repository;

import com.challenge.alura.literalura.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AuthorRepository extends JpaRepository<Author, Long> {
    List<Author> findByBirthYearLessThanEqualAndDeathYearGreaterThanEqualOrDeathYearIsNull(Integer year1, Integer year2);
    List<Author> findByNameAndBirthYearAndDeathYear(String name, Integer birthYear, Integer deathYear);
}