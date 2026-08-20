package com.guillermoaledo.bookshelf.book;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OrderColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "books")
public class Book {

	@Id
	private UUID id;

	@Column(nullable = false, length = 200)
	private String title;

	@ElementCollection(fetch = FetchType.EAGER)
	@CollectionTable(name = "book_authors", joinColumns = @JoinColumn(name = "book_id"))
	@Column(name = "author_name", nullable = false, length = 150)
	@OrderColumn(name = "author_order")
	private List<String> authors = new ArrayList<>();

	@Column(length = 20, unique = true)
	private String isbn;

	@Column(columnDefinition = "TEXT")
	private String description;

	@Column(name = "cover_url", length = 500)
	private String coverUrl;

	@Column(name = "published_year")
	private Integer publishedYear;

	@Column(name = "page_count")
	private Integer pageCount;

	protected Book() {
	}

	public Book(String title, List<String> authors, String isbn, String description, String coverUrl,
			Integer publishedYear, Integer pageCount) {
		this.id = UUID.randomUUID();
		this.title = title;
		this.authors = new ArrayList<>(authors);
		this.isbn = isbn;
		this.description = description;
		this.coverUrl = coverUrl;
		this.publishedYear = publishedYear;
		this.pageCount = pageCount;
	}

	public UUID getId() { return id; }
	public String getTitle() { return title; }
	public List<String> getAuthors() { return List.copyOf(authors); }
	public String getIsbn() { return isbn; }
	public String getDescription() { return description; }
	public String getCoverUrl() { return coverUrl; }
	public Integer getPublishedYear() { return publishedYear; }
	public Integer getPageCount() { return pageCount; }
}

