package pe.com.claro.miclaro.mfosiptel.productos.service;

import org.springframework.http.HttpHeaders;

import com.fasterxml.jackson.core.JsonProcessingException;

import pe.com.claro.miclaro.mfosiptel.productos.exception.BaseException;
import pe.com.claro.miclaro.mfosiptel.productos.model.ProductosRequest;
import pe.com.claro.miclaro.mfosiptel.productos.model.ProductosResponse;

public interface ProductosService {

	public ProductosResponse obtenerProductos(HttpHeaders httpHeaders) throws BaseException, JsonProcessingException;
  
}