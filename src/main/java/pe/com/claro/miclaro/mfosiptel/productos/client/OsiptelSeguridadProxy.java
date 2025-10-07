package pe.com.claro.miclaro.mfosiptel.productos.client;

import org.springframework.http.HttpHeaders;

import pe.com.claro.miclaro.mfosiptel.productos.client.dto.ObtenerPayloadProxyResponse;
import pe.com.claro.miclaro.mfosiptel.productos.exception.BaseException;

public interface OsiptelSeguridadProxy {
  public ObtenerPayloadProxyResponse obtenerPayload(HttpHeaders httpHeaders) throws BaseException;
}
