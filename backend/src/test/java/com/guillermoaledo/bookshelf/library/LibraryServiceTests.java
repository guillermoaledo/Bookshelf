package com.guillermoaledo.bookshelf.library;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.Year;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import com.guillermoaledo.bookshelf.book.Book;
import com.guillermoaledo.bookshelf.book.BookRepository;
import com.guillermoaledo.bookshelf.library.dto.CreateLibraryBookRequest;

class LibraryServiceTests {

	private BookRepository bookRepository;
	private LibraryEntryRepository libraryEntryRepository;
	private LibraryService service;

	@BeforeEach
	void setUp() {
		bookRepository = Mockito.mock(BookRepository.class);
		libraryEntryRepository = Mockito.mock(LibraryEntryRepository.class);
		when(bookRepository.save(any(Book.class))).thenAnswer(invocation -> invocation.getArgument(0));
		when(libraryEntryRepository.save(any(LibraryEntry.class))).thenAnswer(invocation -> invocation.getArgument(0));
		service = new LibraryService(bookRepository, libraryEntryRepository);
	}

	@Test
	void shouldAddAManualBookAsWantToRead() {
		var request = new CreateLibraryBookRequest("  Dune  ", List.of("Frank Herbert"), "978-0-441-17271-9",
				"Science fiction", null, 1965, 688);

		var response = service.addBook(request);

		assertThat(response.title()).isEqualTo("Dune");
		assertThat(response.isbn()).isEqualTo("9780441172719");
		assertThat(response.status()).isEqualTo(ReadingStatus.WANT_TO_READ);
		assertThat(response.currentPage()).isZero();
		assertThat(response.id()).isNotNull();
		verify(bookRepository).save(any(Book.class));
		verify(libraryEntryRepository).save(any(LibraryEntry.class));
	}

	@Test
	void shouldListLibraryBooksInRepositoryOrder() {
		var dune = new LibraryEntry(new Book("Dune", List.of("Frank Herbert"), "9780441172719",
				null, null, 1965, 688));
		var foundation = new LibraryEntry(new Book("Foundation", List.of("Isaac Asimov"), null,
				null, null, 1951, 255));
		when(libraryEntryRepository.findAllByOrderByAddedAtDesc()).thenReturn(List.of(foundation, dune));

		var response = service.getLibrary();

		assertThat(response).extracting(item -> item.title())
				.containsExactly("Foundation", "Dune");
		assertThat(response).allSatisfy(item -> assertThat(item.status()).isEqualTo(ReadingStatus.WANT_TO_READ));
	}

	@Test
	void shouldRejectAnExistingIsbn() {
		when(bookRepository.existsByIsbnIgnoreCase("9780441172719")).thenReturn(true);
		var request = new CreateLibraryBookRequest("Dune", List.of("Frank Herbert"), "9780441172719",
				null, null, 1965, 688);

		assertThatThrownBy(() -> service.addBook(request)).isInstanceOf(DuplicateIsbnException.class);
	}

	@Test
	void shouldRejectAFuturePublicationYear() {
		var request = new CreateLibraryBookRequest("Future book", List.of("An author"), null,
				null, null, Year.now().getValue() + 1, 100);

		assertThatThrownBy(() -> service.addBook(request)).isInstanceOf(InvalidPublishedYearException.class);
	}
}
