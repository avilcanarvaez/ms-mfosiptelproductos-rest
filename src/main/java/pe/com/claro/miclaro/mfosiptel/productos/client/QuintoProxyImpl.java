package pe.com.claro.miclaro.mfosiptel.productos.client;

import java.nio.charset.StandardCharsets;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;

import javax.net.ssl.SSLContext;

import org.apache.http.conn.ssl.NoopHostnameVerifier;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.ssl.SSLContextBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import pe.com.claro.miclaro.mfosiptel.productos.cfg.ApplicationProperties;
import pe.com.claro.miclaro.mfosiptel.productos.cfg.ProxyProperties;
import pe.com.claro.miclaro.mfosiptel.productos.exception.BaseException;
import pe.com.claro.miclaro.mfosiptel.productos.model.QuintoProxyRequest;
import pe.com.claro.miclaro.mfosiptel.productos.model.QuintoProxyResponse;
import pe.com.claro.miclaro.mfosiptel.productos.util.Constantes;
import pe.com.claro.miclaro.mfosiptel.productos.util.LogConstants;
import pe.com.claro.miclaro.mfosiptel.productos.util.Utilitarios;

@Component
public class QuintoProxyImpl implements QuintoProxy {

  private static final Logger logger = LoggerFactory.getLogger(QuintoProxyImpl.class);

  @Autowired
  private ProxyProperties proxyProperties;

  @Autowired
  private ApplicationProperties applicationProperties;

  @Autowired
  private RestTemplateBuilder restTemplateBuilder;

  @Override
  public QuintoProxyResponse obtenerLineasByDni(HttpHeaders headers, QuintoProxyRequest request)
    throws BaseException {

    long tiempoInicio = System.currentTimeMillis();
    String nombreWS = proxyProperties.getWsProxyQuintoMetodoNombre();
    String metodo = proxyProperties.getWsProxyQuintoMetodoNombre();
    String msjTransaccion = "[".concat(metodo).concat("] ");
    QuintoProxyResponse responseListarLineas = new QuintoProxyResponse();

    try {
      String url = proxyProperties.getWsProxyQuintoMetodoUrl();

      logger.info(Constantes.LOG_INICIO_METODO, msjTransaccion, metodo);
      logger.info(Constantes.LOG_URL, msjTransaccion, url);

      Gson gson = new GsonBuilder().create();
      HttpEntity<String> entity = new HttpEntity<>(gson.toJson(request), headers);
      Utilitarios.registroLogRequestInterno(headers, request, msjTransaccion);
      logger.info(Constantes.LOG_TIEMPOS_CONEXION, msjTransaccion,
        proxyProperties.getWsProxyQuintoMetodoTimeoutConnection());
      logger.info(Constantes.LOG_TIEMPOS_EJECUCION, msjTransaccion,
        proxyProperties.getWsProxyQuintoMetodoTimeoutRequest());
      ResponseEntity<String> responseEntity = getRestTemplate(restTemplateBuilder).postForEntity(url, entity,
        String.class);
      Utilitarios.registroLogResponseInterno(responseEntity, msjTransaccion);
      responseListarLineas = gson.fromJson(responseEntity.getBody(), QuintoProxyResponse.class);

    } catch (HttpServerErrorException ce) {
      logger.warn(LogConstants.LOG_ERROR_SERVER_OBTENER, msjTransaccion, ce.getMessage(), ce);
      throw new BaseException(applicationProperties.fallasCodigoIdt2, applicationProperties.fallasMensajeIdt2
        .replace(Constantes.LOG_CHAR_INSUMO, nombreWS).replace(Constantes.LOG_CHAR_CAUSA, ce.getMessage()), ce.getStatusCode());
    } catch (HttpClientErrorException ce) {
      logger.warn(LogConstants.LOG_ERROR_CLIENT_OBTENER, msjTransaccion, ce.getMessage(), ce);
      throw new BaseException(applicationProperties.fallasCodigoIdt2, applicationProperties.fallasMensajeIdt2
        .replace(Constantes.LOG_CHAR_INSUMO, nombreWS).replace(Constantes.LOG_CHAR_CAUSA, ce.getMessage()), ce.getStatusCode());
    } catch (ResourceAccessException rae) {
      logger.warn(LogConstants.LOG_ERROR_RESOURCE_OBTENER, msjTransaccion, rae.getMessage(), rae);
      throw new BaseException(applicationProperties.fallasCodigoIdt1, applicationProperties.fallasMensajeIdt1
        .replace(Constantes.LOG_CHAR_INSUMO, nombreWS).replace(Constantes.LOG_CHAR_CAUSA, rae.getMessage()),
        HttpStatus.GATEWAY_TIMEOUT);
    } catch (Exception e) {
      String exceptionMessage = null != e.getMessage() ? "Null" : e.getMessage();
      logger.error(Constantes.LOG_ERROR_DESCRIPCION, msjTransaccion, e.getMessage(), e);
      throw new BaseException(applicationProperties.fallasCodigoIdt3,
        applicationProperties.fallasMensajeIdt3.replace(Constantes.LOG_CHAR_CAUSA, exceptionMessage), HttpStatus.INTERNAL_SERVER_ERROR);
    } finally {
      logger.info(Constantes.LOG_TIEMPOS_TOTAL_PROCESAMIENTO, msjTransaccion, nombreWS, metodo,
        System.currentTimeMillis() - tiempoInicio);
    }

    return responseListarLineas;
  }

  public RestTemplate getRestTemplate(RestTemplateBuilder restTemplateBuilder)
    throws KeyManagementException, NoSuchAlgorithmException, KeyStoreException {

    SSLContext sslContext = new SSLContextBuilder().loadTrustMaterial(null, (certificate, authType) -> true)
      .build();

    CloseableHttpClient httpClient = HttpClients.custom().setSSLHostnameVerifier(new NoopHostnameVerifier())
      .setSSLContext(sslContext).build();

    Integer connectTimeout = Integer.parseInt(proxyProperties.getWsProxyQuintoMetodoTimeoutConnection());
    Integer readTimeout = Integer.parseInt(proxyProperties.getWsProxyQuintoMetodoTimeoutRequest());

    HttpComponentsClientHttpRequestFactory rf = new HttpComponentsClientHttpRequestFactory();
    rf.setConnectTimeout(connectTimeout);
    rf.setReadTimeout(readTimeout);
    rf.setHttpClient(httpClient);

    return restTemplateBuilder.requestFactory(rf)
      .additionalMessageConverters(new StringHttpMessageConverter(StandardCharsets.UTF_8)).build();
  }

}
