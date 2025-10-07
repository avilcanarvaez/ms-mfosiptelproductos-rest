package pe.com.claro.miclaro.mfosiptel.productos.util;

import java.io.Serializable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.google.gson.Gson;

import pe.com.claro.miclaro.mfosiptel.canonical.Body;
import pe.com.claro.miclaro.mfosiptel.canonical.Header;
import pe.com.claro.miclaro.mfosiptel.canonical.HeaderRequest;
import pe.com.claro.miclaro.mfosiptel.canonical.MessageRequest;
import pe.com.claro.miclaro.mfosiptel.canonical.Sucursal;
import pe.com.claro.miclaro.mfosiptel.productos.cfg.ProxyProperties;
import pe.com.claro.miclaro.mfosiptel.productos.model.AuditResponseType;
import pe.com.claro.miclaro.mfosiptel.productos.model.Producto;
import pe.com.claro.miclaro.mfosiptel.productos.model.ProductosResponse;
import pe.com.claro.miclaro.mfosiptel.productos.model.QuintoProxyRequest;
import pe.com.claro.miclaro.mfosiptel.productos.model.QuintoProxyResponse;

@Component
public class Utilitarios implements Serializable{

  private static final Logger logger = LoggerFactory.getLogger(Utilitarios.class);

  private static final long serialVersionUID = 1L;

  private Utilitarios() {
  }

  public static ProductosResponse buildResponseProxy5(QuintoProxyResponse response, ProxyProperties proxyProperties,
                                                      AuditResponseType auditResponseType, String transaccionNegocio) {
    ProductosResponse responseConst = new ProductosResponse();
    List<Producto> lp = new ArrayList<>();

    for (Sucursal s : response.getMessageResponse().getBody().getSucursales()) {
      Producto p = createProductoFromSucursal(s);
      if (isProductoAdded(s, proxyProperties, transaccionNegocio)) {
        if (transaccionNegocio.equals(Constantes.ID_TRANSACCION_NEGOCIO_SUSPENSION)) {
          p.setDireccion(s.getDireccion());
        }
        lp.add(p);
      }
    }

    responseConst.setProductos(lp);
    responseConst.setAuditResponse(auditResponseType);
    return responseConst;
  }

  private static Producto createProductoFromSucursal(Sucursal s) {
    Producto p = new Producto();
    p.setTipoServicio(s.getTipo());
    p.setNumeroLinea(s.getTelefono());
    p.setCargoMensual(s.getCargoFijo());
    p.setIdPublicoContrato(s.getCodId());
    p.setIdPublicoCliente(s.getCustomerId());
    p.setIdCicloFact(s.getCicloFacturacion());
    p.setTecnologia(s.getCategoria());
    p.setTecnologiaServicio(s.getTecnologiaServicio());
    p.setFlagMigracion(s.getPlataforma().equals(Constantes.CODIGO_PLATAFORMA_MIGRACION_TO_BE) ? Constantes.UNO : Constantes.STRING_CERO);
    p.setNombrePaquete(s.getIdCategoria().equals(Constantes.CODIGO_ID_TECNOLOGIA_MOVIL) ? s.getTipo() : s.getNombrePaquete());
    p.setNombreComercial(s.getNombrePlan());
    p.setTipoCliente(cambioTipoCliente(s.getTipoCliente()));
    p.setIdPrivadoCustomer(s.getCustomerIdPrivado());
    p.setAlias(s.getAlias());
    return p;
  }

  private static boolean isProductoAdded(Sucursal s, ProxyProperties proxyProperties, String transaccionNegocio) {
    if (isPostpagoValid(s, proxyProperties)) {
      return true;
    }
    if (isPrepagoValid(s, proxyProperties)) {
      return true;
    }
    return isFijaValid(s, proxyProperties, transaccionNegocio);
  }

  private static boolean isPostpagoValid(Sucursal s, ProxyProperties proxyProperties) {
    if (!proxyProperties.flagPostpagoAct.equals(Constantes.FLAG_ACTIVO)) {
      return false;
    }
    String[] a = proxyProperties.flagPostpagoTecn.split(Constantes.COMA);
    return proxyProperties.flagPostpagoServ.equals(s.getIdTipo()) && Boolean.TRUE.equals(check(a, s.getIdCategoria()))
      && Boolean.TRUE.equals(validatorSucursal(proxyProperties.tipoClienteMasivo, s, Constantes.MASIVO));
  }

  private static boolean isPrepagoValid(Sucursal s, ProxyProperties proxyProperties) {
    if (!proxyProperties.flagPrepagoAct.equals(Constantes.FLAG_ACTIVO)) {
      return false;
    }
    String[] a = proxyProperties.flagPrepagoTecn.split(Constantes.COMA);
    return proxyProperties.flagPrepagoServ.equals(s.getIdTipo()) && Boolean.TRUE.equals(check(a, s.getIdCategoria()))
      && Boolean.TRUE.equals(validatorSucursal(proxyProperties.tipoClienteMasivo, s, Constantes.MASIVO));
  }

  private static boolean isFijaValid(Sucursal s, ProxyProperties proxyProperties, String transaccionNegocio) {
    if (transaccionNegocio.equals(Constantes.ID_TRANSACCION_NEGOCIO_SUSPENSION)
      || proxyProperties.flagFijaAct.equals(Constantes.FLAG_ACTIVO)) {
      String[] a = proxyProperties.flagFijaTecn.split(Constantes.COMA);
      if (proxyProperties.flagFijaServ.equals(s.getIdTipo()) && Boolean.TRUE.equals(check(a, s.getIdCategoria()))) {
        if (Boolean.TRUE.equals(validatorSucursal(proxyProperties.tipoClienteMasivo, s, Constantes.MASIVO))
          && Boolean.TRUE.equals(validatorFamily(s.getTecnologiaServicio()))) {
          return true;
        }
      }
    }
    return false;
  }

  public static QuintoProxyRequest requestObtenerListaLineas (ProxyProperties properties, Map<String, String> jsonPayloadMap) {
    QuintoProxyRequest buildRequest = new QuintoProxyRequest();
    MessageRequest messageRequest = new MessageRequest();
    logger.info("Creando HeaderRequest...");
    Header headerProxy = new Header();
    HeaderRequest headerRequestProxy = new HeaderRequest();
    headerRequestProxy.setCountry(properties.getWsHeadersBodyCountry());
    headerRequestProxy.setLanguage(properties.getWsHeadersBodyLanguage());
    headerRequestProxy.setConsumer(properties.getWsHeadersBodyConsumer());
    headerRequestProxy.setSystem(properties.getWsHeadersBodySystem());
    headerRequestProxy.setModulo(properties.getWsHeadersBodyModulo());
    headerRequestProxy.setPid(properties.getWsHeadersBodyPid());
    headerRequestProxy.setUserId(properties.getWsHeadersBodyUserId());
    headerRequestProxy.setDispositivo(properties.getWsHeadersBodyDispositivo());
    headerRequestProxy.setWsIp(properties.getWsHeadersBodyWsIp());
    headerRequestProxy.setOperation(properties.getWsHeadersBodyOperation());
    headerRequestProxy.setTimestamp(parseDateFormat(properties.getWsHeadersBodyTimestamp()));
    headerRequestProxy.setMsgType(properties.getWsHeadersBodyMsgType());
    headerProxy.setHeaderRequest(headerRequestProxy);
    logger.info("HeaderRequest creado");
    logger.info(Constantes.SEPARADOR);
    logger.info("Creando Body...");
    Body bodyProxy = new Body();
//		validacion de tipo de documento - el servicio esperar un tipo de documento de 
//		longitud 3 -- "002"
    String tipoDoc = jsonPayloadMap.get(Constantes.JWT_TIPO_DOC);
    if(tipoDoc.length()==1) {
      tipoDoc="00"+tipoDoc;
    }
    bodyProxy.setNumeroDocumento(jsonPayloadMap.get(Constantes.JWT_NUM_DOC));
    bodyProxy.setTipoDocumento(tipoDoc);
    logger.info("Body creado");
    messageRequest.setHeader(headerProxy);
    messageRequest.setBody(bodyProxy);
    logger.info("MessageRequest creado");
    buildRequest.setMessageRequest(messageRequest);
    logger.info("Request creado");
    Gson gson = new Gson();
    logger.info(gson.toJson(buildRequest));
    return buildRequest;
  }

  public static String parseDateFormat(String dateformat) {
    DateFormat sdf = new SimpleDateFormat(dateformat);
    sdf.setTimeZone(TimeZone.getTimeZone(Constantes.TIME_ZONE_LIMA));
    return sdf.format(new Date());
  }

  public static HttpHeaders cargarHeadersApimListarLineas(String tokenApiM, ProxyProperties proxyProperties,
                                                          String idTransaccion) {

    HttpHeaders headers = new HttpHeaders();
    headers.add(Constantes.HEADER_ACCESS_TOKEN, tokenApiM);
    headers.add(Constantes.HEADER_ID_TRANSACCION, idTransaccion);
    headers.add(Constantes.HEADER_ACCEPT, proxyProperties.getWsHeadersApimAccept());
    headers.add(Constantes.HEADER_USER_ID, proxyProperties.getWsHeadersApimUserId());
    headers.add(Constantes.HEADER_TIMESTAMP, (parseDateFormat(proxyProperties.getWsHeadersApimTimestamp())+".000Z"));
    headers.setContentType(MediaType.APPLICATION_JSON);
    return headers;
  }

  public static void registroLogRequestInterno(HttpHeaders headers, Object body, String msjTransaccion) {
    Gson gson = new Gson();
    String cuerpo = gson.toJson(body);

    logger.info(Constantes.LOG_REQUEST_HEADER, msjTransaccion, headers);
    logger.info(Constantes.LOG_REQUEST_BODY, msjTransaccion, cuerpo);
  }

  public static void registroLogResponseInterno(ResponseEntity<String> responseEntity, String msjTransaccion2) {

    Gson gson = new Gson();
    String header = gson.toJson(responseEntity.getHeaders());
    String body = responseEntity.getBody();
    String status = gson.toJson(responseEntity.getStatusCode());

    logger.info(Constantes.LOG_DATOS_STATUS, msjTransaccion2, status);
    logger.info(Constantes.LOG_DATOS_HEADER, msjTransaccion2, header);
    logger.info(Constantes.LOG_DATOS_BODY, msjTransaccion2, body);
  }

  public static Boolean check(String[] arr, String toCheckValue)
  {
    for (String element : arr) {
      if (element.equalsIgnoreCase(toCheckValue)) {
        return true;
      }
    }
    return false;
  }

  public static Boolean validatorSucursal (String flgactivo, Sucursal obj, String condicion) {
    return flgactivo.equals(Constantes.UNO) && obj.getTipoCliente().equalsIgnoreCase(condicion);
  }

  public static String cambioTipoCliente (String tipoCLiente) {
    if(tipoCLiente.equalsIgnoreCase(Constantes.MASIVO)) {
      return Constantes.EQUIVALENCIA_CONSUMER;
    }
    return tipoCLiente;
  }

  public static Boolean validatorFamily(String tecnologiaServicio) {
    return tecnologiaServicio.equals(Constantes.SUSP_FAMILIA_1)
      || tecnologiaServicio.equals(Constantes.SUSP_FAMILIA_2);
  }

}
