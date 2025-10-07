package pe.com.claro.miclaro.mfosiptel.productos.client;

import org.springframework.http.HttpHeaders;

import pe.com.claro.miclaro.mfosiptel.productos.client.dto.GeneraTokenProxyResponse;
import pe.com.claro.miclaro.mfosiptel.productos.client.dto.RemueveTokenProxyRequest;
import pe.com.claro.miclaro.mfosiptel.productos.client.dto.RemueveTokenProxyResponse;
import pe.com.claro.miclaro.mfosiptel.productos.exception.BaseException;

public interface OsiptelTokenProxy {
  public GeneraTokenProxyResponse generaToken(HttpHeaders httpHeaders) throws BaseException;

  public RemueveTokenProxyResponse remueveToken(HttpHeaders httpHeaders, RemueveTokenProxyRequest remueveTokenProxyRequest, String idTransaccion) throws BaseException;
}
