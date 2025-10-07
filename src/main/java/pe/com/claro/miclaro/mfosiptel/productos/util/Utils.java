package pe.com.claro.miclaro.mfosiptel.productos.util;

import java.security.Key;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import java.util.TimeZone;

import javax.crypto.spec.SecretKeySpec;
import javax.xml.bind.DatatypeConverter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.google.gson.Gson;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import pe.com.claro.miclaro.mfosiptel.productos.cfg.ApplicationProperties;
import pe.com.claro.miclaro.mfosiptel.productos.cfg.ProxyProperties;
import pe.com.claro.miclaro.mfosiptel.productos.exception.BaseException;
import pe.com.claro.miclaro.mfosiptel.productos.model.AuditResponse;

@SuppressWarnings("squid:S1067")
@Component
public class Utils {

	private static String secretkey = "secretkey";
	private static final Logger logger = LoggerFactory.getLogger(Utils.class);

	private Utils() {
		super();
	}

	public boolean objetoEsVacio(Object objeto) {
		return objeto == Constantes.OBJECT_EMPTY;
	}

	public static Date getZonedDate() {
		return new Date();
	}

	public static boolean validaParametrosHeader(HttpHeaders httpHeaders) {
		boolean flagFaltanParametros;
		flagFaltanParametros = Utils.validarVacioObjecto(httpHeaders) || httpHeaders.size() == 0
				|| Utils.validarVacioObjecto(httpHeaders.get(Constantes.HEADER_ID_TRANSACCION))
				|| httpHeaders.get(Constantes.HEADER_ID_TRANSACCION).get(0).isEmpty()
				|| Utils.validarVacioObjecto(httpHeaders.get(Constantes.HEADER_TIMESTAMP))
				|| httpHeaders.get(Constantes.HEADER_TIMESTAMP).get(0).isEmpty()
				|| Utils.validarVacioObjecto(httpHeaders.get(Constantes.HEADER_AUTHORIZATION_API))
				|| httpHeaders.get(Constantes.HEADER_AUTHORIZATION_API).get(0).isEmpty();
		return flagFaltanParametros;
	}

	public static boolean validarVacioObjecto(Object objeto) {
		return objeto == Constantes.OBJECT_EMPTY;
	}

	public static String parseDateFormat(String dateformat) {
		DateFormat sdf = new SimpleDateFormat(dateformat);
		sdf.setTimeZone(TimeZone.getTimeZone(Constantes.TIME_ZONE_LIMA));
		return sdf.format(new Date());
	}

	public static AuditResponse registroAuditoriaResponse(Exception e, ApplicationProperties properties,
			HttpHeaders httpHeaders, String metodo, String servicio)
//          throws DBException
	{

		String exceptionMessage = e.getMessage() == null ? "Null" : e.getMessage();

		AuditResponse auditResponse = new AuditResponse();
		auditResponse.setFecha(Utils.parseDateFormat(Constantes.FORMAT_DATE_TIME_ZONE));

		if (e.getClass().getName().contains("BaseException")) {

			BaseException baseException = (BaseException) e;

			auditResponse.setCodigoRespuesta(baseException.getCode());
			auditResponse.setDescripcionRespuesta(baseException.getMessage().replace("$e", exceptionMessage));
			auditResponse.setStatus(baseException.getStatus());

//    } else if (e.getClass().getCanonicalName().toUpperCase().contains(Constants.RESPONSE_EXCEPTION_TIMEOUT)
//        || e.getClass().getCanonicalName().contains(Constants.RESPONSE_EXCEPTION_TIMEOUT2)) {
//
//      auditResponse.setCodigoRespuesta(properties.fallasCodigoIdt1);
//      auditResponse
//          .setDescripcionRespuesta(properties.fallasMensajeIdt1.replace("$bd", properties.getNombreBD()));
//      auditResponse.setStatus(HttpStatus.OK);

//    } else if (e instanceof DataAccessException) {
//
//      auditResponse.setCodigoRespuesta(properties.getEquiposCodigoIdf3());
//      auditResponse
//          .setDescripcionRespuesta(properties.getEquiposMensajeIdf3().replace("$bd", properties.getNombreBD()));
//      auditResponse.setStatus(HttpStatus.OK);

		} else {

			auditResponse.setCodigoRespuesta(properties.fallasCodigoIdt3);
			auditResponse.setDescripcionRespuesta(properties.fallasMensajeIdt3.replace("$e", exceptionMessage));
			auditResponse.setStatus(HttpStatus.INTERNAL_SERVER_ERROR);
		}

		auditResponse.setServicio(servicio);
		auditResponse.setMetodo(metodo);
		auditResponse.setIdTransaccion(httpHeaders.get(Constantes.HEADER_ID_TRANSACCION) == null ? ""
				: httpHeaders.get(Constantes.HEADER_ID_TRANSACCION).get(0));

		return auditResponse;
	}

	public static void registroLogResponseInterno(ResponseEntity<String> responseEntity, String msjTransaccion2) {

		Gson gson = new Gson();

		String header = gson.toJson(responseEntity.getHeaders());
		String body = gson.toJson(responseEntity.getBody());
		String status = gson.toJson(responseEntity.getStatusCode());

		logger.info(Constantes.LOG_DATOS_STATUS, msjTransaccion2, status);
		logger.info(Constantes.LOG_DATOS_HEADER, msjTransaccion2, header);
		logger.info(Constantes.LOG_DATOS_BODY, msjTransaccion2, gson.toJson(body));

	}

	public static HttpHeaders cargarCabeceraAPIMToken(String tokenApiM, String idTransaccion) {
		HttpHeaders headers = new HttpHeaders();
		headers.add(Constantes.HEADER_TIMESTAMP, "");
		headers.add(Constantes.HEADER_ID_TRANSACCION, idTransaccion);
		headers.add(Constantes.ACCESS_TOKEN, tokenApiM);
		headers.setContentType(MediaType.APPLICATION_JSON);
		return headers;
	}

	public static HttpHeaders cargarCabeceraAPIM(HttpHeaders httpHeaders) {
		HttpHeaders headers = new HttpHeaders();
		headers.add(Constantes.HEADER_TIMESTAMP, httpHeaders.get(Constantes.HEADER_TIMESTAMP).get(0));
		headers.add(Constantes.HEADER_ID_TRANSACCION, httpHeaders.get(Constantes.HEADER_ID_TRANSACCION).get(0));
		headers.add(Constantes.ACCESS_TOKEN, httpHeaders.get(Constantes.ACCESS_TOKEN).get(0));
		headers.setContentType(MediaType.APPLICATION_JSON);
		return headers;
	}

	public static HttpHeaders cargarHeaderProxy(HttpHeaders httpHeaders) {
		HttpHeaders headers = new HttpHeaders();
		headers.add(Constantes.HEADER_ACCESS_TOKEN, httpHeaders.get(Constantes.HEADER_ACCESS_TOKEN).get(0));
		headers.add(Constantes.HEADER_ID_APLICACION, httpHeaders.get(Constantes.HEADER_ID_APLICACION).get(0));
		headers.add(Constantes.HEADER_ID_TRANSACCION_ESB, httpHeaders.get(Constantes.HEADER_ID_TRANSACCION_ESB).get(0));
		headers.add(Constantes.HEADER_ID_TRANSACCION_NEGOCIO, httpHeaders.get(Constantes.HEADER_ID_TRANSACCION_NEGOCIO).get(0));
		headers.add(Constantes.HEADER_FECHA_INICIO, httpHeaders.get(Constantes.HEADER_FECHA_INICIO).get(0));
		headers.add(Constantes.HEADER_CANAL, httpHeaders.get(Constantes.HEADER_CANAL).get(0));
		headers.add(Constantes.HEADER_USUARIO_SESION, httpHeaders.get(Constantes.HEADER_USUARIO_SESION).get(0));
		headers.add(Constantes.HEADER_USUARIO_APLICACION, httpHeaders.get(Constantes.HEADER_USUARIO_APLICACION).get(0));
		headers.setContentType(MediaType.APPLICATION_JSON);
		return headers;
	}

//	public static HttpHeaders cargarCabecera(HttpHeaders httpHeaders) {
//		HttpHeaders headers = new HttpHeaders();
//		headers.add(Constantes.HEADER_TIMESTAMP, httpHeaders.get(Constantes.HEADER_TIMESTAMP).get(0));
//		headers.add(Constantes.HEADER_ID_TRANSACCION, httpHeaders.get(Constantes.HEADER_ID_TRANSACCION).get(0));
//		headers.add(Constantes.HEADER_USER_ID, httpHeaders.get(Constantes.HEADER_USER_ID).get(0));
//		headers.add(Constantes.HEADER_AUTHORIZATION_API, httpHeaders.get(Constantes.HEADER_AUTHORIZATION_API).get(0));
//		headers.add(Constantes.ACCESS_TOKEN, httpHeaders.get(Constantes.ACCESS_TOKEN).get(0));
//		headers.setContentType(MediaType.APPLICATION_JSON);
//		return headers;
//	}

	public static HttpHeaders cargarCabecera(HttpHeaders httpHeaders) {
		HttpHeaders headers = new HttpHeaders();
		Gson gson = new Gson();
		logger.info(Constantes.LOG_DATOS_HEADER, gson.toJson(httpHeaders));
		headers.add(Constantes.JWT_TOKEN, httpHeaders.get(Constantes.JWT_TOKEN).get(0));
		headers.setContentType(MediaType.APPLICATION_JSON);
		return headers;
	}

//  public static EquiposRequestAPIM cargarCuerpoConsultaModelo(ConsultaModeloRequest request, HttpHeaders httpHeaders,
//      String metodo, APIMProperties apimProperties) {
//
//    EquiposRequestAPIM equiposRequestAPIM = new EquiposRequestAPIM();
//    EquiposMessageRequest messageRequest = new EquiposMessageRequest();
//
//    MessageRequestHeader header = cargarCabeceraAPIMConsultarModeloEquipos(httpHeaders, metodo, apimProperties);
//    ConsultaModeloRequest body = new ConsultaModeloRequest(request.getSerialNumber());
//    messageRequest.setHeader(header);
//    messageRequest.setBody(body);
//
//    equiposRequestAPIM.setMessageRequest(messageRequest);
//    return equiposRequestAPIM;
//  }
//
//  private static MessageRequestHeader cargarCabeceraAPIMConsultarModeloEquipos(HttpHeaders httpHeaders, String metodo,
//      APIMProperties apimProperties) {
//
//    HeaderRequest headerRequest = new HeaderRequest();
//    headerRequest.setConsumer(Constants.CONSUMER);
//    headerRequest.setCountry(apimProperties.getApimReinicioDecoHeaderRequestDatapowerCountry());
//    headerRequest.setDispositivo(apimProperties.getApimReinicioDecoHeaderRequestDatapowerDispositivo());
//    headerRequest.setLanguage(apimProperties.getApimReinicioDecoHeaderRequestDatapowerLanguage());
//    headerRequest.setMsgType(apimProperties.getApimReinicioDecoHeaderRequestDatapowerMsgType());
//    headerRequest.setPid(httpHeaders.get(Constants.HEADER_ID_TRANSACCION).get(0));
//    headerRequest.setSystem(apimProperties.getApimReinicioDecoHeaderRequestDatapowerSystem());
//    headerRequest.setTimestamp(httpHeaders.get(Constants.HEADER_TIMESTAMP).get(0));
//    headerRequest.setUserId(apimProperties.getApimReinicioDecoHeaderRequestDatapowerUserId());
//    headerRequest.setWsIp(apimProperties.getApimReinicioDecoHeaderRequestDatapowerWsip());
//    headerRequest.setModulo(apimProperties.getApimReinicioDecoHeaderRequestDatapowerSystem());
//    headerRequest.setOperation(metodo);
//
//    MessageRequestHeader header = new MessageRequestHeader();
//    header.setHeaderRequest(headerRequest);
//
//    return header;
//  }

	public static void registroLogRequestInterno(HttpHeaders headers, Object body, String msjTransaccion) {

		Gson gson = new Gson();

		String cabecera = gson.toJson(headers);
		String cuerpo = gson.toJson(body);

		logger.info(Constantes.LOG_REQUEST_HEADER, msjTransaccion, cabecera);
		logger.info(Constantes.LOG_REQUEST_BODY, msjTransaccion, cuerpo);

	}

	public static String createJWT(String id, String issuer, String subject, long ttlMillis) {
		SignatureAlgorithm signatureAlgorithm = SignatureAlgorithm.HS256;

		long nowMillis = System.currentTimeMillis();
		Date now = new Date(nowMillis);

		byte[] apiKeySecretBytes = DatatypeConverter.parseBase64Binary(secretkey);
		Key signingKey = new SecretKeySpec(apiKeySecretBytes, signatureAlgorithm.getJcaName());

		JwtBuilder builder = Jwts.builder().setHeaderParam("typ", "JWT").setId(id).setIssuedAt(now).setSubject(subject)
				.setIssuer(issuer).signWith(signatureAlgorithm, signingKey).claim("Test", "valueTest");

		if (ttlMillis >= 0) {
			long expMillis = nowMillis + ttlMillis;
			Date exp = new Date(expMillis);
			builder.setExpiration(exp);
		}

		return builder.compact();
	}

	public static Claims decodeJWT(String jwt) {
		return Jwts.parser().setSigningKey(DatatypeConverter.parseBase64Binary(secretkey)).parseClaimsJws(jwt)
				.getBody();
	}
}
