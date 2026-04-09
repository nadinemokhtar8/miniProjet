package com.nadine.books.services;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.nadine.books.entities.Book;
import com.nadine.books.entities.Genre;
import com.nadine.books.repositories.BookRepository;

@Service
public class BookServiceImpl implements BookService {

	private final BookRepository bookRepository;

	public BookServiceImpl(BookRepository bookRepository) {
		this.bookRepository = bookRepository;
	}

	@Override
	public Book saveBook(Book book) {
		return bookRepository.save(book);
	}

	@Override
	public Book updateBook(Book book) {
		return bookRepository.save(book);
	}

	@Override
	public void deleteBook(Book book) {
		bookRepository.delete(book);
	}

	@Override
	public void deleteBookById(Long id) {
		bookRepository.deleteById(id);
	}

	@Override
	public Book getBook(Long id) {
		return bookRepository.findById(id).orElse(null);
	}

	@Override
	public List<Book> getAllBooks() {
		return bookRepository.findAll();
	}

	@Override
	public List<Book> findByTitle(String title) {
		return bookRepository.findByTitle(title);
	}

	@Override
	public List<Book> findByTitleContains(String title) {
		return bookRepository.findByTitleContains(title);
	}

	@Override
	public List<Book> findByTitlePrice(String title, BigDecimal price) {
		return bookRepository.findByTitlePrice(title, price);
	}

	@Override
	public List<Book> findByGenre(Genre genre) {
		return bookRepository.findByGenre(genre);
	}

	@Override
	public List<Book> findByGenreIdGenre(Long id) {
		return bookRepository.findByGenreIdGenre(id);
	}

	@Override
	public List<Book> findByOrderByTitleAsc() {
		return bookRepository.findByOrderByTitleAsc();
	}

	@Override
	public List<Book> sortBooksByTitlePrice() {
		return bookRepository.sortBooksByTitlePrice();
	}
}
