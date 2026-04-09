package com.nadine.books;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;

import com.nadine.books.entities.Book;
import com.nadine.books.entities.Genre;
import com.nadine.books.repositories.BookRepository;

@SpringBootTest
class LivresApplicationTests {

	@Autowired
	private BookRepository bookRepository;

	@Test
	void contextLoads() {
	}

	@Test
	public void testFindByTitle() {
		List<Book> books = bookRepository.findByTitle("Dune");
		for (Book b : books) {
			System.out.println(b);
		}
	}

	@Test
	public void testFindByTitleContains() {
		List<Book> books = bookRepository.findByTitleContains("Code");
		for (Book b : books) {
			System.out.println(b);
		}
	}

	@Test
	public void testFindByTitlePrice() {
		List<Book> books = bookRepository.findByTitlePrice("Code", new BigDecimal("50"));
		for (Book b : books) {
			System.out.println(b);
		}
	}

	@Test
	public void testFindByGenre() {
		Genre genre = new Genre();
		genre.setIdGenre(1L);
		List<Book> books = bookRepository.findByGenre(genre);
		for (Book b : books) {
			System.out.println(b);
		}
	}

	@Test
	public void testFindByGenreIdGenre() {
		List<Book> books = bookRepository.findByGenreIdGenre(1L);
		for (Book b : books) {
			System.out.println(b);
		}
	}

	@Test
	public void testFindByOrderByTitleAsc() {
		List<Book> books = bookRepository.findByOrderByTitleAsc();
		for (Book b : books) {
			System.out.println(b);
		}
	}

	@Test
	public void testSortBooksByTitlePrice() {
		List<Book> books = bookRepository.sortBooksByTitlePrice();
		for (Book b : books) {
			System.out.println(b);
		}
	}
}
