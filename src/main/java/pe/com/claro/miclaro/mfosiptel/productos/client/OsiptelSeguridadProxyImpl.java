package pe.com.claro.miclaro.mfosiptel.productos.client;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import pe.com.claro.miclaro.mfosiptel.productos.cfg.ApplicationProperties;
import pe.com.claro.miclaro.mfosiptel.productos.cfg.ProxyProperties;
import pe.com.claro.miclaro.mfosiptel.productos.client.dto.ObtenerPayloadProxyResponse;
import pe.com.claro.miclaro.mfosiptel.productos.exception.BaseException;
import pe.com.claro.miclaro.mfosiptel.productos.util.Constantes;
import pe.com.claro.miclaro.mfosiptel.productos.util.LogConstants;
import pe.com.claro.miclaro.mfosiptel.productos.util.Utils;

@Component
public class OsiptelSeguridadProxyImpl implements OsiptelSeguridadProxy {

  private static final Logger logger = LoggerFactory.getLogger(OsiptelSeguridadProxyImpl.class);

  @Autowired
  private ProxyProperties proxyProperties;

  @Autowired
  private ApplicationProperties applicationProperties;

  @Override
  public ObtenerPayloadProxyResponse obtenerPayload(HttpHeaders httpHeaders) throws BaseException {
    long tiempoInicio = System.currentTimeMillis();
    String nombreWS = proxyProperties.getWsProxyCuatroNombre();
    String metodo = proxyProperties.getWsProxyCuatroMetodoObtenerPayloadNombre();
    String msjTransaccion = "[".concat(metodo).concat("] ");
    ObtenerPayloadProxyResponse proxyResponse = new ObtenerPayloadProxyResponse();
    try {
      String urlServicio = proxyProperties.getWsProxyCuatroMetodoObtenerPayloadUrl();
      logger.info(Constantes.LOG_INICIO_METODO, msjTransaccion, metodo);
      logger.info(Constantes.LOG_URL, msjTransaccion, urlServicio);
      HttpHeaders headers = new HttpHeaders();
      headers.set(Constantes.JWT_TOKEN, httpHeaders.get(Constantes.JWT_TOKEN).get(0));
      Gson gson = new GsonBuilder().create();
      HttpEntity<String> entity = new HttpEntity<>(null, headers);
      Utils.registroLogRequestInterno(headers, null, msjTransaccion);
      logger.info(Constantes.LOG_TIEMPOS_CONEXION, msjTransaccion,
        proxyProperties.getWsProxyCuatroMetodoObtenerPayloadTimeoutConnection());
      logger.info(Constantes.LOG_TIEMPOS_EJECUCION, msjTransaccion,
        proxyProperties.getWsProxyCuatroMetodoObtenerPayloadTimoutRequest());
      RestTemplate restTemplate = new RestTemplate();
      ResponseEntity<String> responseEntity = restTemplate.exchange(urlServicio, HttpMethod.GET, entity,
        String.class);
      Utils.registroLogResponseInterno(responseEntity, msjTransaccion);
      proxyResponse = gson.fromJson(responseEntity.getBody(), ObtenerPayloadProxyResponse.class);

    } catch (HttpServerErrorException ce) {
      logger.warn(LogConstants.LOG_ERROR_SERVER_PAYLOAD, msjTransaccion, ce.getMessage(), ce);
      throw new BaseException(applicationProperties.fallasCodigoIdt2, applicationProperties.fallasMensajeIdt2
        .replace(Constantes.LOG_CHAR_INSUMO, nombreWS).replace(Constantes.LOG_CHAR_CAUSA, ce.getMessage()), ce.getStatusCode());
    } catch (HttpClientErrorException ce) {
      logger.warn(LogConstants.LOG_ERROR_CLIENT_PAYLOAD, msjTransaccion, ce.getMessage(), ce);
      throw new BaseException(applicationProperties.fallasCodigoIdt2, applicationProperties.fallasMensajeIdt2
        .replace(Constantes.LOG_CHAR_INSUMO, nombreWS).replace(Constantes.LOG_CHAR_CAUSA, ce.getMessage()), ce.getStatusCode());
    } catch (ResourceAccessException rae) {
      logger.warn(LogConstants.LOG_ERROR_RESOURCE_PAYLOAD, msjTransaccion, rae.getMessage(), rae);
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
