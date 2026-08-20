package com.guillermoaledo.bookshelf.library.dto;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import com.guillermoaledo.bookshelf.library.LibraryEntry;
import com.guillermoaledo.bookshelf.library.ReadingStatus;

public record LibraryBookResponse(
		UUID id,
		UUID bookId,
		String title,
		List<String> authors,
		String isbn,
		String description,
		String coverUrl,
		Integer publishedYear,
		Integer pageCount,
		ReadingStatus status,
		int currentPage,
		Instant addedAt) {

	public static LibraryBookResponse from(LibraryEntry entry) {
		var book = entry.getBook();
		return new LibraryBookResponse(entry.getId(), book.getId(), book.getTitle(), book.getAuthors(),
				book.getIsbn(), book.getDescription(), book.getCoverUrl(), book.getPublishedYear(),
				book.getPageCount(), entry.getStatus(), entry.getCurrentPage(), entry.getAddedAt());
	}
}

