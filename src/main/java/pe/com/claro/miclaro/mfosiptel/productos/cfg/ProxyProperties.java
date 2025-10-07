package pe.com.claro.miclaro.mfosiptel.productos.cfg;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Configuration;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Configuration
@RefreshScope
public class ProxyProperties {

	@Value("${ws.proxyDos.nombre}")
	public String wsProxyDosNombre;

	@Value("${ws.proxyTres.nombre}")
	public String wsProxyTresNombre;

	@Value("${ws.proxyCuatro.nombre}")
	public String wsProxyCuatroNombre;

	@Value("${ws.proxyCuatro.metodo.obtenerPayload.nombre}")
	public String wsProxyCuatroMetodoObtenerPayloadNombre;
	
	@Value("${ws.proxyCuatro.metodo.obtenerPayload.url}")
	public String wsProxyCuatroMetodoObtenerPayloadUrl;
	
	@Value("${ws.proxyCuatro.metodo.obtenerPayload.timeout.connection}")
	public String wsProxyCuatroMetodoObtenerPayloadTimeoutConnection;
	
	@Value("${ws.proxyCuatro.metodo.obtenerPayload.timeout.request}")
	public String wsProxyCuatroMetodoObtenerPayloadTimoutRequest;

	@Value("${ws.proxyDos.metodo.generaToken.nombre}")
	public String wsProxyDosMetodoMetodoUnoNombre;

	@Value("${ws.proxyDos.metodo.generaToken.url}")
	public String wsProxyDosMetodoMetodoUnoUrl;

	@Value("${ws.proxyDos.metodo.generaToken.timeout.connection}")
	public String wsProxyDosMetodoMetodoUnoTimeoutConnection;

	@Value("${ws.proxyDos.metodo.generaToken.timeout.request}")
	public String wsProxyDosMetodoMetodoUnoTimoutRequest;

	@Value("${ws.proxyDos.metodo.remueveToken.nombre}")
	public String wsProxyDosMetodoMetodoDosNombre;

	@Value("${ws.proxyDos.metodo.remueveToken.url}")
	public String wsProxyDosMetodoMetodoDosUrl;

	@Value("${ws.proxyDos.metodo.remueveToken.timeout.connection}")
	public String wsProxyDosMetodoMetodoDosTimeoutConnection;

	@Value("${ws.proxyDos.metodo.remueveToken.timeout.request}")
	public String wsProxyDosMetodoMetodoDosTimoutRequest;

	@Value("${ws.proxyTres.metodo.hashsession.nombre}")
	public String wsProxyTresMetodoMetodoUnoNombre;

	@Value("${ws.proxyTres.metodo.hashsession.url}")
	public String wsProxyTresMetodoMetodoUnoUrl;

	@Value("${ws.proxyTres.metodo.hashsession.timeout.connection}")
	public String wsProxyTresMetodoMetodoUnoTimeoutConnection;

	@Value("${ws.proxyTres.metodo.hashsession.timeout.request}")
	public String wsProxyTresMetodoMetodoUnoTimoutRequest;

	@Value("${ws.proxyTres.metodo.consultar.nombre}")
	public String wsProxyTresMetodoMetodoDosNombre;

	@Value("${ws.proxyTres.metodo.consultar.url}")
	public String wsProxyTresMetodoMetodoDosUrl;

	@Value("${ws.proxyTres.metodo.consultar.timeout.connection}")
	public String wsProxyTresMetodoMetodoDosTimeoutConnection;

	@Value("${ws.proxyTres.metodo.consultar.timeout.request}")
	public String wsProxyTresMetodoMetodoDosTimoutRequest;
	
	@Value("${ws.proxyQuinto.nombre}")
	public String wsProxyQuintoNombre;

	@Value("${ws.proxyQuinto.metodo.nombre}")
	public String wsProxyQuintoMetodoNombre;
	
	@Value("${ws.proxyQuinto.metodo.url}")
	public String wsProxyQuintoMetodoUrl;
	
	@Value("${ws.proxyQuinto.metodo.timeout.connection}")
	public String wsProxyQuintoMetodoTimeoutConnection;
	
	@Value("${ws.proxyQuinto.metodo.timeout.request}")
	public String wsProxyQuintoMetodoTimeoutRequest;

	// HeadersApim
	@Value("${ws.headers.apim.timestamp}")
	public String wsHeadersApimTimestamp;
	
	@Value("${ws.headers.apim.userId}")
	public String wsHeadersApimUserId;
	
	@Value("${ws.headers.apim.Accept}")
	public String wsHeadersApimAccept;
	
	// HeadersBody
	
	@Value("${ws.headers.body.consumer}")
	public String wsHeadersBodyConsumer;
	
	@Value("${ws.headers.body.country}")
	public String wsHeadersBodyCountry;
	
	@Value("${ws.headers.body.dispositivo}")
	public String wsHeadersBodyDispositivo;
	
	@Value("${ws.headers.body.language}")
	public String wsHeadersBodyLanguage;
	
	@Value("${ws.headers.body.modulo}")
	public String wsHeadersBodyModulo;
	
	@Value("${ws.headers.body.msgType}")
	public String wsHeadersBodyMsgType;
	
	@Value("${ws.headers.body.operation}")
	public String wsHeadersBodyOperation;
	
	@Value("${ws.headers.body.pid}")
	public String wsHeadersBodyPid;
	
	@Value("${ws.headers.body.system}")
	public String wsHeadersBodySystem;
	
	@Value("${ws.headers.body.timestamp}")
	public String wsHeadersBodyTimestamp;
	
	@Value("${ws.headers.body.userId}")
	public String wsHeadersBodyUserId;
	
	@Value("${ws.headers.body.wsIp}")
	public String wsHeadersBodyWsIp;
	
	// Flag de consulta lineas
	@Value("${flag.postpago.act}")
	public String flagPostpagoAct;
	
	@Value("${flag.postpago.serv}")
	public String flagPostpagoServ;
	
	@Value("${flag.postpago.tecn}")
	public String flagPostpagoTecn;
	
	@Value("${flag.prepago.act}")
	public String flagPrepagoAct;
	
	@Value("${flag.postpago.serv}")
	public String flagPrepagoServ;
	
	@Value("${flag.postpago.tecn}")
	public String flagPrepagoTecn;
	
	@Value("${flag.fija.act}")
	public String flagFijaAct;
	
	@Value("${flag.postpago.serv}")
	public String flagFijaServ;
	
	@Value("${flag.postpago.tecn}")
	public String flagFijaTecn;
	
	@Value("${tipoCliente.masivo}")
	public String tipoClienteMasivo;
	
}
