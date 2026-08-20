package com.guillermoaledo.bookshelf.common.health;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class HealthControllerTests {

	@Test
	void shouldReportThatTheApplicationIsUp() {
		HealthResponse response = new HealthController().health();

		assertThat(response.status()).isEqualTo("UP");
		assertThat(response.application()).isEqualTo("bookshelf-api");
	}
}

