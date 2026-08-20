package com.guillermoaledo.bookshelf.library;

public class InvalidPublishedYearException extends RuntimeException {

	public InvalidPublishedYearException(int year) {
		super("Published year cannot be later than the current year: " + year);
	}
}

