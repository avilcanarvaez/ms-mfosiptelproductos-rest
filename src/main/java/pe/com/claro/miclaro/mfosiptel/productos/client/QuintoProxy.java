package pe.com.claro.miclaro.mfosiptel.productos.client;

import org.springframework.http.HttpHeaders;

import pe.com.claro.miclaro.mfosiptel.productos.exception.BaseException;
import pe.com.claro.miclaro.mfosiptel.productos.model.QuintoProxyRequest;
import pe.com.claro.miclaro.mfosiptel.productos.model.QuintoProxyResponse;

public interface QuintoProxy {

  public QuintoProxyResponse obtenerLineasByDni(HttpHeaders headers,
                                                QuintoProxyRequest request) throws BaseException;

}
