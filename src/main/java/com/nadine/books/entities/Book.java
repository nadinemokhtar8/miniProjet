package com.nadine.books.entities;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Book {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idBook;

	@Column(nullable = false, length = 150)
	private String title;

	@Column(nullable = false, length = 120)
	private String author;

	@Column(nullable = false, unique = true, length = 20)
	private String isbn;

	private LocalDate publicationDate;

	@Column(nullable = false, precision = 10, scale = 2)
	private BigDecimal price;

	private Integer stockQuantity;

	@ManyToOne
	private Genre genre;

	public Book() {
	}

	public Book(Long idBook, String title, String author, String isbn, LocalDate publicationDate, BigDecimal price,
			Integer stockQuantity, Genre genre) {
		this.idBook = idBook;
		this.title = title;
		this.author = author;
		this.isbn = isbn;
		this.publicationDate = publicationDate;
		this.price = price;
		this.stockQuantity = stockQuantity;
		this.genre = genre;
	}

	public Long getIdBook() {
		return idBook;
	}

	public void setIdBook(Long idBook) {
		this.idBook = idBook;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public String getIsbn() {
		return isbn;
	}

	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}

	public LocalDate getPublicationDate() {
		return publicationDate;
	}

	public void setPublicationDate(LocalDate publicationDate) {
		this.publicationDate = publicationDate;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public Integer getStockQuantity() {
		return stockQuantity;
	}

	public void setStockQuantity(Integer stockQuantity) {
		this.stockQuantity = stockQuantity;
	}

	public Genre getGenre() {
		return genre;
	}

	public void setGenre(Genre genre) {
		this.genre = genre;
	}

	@Override
	public String toString() {
		return "Book{" +
				"idBook=" + idBook +
				", title='" + title + '\'' +
				", author='" + author + '\'' +
				", isbn='" + isbn + '\'' +
				", publicationDate=" + publicationDate +
				", price=" + price +
				", stockQuantity=" + stockQuantity +
				'}';
	}
}
