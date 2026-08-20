package com.guillermoaledo.bookshelf.library;

import java.time.Year;
import java.util.List;
import java.util.Locale;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.guillermoaledo.bookshelf.book.Book;
import com.guillermoaledo.bookshelf.book.BookRepository;
import com.guillermoaledo.bookshelf.library.dto.CreateLibraryBookRequest;
import com.guillermoaledo.bookshelf.library.dto.LibraryBookResponse;

@Service
public class LibraryService {

	private final BookRepository bookRepository;
	private final LibraryEntryRepository libraryEntryRepository;

	public LibraryService(BookRepository bookRepository, LibraryEntryRepository libraryEntryRepository) {
		this.bookRepository = bookRepository;
		this.libraryEntryRepository = libraryEntryRepository;
	}

	@Transactional(readOnly = true)
	public List<LibraryBookResponse> getLibrary() {
		return libraryEntryRepository.findAllByOrderByAddedAtDesc().stream()
				.map(LibraryBookResponse::from)
				.toList();
	}

	@Transactional
	public LibraryBookResponse addBook(CreateLibraryBookRequest request) {
		String isbn = normalizeIsbn(normalizeNullable(request.isbn()));
		if (isbn != null && bookRepository.existsByIsbnIgnoreCase(isbn)) {
			throw new DuplicateIsbnException(isbn);
		}
		if (request.publishedYear() != null && request.publishedYear() > Year.now().getValue()) {
			throw new InvalidPublishedYearException(request.publishedYear());
		}

		List<String> authors = request.authors().stream().map(String::trim).distinct().toList();
		Book book = new Book(request.title().trim(), authors, isbn,
				normalizeNullable(request.description()), normalizeNullable(request.coverUrl()),
				request.publishedYear(), request.pageCount());
		bookRepository.save(book);

		LibraryEntry entry = libraryEntryRepository.save(new LibraryEntry(book));
		return LibraryBookResponse.from(entry);
	}

	private static String normalizeIsbn(String isbn) {
		return isbn == null ? null : isbn.replaceAll("[- ]", "").toUpperCase(Locale.ROOT);
	}

	private static String normalizeNullable(String value) {
		if (value == null || value.isBlank()) return null;
		return value.trim();
	}
}
