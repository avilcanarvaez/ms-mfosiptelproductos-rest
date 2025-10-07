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
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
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
import pe.com.claro.miclaro.mfosiptel.productos.client.dto.ConsultaRedisResponse;
import pe.com.claro.miclaro.mfosiptel.productos.exception.BaseException;
import pe.com.claro.miclaro.mfosiptel.productos.model.RequestRedis;
import pe.com.claro.miclaro.mfosiptel.productos.model.ResponseRedis;
import pe.com.claro.miclaro.mfosiptel.productos.util.Constantes;
import pe.com.claro.miclaro.mfosiptel.productos.util.LogConstants;
import pe.com.claro.miclaro.mfosiptel.productos.util.Utils;

@Component
public class HashSessionProxyImp implements HashSessionProxy {

  private static final Logger logger = LoggerFactory.getLogger(HashSessionProxyImp.class);

  @Autowired
  private ProxyProperties proxyProperties;

  @Autowired
  private ApplicationProperties applicationProperties;

  @Autowired
  private RestTemplateBuilder restTemplateBuilder;

  public RestTemplate getRestTemplate(RestTemplateBuilder restTemplateBuilder)
    throws KeyManagementException, NoSuchAlgorithmException, KeyStoreException {

    SSLContext sslContext = new SSLContextBuilder().loadTrustMaterial(null, (certificate, authType) -> true)
      .build();

    CloseableHttpClient httpClient = HttpClients.custom().setSSLHostnameVerifier(new NoopHostnameVerifier())
      .setSSLContext(sslContext).build();
    Integer connectTimeout = Integer.parseInt(proxyProperties.getWsProxyTresMetodoMetodoUnoTimeoutConnection());
    Integer readTimeout = Integer.parseInt(proxyProperties.getWsProxyTresMetodoMetodoUnoTimoutRequest());

    HttpComponentsClientHttpRequestFactory rf = new HttpComponentsClientHttpRequestFactory();
    rf.setConnectTimeout(connectTimeout);
    rf.setReadTimeout(readTimeout);
    rf.setHttpClient(httpClient);

    return restTemplateBuilder.requestFactory(rf)
      .additionalMessageConverters(new StringHttpMessageConverter(StandardCharsets.UTF_8)).build();
  }

  @Override
  public ConsultaRedisResponse obtenerRedis(HttpHeaders httpHeaders, String codigoTransaccion) throws BaseException {
    long tiempoInicio = System.currentTimeMillis();
    String nombreWS = proxyProperties.getWsProxyTresNombre();
    String metodo = proxyProperties.getWsProxyTresMetodoMetodoDosNombre();
    String msjTransaccion = "[".concat(metodo).concat("] ");

    ConsultaRedisResponse response = new ConsultaRedisResponse();
    try {
      String uri = proxyProperties.getWsProxyTresMetodoMetodoDosUrl();
      String urlServicio = uri.replace(Constantes.REPLACE_ID_TRANSACCION, codigoTransaccion);

      logger.info(Constantes.LOG_INICIO_METODO, msjTransaccion, metodo);
      logger.info(Constantes.LOG_URL, msjTransaccion, urlServicio);

      HttpHeaders headers = new HttpHeaders();
      headers.set(Constantes.HEADER_ID_TRANSACCION, codigoTransaccion);

      HttpEntity<String> entity = new HttpEntity<>(null, headers);

      Utils.registroLogRequestInterno(headers, null, msjTransaccion);

      logger.info(Constantes.LOG_TIEMPOS_CONEXION, msjTransaccion,
        proxyProperties.getWsProxyTresMetodoMetodoDosTimeoutConnection());
      logger.info(Constantes.LOG_TIEMPOS_EJECUCION, msjTransaccion,
        proxyProperties.getWsProxyTresMetodoMetodoDosTimoutRequest());

      RestTemplate restTemplate = new RestTemplate();
      ResponseEntity<String> responseEntity = restTemplate.exchange(urlServicio, HttpMethod.GET, entity,
        String.class);
      Utils.registroLogResponseInterno(responseEntity, msjTransaccion);

      Gson gson = new GsonBuilder().serializeNulls().create();
      response = gson.fromJson(responseEntity.getBody(), ConsultaRedisResponse.class);

    } catch (HttpServerErrorException ce) {
      logger.warn(LogConstants.LOG_ERROR_SERVER_REDIS, msjTransaccion, ce.getMessage(), ce);
      throw new BaseException(applicationProperties.fallasCodigoIdt2, applicationProperties.fallasMensajeIdt2
        .replace(Constantes.LOG_CHAR_INSUMO, nombreWS).replace(Constantes.LOG_CHAR_CAUSA, ce.getMessage()),
        ce.getStatusCode());
    } catch (HttpClientErrorException ce) {
      logger.warn(LogConstants.LOG_ERROR_CLIENT_REDIS, msjTransaccion, ce.getMessage(), ce);
      throw new BaseException(applicationProperties.fallasCodigoIdt2, applicationProperties.fallasMensajeIdt2
        .replace(Constantes.LOG_CHAR_INSUMO, nombreWS).replace(Constantes.LOG_CHAR_CAUSA, ce.getMessage()), ce.getStatusCode());
    } catch (ResourceAccessException rae) {
      logger.warn(LogConstants.LOG_ERROR_RESOURCE_REDIS, msjTransaccion, rae.getMessage(), rae);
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

    return response;
  }

  @Override
  public ResponseRedis adicionarProducto(String idTransaccion, RequestRedis requestRedis) throws BaseException {
    long tiempoInicio = System.currentTimeMillis();
    String nombreWS = proxyProperties.getWsProxyTresNombre();
    String metodo = proxyProperties.getWsProxyTresMetodoMetodoUnoNombre();
    String msjTransaccion = "[".concat(metodo).concat("] ");
    ResponseRedis response = new ResponseRedis();
    try {
      String urlServicio = proxyProperties.getWsProxyTresMetodoMetodoUnoUrl() + idTransaccion;
      logger.info(Constantes.LOG_INICIO_METODO, msjTransaccion, metodo);
      logger.info(Constantes.LOG_URL, msjTransaccion, urlServicio);
      Gson gson = new GsonBuilder().serializeNulls().create();
      HttpHeaders headers = new HttpHeaders();
      headers.setContentType(MediaType.APPLICATION_JSON);
      HttpEntity<String> entity = new HttpEntity<>(gson.toJson(requestRedis), headers);
      Utils.registroLogRequestInterno(headers, requestRedis, msjTransaccion);
      logger.info(Constantes.LOG_TIEMPOS_CONEXION, msjTransaccion,
        proxyProperties.getWsProxyTresMetodoMetodoUnoTimeoutConnection());
      logger.info(Constantes.LOG_TIEMPOS_EJECUCION, msjTransaccion,
        proxyProperties.getWsProxyTresMetodoMetodoUnoTimoutRequest());
      ResponseEntity<String> responseEntity = getRestTemplate(restTemplateBuilder).postForEntity(urlServicio,
        entity, String.class);
      Utils.registroLogResponseInterno(responseEntity, msjTransaccion);
      response = gson.fromJson(responseEntity.getBody(), ResponseRedis.class);

    } catch (HttpServerErrorException ce) {
      logger.warn(LogConstants.LOG_ERROR_SERVER_ADICIONAR, msjTransaccion, ce.getMessage(), ce);
      throw new BaseException(applicationProperties.fallasCodigoIdt2, applicationProperties.fallasMensajeIdt2
        .replace(Constantes.LOG_CHAR_INSUMO, nombreWS).replace(Constantes.LOG_CHAR_CAUSA, ce.getMessage()), ce.getStatusCode());
    } catch (HttpClientErrorException ce) {
      logger.warn(LogConstants.LOG_ERROR_CLIENT_ADICIONAR, msjTransaccion, ce.getMessage(), ce);
      throw new BaseException(applicationProperties.fallasCodigoIdt2, applicationProperties.fallasMensajeIdt2
        .replace(Constantes.LOG_CHAR_INSUMO, nombreWS).replace(Constantes.LOG_CHAR_CAUSA, ce.getMessage()), ce.getStatusCode());
    } catch (ResourceAccessException rae) {
      logger.warn(LogConstants.LOG_ERROR_RESOURCE_ADICIONAR, msjTransaccion, rae.getMessage(), rae);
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
    return response;
  }

}
