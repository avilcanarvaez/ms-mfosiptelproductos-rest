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
import pe.com.claro.miclaro.mfosiptel.productos.client.dto.GeneraTokenProxyResponse;
import pe.com.claro.miclaro.mfosiptel.productos.client.dto.RemueveTokenProxyRequest;
import pe.com.claro.miclaro.mfosiptel.productos.client.dto.RemueveTokenProxyResponse;
import pe.com.claro.miclaro.mfosiptel.productos.exception.BaseException;
import pe.com.claro.miclaro.mfosiptel.productos.util.Constantes;
import pe.com.claro.miclaro.mfosiptel.productos.util.LogConstants;
import pe.com.claro.miclaro.mfosiptel.productos.util.Utils;

@Component
public class OsiptelTokenProxyImpl implements OsiptelTokenProxy {

  private static final Logger logger = LoggerFactory.getLogger(OsiptelTokenProxyImpl.class);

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

    Integer connectTimeout = Integer.parseInt(proxyProperties.getWsProxyDosMetodoMetodoUnoTimeoutConnection());
    Integer readTimeout = Integer.parseInt(proxyProperties.getWsProxyDosMetodoMetodoUnoTimoutRequest());

    HttpComponentsClientHttpRequestFactory rf = new HttpComponentsClientHttpRequestFactory();
    rf.setConnectTimeout(connectTimeout);
    rf.setReadTimeout(readTimeout);
    rf.setHttpClient(httpClient);

    return restTemplateBuilder.requestFactory(rf)
      .additionalMessageConverters(new StringHttpMessageConverter(StandardCharsets.UTF_8)).build();
  }

  @Override
  public GeneraTokenProxyResponse generaToken(HttpHeaders httpHeaders) throws BaseException {
    long tiempoInicio = System.currentTimeMillis();
    String nombreWS = proxyProperties.getWsProxyDosNombre();
    String metodo = proxyProperties.getWsProxyDosMetodoMetodoUnoNombre();
    String msjTransaccion = "[".concat(metodo).concat("] ");
    GeneraTokenProxyResponse proxyResponse = new GeneraTokenProxyResponse();

    try {
      String urlServicio = proxyProperties.getWsProxyDosMetodoMetodoUnoUrl();

      logger.info(Constantes.LOG_INICIO_METODO, msjTransaccion, metodo);
      logger.info(Constantes.LOG_URL, msjTransaccion, urlServicio);

      HttpHeaders headers = new HttpHeaders();
      headers.set(Constantes.HEADER_ID_TRANSACCION, httpHeaders.get(Constantes.HEADER_ID_TRANSACCION).get(0));
      Gson gson = new GsonBuilder().serializeNulls().create();
      HttpEntity<String> entity = new HttpEntity<>(null, headers);
      Utils.registroLogRequestInterno(headers, null, msjTransaccion);
      logger.info(Constantes.LOG_TIEMPOS_CONEXION, msjTransaccion,
        proxyProperties.getWsProxyDosMetodoMetodoUnoTimeoutConnection());
      logger.info(Constantes.LOG_TIEMPOS_EJECUCION, msjTransaccion,
        proxyProperties.getWsProxyDosMetodoMetodoUnoTimoutRequest());
      RestTemplate restTemplate = new RestTemplate();
      ResponseEntity<String> responseEntity = restTemplate.exchange(urlServicio, HttpMethod.GET, entity, String.class);
      Utils.registroLogResponseInterno(responseEntity, msjTransaccion);
      proxyResponse = gson.fromJson(responseEntity.getBody(), GeneraTokenProxyResponse.class);

    } catch (HttpServerErrorException ce) {
      logger.warn(LogConstants.LOG_ERROR_SERVER_G_TOKEN, msjTransaccion, ce.getMessage(), ce);
      throw new BaseException(applicationProperties.fallasCodigoIdt2, applicationProperties.fallasMensajeIdt2
        .replace(Constantes.LOG_CHAR_INSUMO, nombreWS).replace(Constantes.LOG_CHAR_CAUSA, ce.getMessage()), ce.getStatusCode());
    } catch (HttpClientErrorException ce) {
      logger.warn(LogConstants.LOG_ERROR_CLIENT_G_TOKEN, msjTransaccion, ce.getMessage(), ce);
      throw new BaseException(applicationProperties.fallasCodigoIdt2, applicationProperties.fallasMensajeIdt2
        .replace(Constantes.LOG_CHAR_INSUMO, nombreWS).replace(Constantes.LOG_CHAR_CAUSA, ce.getMessage()), ce.getStatusCode());
    } catch (ResourceAccessException rae) {
      logger.warn(LogConstants.LOG_ERROR_RESOURCE_G_TOKEN, msjTransaccion, rae.getMessage(), rae);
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
    return proxyResponse;
  }

  @Override
  public RemueveTokenProxyResponse remueveToken(HttpHeaders httpHeaders, RemueveTokenProxyRequest remueveTokenProxyRequest, String codigoTransaccion) throws BaseException {
    long tiempoInicio = System.currentTimeMillis();
    String nombreWS = proxyProperties.getWsProxyDosNombre();
    String metodo = proxyProperties.getWsProxyDosMetodoMetodoDosNombre();
    String msjTransaccion = "[".concat(metodo).concat("] ");
    RemueveTokenProxyResponse proxyResponse = new RemueveTokenProxyResponse();

    try {
      String urlServicio = proxyProperties.getWsProxyDosMetodoMetodoDosUrl();

      logger.info(Constantes.LOG_INICIO_METODO, msjTransaccion, metodo);
      logger.info(Constantes.LOG_URL, msjTransaccion, urlServicio);

      HttpHeaders headers = new HttpHeaders();
      headers.set(Constantes.HEADER_ID_TRANSACCION, codigoTransaccion);
      headers.setContentType(MediaType.APPLICATION_JSON);
      Gson gson = new GsonBuilder().serializeNulls().create();

      HttpEntity<String> entity = new HttpEntity<>(gson.toJson(remueveTokenProxyRequest), headers);
      Utils.registroLogRequestInterno(headers, remueveTokenProxyRequest, msjTransaccion);

      logger.info(Constantes.LOG_TIEMPOS_CONEXION, msjTransaccion,
        proxyProperties.getWsProxyDosMetodoMetodoDosTimeoutConnection());
      logger.info(Constantes.LOG_TIEMPOS_EJECUCION, msjTransaccion,
        proxyProperties.getWsProxyDosMetodoMetodoDosTimoutRequest());

      ResponseEntity<String> responseEntity = getRestTemplate(restTemplateBuilder).postForEntity(urlServicio,
        entity, String.class);

      Utils.registroLogResponseInterno(responseEntity, msjTransaccion);

      proxyResponse = gson.fromJson(responseEntity.getBody(), RemueveTokenProxyResponse.class);

    } catch (HttpServerErrorException ce) {
      logger.warn(LogConstants.LOG_ERROR_SERVER_R_TOKEN, msjTransaccion, ce.getMessage(), ce);
      throw new BaseException(applicationProperties.fallasCodigoIdt2, applicationProperties.fallasMensajeIdt2
        .replace(Constantes.LOG_CHAR_INSUMO, nombreWS).replace(Constantes.LOG_CHAR_CAUSA, ce.getMessage()), ce.getStatusCode());
    } catch (HttpClientErrorException ce) {
      logger.warn(LogConstants.LOG_ERROR_CLIENT_R_TOKEN, msjTransaccion, ce.getMessage(), ce);
      throw new BaseException(applicationProperties.fallasCodigoIdt2, applicationProperties.fallasMensajeIdt2
        .replace(Constantes.LOG_CHAR_INSUMO, nombreWS).replace(Constantes.LOG_CHAR_CAUSA, ce.getMessage()), ce.getStatusCode());
    } catch (ResourceAccessException rae) {
      logger.warn(LogConstants.LOG_ERROR_RESOURCE_R_TOKEN, msjTransaccion, rae.getMessage(), rae);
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
    return proxyResponse;
  }
}
