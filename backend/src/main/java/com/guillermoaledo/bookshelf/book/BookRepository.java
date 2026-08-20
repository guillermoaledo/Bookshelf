package com.guillermoaledo.bookshelf.book;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, UUID> {

	boolean existsByIsbnIgnoreCase(String isbn);
}

