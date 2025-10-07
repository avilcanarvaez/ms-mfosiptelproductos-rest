package pe.com.claro.miclaro.mfosiptel.productos.controller;

import com.fasterxml.jackson.core.JsonProcessingException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pe.com.claro.miclaro.mfosiptel.productos.exception.BaseException;
import pe.com.claro.miclaro.mfosiptel.productos.model.ProductosResponse;
import pe.com.claro.miclaro.mfosiptel.productos.service.ProductosService;

@RestController
@RequestMapping("/productos")
public class ProductosController {

	@Autowired
	private ProductosService productosService;

	@PostMapping(value = "/consultar", produces = "application/json; charset=UTF-8")
	public ResponseEntity<ProductosResponse> consultarProductos(@RequestHeader HttpHeaders httpHeaders)
			throws JsonProcessingException, BaseException {

		ProductosResponse productosResponse = productosService.obtenerProductos(httpHeaders);
		return new ResponseEntity<>(productosResponse, HttpStatus.OK);

	}

}
