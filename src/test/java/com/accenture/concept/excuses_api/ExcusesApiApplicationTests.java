package com.accenture.concept.excuses_api;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@DisplayName("ExcusesApiApplication - Tests")
class ExcusesApiApplicationTests {

	@Test
	@DisplayName("Debe cargar el contexto de la aplicación correctamente")
	void contextLoads() {
		assertNotNull(ExcusesApiApplication.class, "La clase principal no debería ser nula");
	}

	@Test
	@DisplayName("Debe iniciar la aplicación sin errores")
	void applicationStartsSuccessfully() {
		assertDoesNotThrow(() -> ExcusesApiApplication.main(new String[]{}));
	}

}
