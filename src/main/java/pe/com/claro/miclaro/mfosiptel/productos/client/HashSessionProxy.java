package pe.com.claro.miclaro.mfosiptel.productos.client;

import org.springframework.http.HttpHeaders;

import pe.com.claro.miclaro.mfosiptel.productos.client.dto.ConsultaRedisResponse;
import pe.com.claro.miclaro.mfosiptel.productos.exception.BaseException;
import pe.com.claro.miclaro.mfosiptel.productos.model.RequestRedis;
import pe.com.claro.miclaro.mfosiptel.productos.model.ResponseRedis;

public interface HashSessionProxy {

  public ConsultaRedisResponse obtenerRedis(HttpHeaders httpHeaders, String codigoTransaccion) throws BaseException;

  public ResponseRedis adicionarProducto(String idTransaccion,RequestRedis requestRedis) throws BaseException;
}
