package pe.com.claro.miclaro.mfosiptel.productos.util.exception;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;

import pe.com.claro.miclaro.mfosiptel.productos.exception.BaseException;

@ExtendWith(MockitoExtension.class)
class BaseExceptionTest {
	@InjectMocks
	private BaseException baseException;

	@BeforeEach
	void init() {
		baseException = new BaseException("TL001", "Error Server", HttpStatus.OK);
	}

	@Test
	void getCode() {
		Assertions.assertEquals("TL001", baseException.getCode());
	}

	@Test
	void getStatus() {
		Assertions.assertEquals(HttpStatus.OK, baseException.getStatus());
	}
}