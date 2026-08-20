package com.guillermoaledo.bookshelf.library.dto;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record CreateLibraryBookRequest(
		@NotBlank @Size(max = 200) String title,
		@NotEmpty @Size(max = 10) List<@NotBlank @Size(max = 150) String> authors,
		@Pattern(regexp = "^(?:[0-9Xx][- ]*){10,13}$", message = "must be a valid ISBN-10 or ISBN-13") String isbn,
		@Size(max = 5000) String description,
		@Size(max = 500) String coverUrl,
		Integer publishedYear,
		@Positive Integer pageCount) {
}

