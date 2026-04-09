package com.nadine.books.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nadine.books.entities.Genre;

public interface GenreRepository extends JpaRepository<Genre, Long> {
}
