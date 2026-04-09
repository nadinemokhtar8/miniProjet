package com.nadine.books;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.nadine.books.entities.Book;
import com.nadine.books.entities.Genre;
import com.nadine.books.repositories.GenreRepository;
import com.nadine.books.services.BookService;

@SpringBootApplication
public class LivresApplication {

	public static void main(String[] args) {
		SpringApplication.run(LivresApplication.class, args);
	}

	@Bean
	CommandLineRunner demo(BookService bookService, GenreRepository genreRepository) {
		return args -> {
			if (bookService.getAllBooks().isEmpty()) {
				Genre informatique = genreRepository.save(
						new Genre(null, "Informatique", "Livres techniques et programmation", new ArrayList<>()));
				Genre roman = genreRepository.save(
						new Genre(null, "Roman", "Romans et fiction", new ArrayList<>()));

				bookService.saveBook(new Book(null, "Spring Boot", "Craig Walls", "9781111111111",
						LocalDate.of(2024, 1, 10), new BigDecimal("89.90"), 12, informatique));
				bookService.saveBook(new Book(null, "Clean Code", "Robert C. Martin", "9782222222222",
						LocalDate.of(2020, 5, 15), new BigDecimal("75.00"), 8, informatique));
				bookService.saveBook(new Book(null, "Le Petit Prince", "Antoine de Saint-Exupery", "9783333333333",
						LocalDate.of(1943, 4, 6), new BigDecimal("35.50"), 20, roman));
				bookService.saveBook(new Book(null, "Dune", "Frank Herbert", "9784444444444",
						LocalDate.of(1965, 8, 1), new BigDecimal("64.90"), 10, roman));
			}
		};
	}
}
