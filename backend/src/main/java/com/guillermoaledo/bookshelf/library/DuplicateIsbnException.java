package com.guillermoaledo.bookshelf.library;

public class DuplicateIsbnException extends RuntimeException {

	public DuplicateIsbnException(String isbn) {
		super("A book with ISBN " + isbn + " is already in the library");
	}
}

