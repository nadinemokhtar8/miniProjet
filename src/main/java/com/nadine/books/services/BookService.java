package com.nadine.books.services;

import java.math.BigDecimal;
import java.util.List;

import com.nadine.books.entities.Book;
import com.nadine.books.entities.Genre;

public interface BookService {

	Book saveBook(Book book);

	Book updateBook(Book book);

	void deleteBook(Book book);

	void deleteBookById(Long id);

	Book getBook(Long id);

	List<Book> getAllBooks();

	List<Book> findByTitle(String title);

	List<Book> findByTitleContains(String title);

	List<Book> findByTitlePrice(String title, BigDecimal price);

	List<Book> findByGenre(Genre genre);

	List<Book> findByGenreIdGenre(Long id);

	List<Book> findByOrderByTitleAsc();

	List<Book> sortBooksByTitlePrice();
}
