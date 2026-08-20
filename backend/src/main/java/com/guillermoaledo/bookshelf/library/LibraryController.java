package com.guillermoaledo.bookshelf.library;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.guillermoaledo.bookshelf.library.dto.CreateLibraryBookRequest;
import com.guillermoaledo.bookshelf.library.dto.LibraryBookResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/library")
public class LibraryController {

	private final LibraryService libraryService;

	public LibraryController(LibraryService libraryService) {
		this.libraryService = libraryService;
	}

	@GetMapping
	public List<LibraryBookResponse> getLibrary() {
		return libraryService.getLibrary();
	}

	@PostMapping
	public ResponseEntity<LibraryBookResponse> addBook(@Valid @RequestBody CreateLibraryBookRequest request) {
		LibraryBookResponse response = libraryService.addBook(request);
		return ResponseEntity.created(URI.create("/api/library/" + response.id())).body(response);
	}
}
