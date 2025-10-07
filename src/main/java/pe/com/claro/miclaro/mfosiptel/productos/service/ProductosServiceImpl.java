package pe.com.claro.miclaro.mfosiptel.productos.service;

import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import pe.com.claro.miclaro.mfosiptel.canonical.ResponseStatus;
import pe.com.claro.miclaro.mfosiptel.productos.cfg.ApplicationProperties;
import pe.com.claro.miclaro.mfosiptel.productos.cfg.ProxyProperties;
import pe.com.claro.miclaro.mfosiptel.productos.client.HashSessionProxy;
import pe.com.claro.miclaro.mfosiptel.productos.client.OsiptelSeguridadProxy;
import pe.com.claro.miclaro.mfosiptel.productos.client.OsiptelTokenProxy;
import pe.com.claro.miclaro.mfosiptel.productos.client.QuintoProxy;
import pe.com.claro.miclaro.mfosiptel.productos.client.dto.ConsultaRedisResponse;
import pe.com.claro.miclaro.mfosiptel.productos.client.dto.GeneraTokenProxyResponse;
import pe.com.claro.miclaro.mfosiptel.productos.client.dto.ObtenerPayloadProxyResponse;
import pe.com.claro.miclaro.mfosiptel.productos.exception.BaseException;
import pe.com.claro.miclaro.mfosiptel.productos.model.AuditResponseType;
import pe.com.claro.miclaro.mfosiptel.productos.model.ProductosResponse;
import pe.com.claro.miclaro.mfosiptel.productos.model.QuintoProxyRequest;
import pe.com.claro.miclaro.mfosiptel.productos.model.QuintoProxyResponse;
import pe.com.claro.miclaro.mfosiptel.productos.util.Constantes;
import pe.com.claro.miclaro.mfosiptel.productos.util.LogConstants;
import pe.com.claro.miclaro.mfosiptel.productos.util.Utilitarios;
import pe.com.claro.miclaro.mfosiptel.productos.util.Utils;
import pe.com.claro.miclaro.mfosiptel.productos.client.dto.ConsultaRedisResponse;

@Service
public class ProductosServiceImpl implements ProductosService {

	private static final Logger logger = LoggerFactory.getLogger(ProductosServiceImpl.class);

	@Autowired
	private HashSessionProxy hashSessionProxy;

	@Autowired
	private ApplicationProperties applicationProperties;

	@Autowired
	private OsiptelSeguridadProxy osiptelSeguridadProxy;
	
	@Autowired
	private ProxyProperties proxyProperties;
	
	@Autowired
	private QuintoProxy quintoProxy;
	
	@Autowired
	private OsiptelTokenProxy osiptelTokenProxy;

	@Override
	public ProductosResponse obtenerProductos(HttpHeaders httpHeaders) throws BaseException, JsonProcessingException {
		boolean flagtoken = false;
		Gson gson = new Gson();
		String metodo = applicationProperties.getMicroservicioMetodoConsultarProductos();
		String componenteMetodo = applicationProperties.getMicroservicioComponente()+Constantes.SLASH+applicationProperties.getMicroservicioMetodoConsultarProductos();
		ProductosResponse response = new ProductosResponse();
		AuditResponseType auditResponseType = new AuditResponseType();
		
		HttpHeaders metodoHeaders = Utils.cargarCabecera(httpHeaders);
		String tokenApiM = Constantes.STRING_EMPTY;
		String idTransaccion = Constantes.STRING_EMPTY;
		String transaccionNegocio = Constantes.STRING_EMPTY;
		Map<String, String> jsonPayloadMap;
		HttpHeaders apimHeaders = new HttpHeaders(); 
		HttpHeaders tokenHeader = new HttpHeaders();

		try {
			logger.info(Constantes.SEPARADOR);
			logger.info(LogConstants.LOG_INICIO_METODO, metodo);
			logger.info(Constantes.SEPARADOR);
			
			logger.info(Constantes.INICIO_ACTIVIDAD, metodo, Constantes.M1_A1);
			ObtenerPayloadProxyResponse obtenerPayloadProxyResponse = osiptelSeguridadProxy.obtenerPayload(metodoHeaders);
			if (obtenerPayloadProxyResponse.getCodigoRespuesta().equals("0")) {
				jsonPayloadMap = new Gson().fromJson(obtenerPayloadProxyResponse.getPayloadJson(),
						new TypeToken<HashMap<String, String>>() {
						}.getType());
				idTransaccion = jsonPayloadMap.get(Constantes.JWT_IDTRANSACCION);
				transaccionNegocio = jsonPayloadMap.get(Constantes.JWT_TRANSACCION_NEGOCIO);
			} else {
				auditResponseType.setIdTransaccion(idTransaccion);
				auditResponseType.setMetodo(componenteMetodo);
				auditResponseType.setFecha(Utilitarios.parseDateFormat(Constantes.FORMAT_DATE_TIME_ZONE));
				auditResponseType.setCodigoRespuesta(applicationProperties.fallasCodigoIdt5);
				auditResponseType.setDescripcionRespuesta(applicationProperties.fallasMensajeIdt5);
				response.setAuditResponse(auditResponseType);
				return response;
			}
			logger.info(Constantes.FIN_ACTIVIDAD, metodo, Constantes.M1_A1);
			
			logger.info("ID Transaccion recuperado de token JWT: " + idTransaccion);
			logger.info(Constantes.INICIO_ACTIVIDAD, metodo, Constantes.M1_A2);
			ConsultaRedisResponse redisResponse = hashSessionProxy.obtenerRedis(httpHeaders, idTransaccion);
			logger.info(Constantes.FIN_ACTIVIDAD, metodo, Constantes.M1_A2);
			
			logger.info(Constantes.INICIO_ACTIVIDAD, metodo, Constantes.M1_A3);
			if (redisResponse.getData().getAccess_token() != null) {
				tokenApiM = redisResponse.getData().getAccess_token();
				flagtoken = true;
			} else {
				auditResponseType.setIdTransaccion(idTransaccion);
				auditResponseType.setMetodo(componenteMetodo);
				auditResponseType.setFecha(Utilitarios.parseDateFormat(Constantes.FORMAT_DATE_TIME_ZONE));
				auditResponseType.setCodigoRespuesta(applicationProperties.fallasCodigoIdt6);
				auditResponseType.setDescripcionRespuesta(applicationProperties.fallasMensajeIdt6);
				response.setAuditResponse(auditResponseType);
				return response;
			}
			
//			tokenHeader.add(Constantes.HEADER_ID_TRANSACCION, idTransaccion);
//			GeneraTokenProxyResponse generaTokenProxyResponse = osiptelTokenProxy.generaToken(tokenHeader);
//			if (generaTokenProxyResponse.getAuditResponse().getCodigoRespuesta().equals("0")) {
//				tokenApiM = generaTokenProxyResponse.getAccess_token();
//			} else {
//				auditResponseType.setIdTransaccion(idTransaccion);
//				auditResponseType.setMetodo(componenteMetodo);
//				auditResponseType.setFecha(Utilitarios.parseDateFormat(Constantes.FORMAT_DATE_TIME_ZONE));
//				auditResponseType.setCodigoRespuesta(applicationProperties.fallasCodigoIdt6);
//				auditResponseType.setDescripcionRespuesta(applicationProperties.fallasMensajeIdt6);
//				response.setAuditResponse(auditResponseType);
//				return response;
//			}
			logger.info(Constantes.FIN_ACTIVIDAD, metodo, Constantes.M1_A3);
			
			logger.info(Constantes.INICIO_ACTIVIDAD, metodo, Constantes.M1_A4);
			QuintoProxyRequest requestApim5 = Utilitarios.requestObtenerListaLineas(proxyProperties, jsonPayloadMap);
			logger.info(Constantes.LOG_DATOS_BODY, metodo, "Request APIM : " + gson.toJson(requestApim5));
			logger.info(Constantes.FIN_ACTIVIDAD, metodo, Constantes.M1_A4);
			
			logger.info(Constantes.INICIO_ACTIVIDAD, metodo, Constantes.M1_A5);
			apimHeaders=Utilitarios.cargarHeadersApimListarLineas(tokenApiM, proxyProperties, idTransaccion);
			QuintoProxyResponse responseApim5 = quintoProxy.obtenerLineasByDni(apimHeaders, requestApim5);
			auditResponseType.setIdTransaccion(idTransaccion);
			auditResponseType.setMetodo(componenteMetodo);
			auditResponseType.setFecha(Utilitarios.parseDateFormat(Constantes.FORMAT_DATE_TIME_ZONE));
			auditResponseType.setCodigoRespuesta(responseApim5.getMessageResponse().getBody().getAuditResponse().getCodigoRespuesta());
			auditResponseType.setDescripcionRespuesta(responseApim5.getMessageResponse().getBody().getAuditResponse().getMensajeRespuesta());
			if (!Constantes.SUCCESSFUL_CODE.equals(responseApim5.getMessageResponse().getBody().getAuditResponse().getCodigoRespuesta())) {
				response.setAuditResponse(auditResponseType);
				return response;
			}
			logger.info(Constantes.LOG_DATOS_BODY, metodo, "Response APIM : " + gson.toJson(responseApim5));
			logger.info(Constantes.FIN_ACTIVIDAD, metodo, Constantes.M1_A5);
			
			logger.info(Constantes.INICIO_ACTIVIDAD, metodo, Constantes.M1_A6);
			response = Utilitarios.buildResponseProxy5(responseApim5, proxyProperties,auditResponseType,transaccionNegocio);
			logger.info(Constantes.FIN_ACTIVIDAD, metodo, Constantes.M1_A6);
		} catch (BaseException be) {
			logger.error(Constantes.MENSAJE_ERROR_EJECUTAR, metodo, be);
			auditResponseType.setIdTransaccion(idTransaccion);
			auditResponseType.setMetodo(componenteMetodo);
			auditResponseType.setFecha(Utilitarios.parseDateFormat(Constantes.FORMAT_DATE_TIME_ZONE));
			auditResponseType.setCodigoRespuesta(applicationProperties.fallasCodigoIdt3);
			auditResponseType.setDescripcionRespuesta(applicationProperties.fallasMensajeIdt3.replace(Constantes.LOG_CHAR_CAUSA, be.getMessage()));
			response.setAuditResponse(auditResponseType);
		} catch (Exception e) {
			logger.error(Constantes.MENSAJE_ERROR_EJECUTAR, metodo, e);
			auditResponseType.setIdTransaccion(idTransaccion);
			auditResponseType.setMetodo(componenteMetodo);
			auditResponseType.setFecha(Utilitarios.parseDateFormat(Constantes.FORMAT_DATE_TIME_ZONE));
			auditResponseType.setCodigoRespuesta(applicationProperties.fallasCodigoIdt3);
			auditResponseType.setDescripcionRespuesta(applicationProperties.fallasMensajeIdt3.replace(Constantes.LOG_CHAR_CAUSA, e.getMessage()));
			response.setAuditResponse(auditResponseType);
		} finally {
			logger.info(Constantes.SEPARADOR);
			logger.info(Constantes.LOG_DATOS_BODY, metodo, "Response Construido : " + gson.toJson(response));
			logger.info(LogConstants.LOG_FIN_METODO, metodo);
			logger.info(Constantes.SEPARADOR);
		}
		return response;
	}

}
