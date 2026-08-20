package com.guillermoaledo.bookshelf.library;

import java.time.Instant;
import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;

import com.guillermoaledo.bookshelf.book.Book;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "library_entries")
public class LibraryEntry {

	@Id
	private UUID id;

	@OneToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(name = "book_id", nullable = false, unique = true)
	private Book book;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 30)
	private ReadingStatus status;

	@Column(name = "current_page", nullable = false)
	private int currentPage;

	private Integer rating;

	@Column(columnDefinition = "TEXT")
	private String notes;

	@ElementCollection(fetch = FetchType.LAZY)
	@CollectionTable(name = "library_entry_tags", joinColumns = @JoinColumn(name = "library_entry_id"))
	@Column(name = "tag", nullable = false, length = 50)
	private Set<String> tags = new LinkedHashSet<>();

	@Column(name = "added_at", nullable = false)
	private Instant addedAt;

	@Column(name = "started_at")
	private LocalDate startedAt;

	@Column(name = "finished_at")
	private LocalDate finishedAt;

	protected LibraryEntry() {
	}

	public LibraryEntry(Book book) {
		this.id = UUID.randomUUID();
		this.book = book;
		this.status = ReadingStatus.WANT_TO_READ;
		this.currentPage = 0;
		this.addedAt = Instant.now();
	}

	public UUID getId() { return id; }
	public Book getBook() { return book; }
	public ReadingStatus getStatus() { return status; }
	public int getCurrentPage() { return currentPage; }
	public Integer getRating() { return rating; }
	public String getNotes() { return notes; }
	public Set<String> getTags() { return Set.copyOf(tags); }
	public Instant getAddedAt() { return addedAt; }
	public LocalDate getStartedAt() { return startedAt; }
	public LocalDate getFinishedAt() { return finishedAt; }
}

