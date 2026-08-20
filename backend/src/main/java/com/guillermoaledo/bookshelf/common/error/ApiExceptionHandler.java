package com.guillermoaledo.bookshelf.common.error;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.guillermoaledo.bookshelf.library.DuplicateIsbnException;
import com.guillermoaledo.bookshelf.library.InvalidPublishedYearException;

@RestControllerAdvice
public class ApiExceptionHandler {

	@ExceptionHandler(DuplicateIsbnException.class)
	ResponseEntity<ApiError> handleDuplicateIsbn(DuplicateIsbnException exception) {
		return error(HttpStatus.CONFLICT, "DUPLICATE_ISBN", exception.getMessage(), Map.of());
	}

	@ExceptionHandler(InvalidPublishedYearException.class)
	ResponseEntity<ApiError> handleInvalidYear(InvalidPublishedYearException exception) {
		return error(HttpStatus.BAD_REQUEST, "INVALID_PUBLISHED_YEAR", exception.getMessage(), Map.of());
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException exception) {
		Map<String, String> fields = new LinkedHashMap<>();
		exception.getBindingResult().getFieldErrors()
				.forEach(fieldError -> fields.putIfAbsent(fieldError.getField(), fieldError.getDefaultMessage()));
		return error(HttpStatus.BAD_REQUEST, "VALIDATION_ERROR", "The request contains invalid fields", fields);
	}

	private ResponseEntity<ApiError> error(HttpStatus status, String code, String message,
			Map<String, String> fieldErrors) {
		return ResponseEntity.status(status)
				.body(new ApiError(Instant.now(), status.value(), code, message, fieldErrors));
	}
}

