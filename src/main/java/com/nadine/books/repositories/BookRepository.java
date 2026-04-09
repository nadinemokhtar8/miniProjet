package com.nadine.books.repositories;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nadine.books.entities.Book;
import com.nadine.books.entities.Genre;

public interface BookRepository extends JpaRepository<Book, Long> {

	List<Book> findByTitle(String title);

	List<Book> findByTitleContains(String title);

	@Query("select b from Book b where b.title like %:title and b.price > :price")
	List<Book> findByTitlePrice(@Param("title") String title, @Param("price") BigDecimal price);

	@Query("select b from Book b where b.genre = ?1")
	List<Book> findByGenre(Genre genre);

	List<Book> findByGenreIdGenre(Long id);

	List<Book> findByOrderByTitleAsc();

	@Query("select b from Book b order by b.title asc, b.price desc")
	List<Book> sortBooksByTitlePrice();
}
