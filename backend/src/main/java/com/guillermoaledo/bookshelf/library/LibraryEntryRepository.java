package com.guillermoaledo.bookshelf.library;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface LibraryEntryRepository extends JpaRepository<LibraryEntry, UUID> {
	List<LibraryEntry> findAllByOrderByAddedAtDesc();
}
