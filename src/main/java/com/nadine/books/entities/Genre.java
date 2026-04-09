package com.nadine.books.entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Genre {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idGenre;

	private String nameGenre;

	private String descriptionGenre;

	@JsonIgnore
	@OneToMany(mappedBy = "genre")
	private List<Book> books;

	public Genre() {
	}

	public Genre(Long idGenre, String nameGenre, String descriptionGenre, List<Book> books) {
		this.idGenre = idGenre;
		this.nameGenre = nameGenre;
		this.descriptionGenre = descriptionGenre;
		this.books = books;
	}

	public Long getIdGenre() {
		return idGenre;
	}

	public void setIdGenre(Long idGenre) {
		this.idGenre = idGenre;
	}

	public String getNameGenre() {
		return nameGenre;
	}

	public void setNameGenre(String nameGenre) {
		this.nameGenre = nameGenre;
	}

	public String getDescriptionGenre() {
		return descriptionGenre;
	}

	public void setDescriptionGenre(String descriptionGenre) {
		this.descriptionGenre = descriptionGenre;
	}

	public List<Book> getBooks() {
		return books;
	}

	public void setBooks(List<Book> books) {
		this.books = books;
	}

	@Override
	public String toString() {
		return "Genre{" +
				"idGenre=" + idGenre +
				", nameGenre='" + nameGenre + '\'' +
				", descriptionGenre='" + descriptionGenre + '\'' +
				'}';
	}
}
