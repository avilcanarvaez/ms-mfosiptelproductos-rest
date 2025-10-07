package pe.com.claro.miclaro.mfosiptel.productos.util;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.junit.Test;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import pe.com.claro.miclaro.mfosiptel.canonical.Body;
import pe.com.claro.miclaro.mfosiptel.canonical.DetalleSucursal;
import pe.com.claro.miclaro.mfosiptel.canonical.HeaderRequest;
import pe.com.claro.miclaro.mfosiptel.canonical.MessageRequest;
import pe.com.claro.miclaro.mfosiptel.canonical.MessageResponse;
import pe.com.claro.miclaro.mfosiptel.canonical.Sucursal;
import pe.com.claro.miclaro.mfosiptel.productos.cfg.ProxyProperties;
import pe.com.claro.miclaro.mfosiptel.productos.model.AuditResponseType;
import pe.com.claro.miclaro.mfosiptel.productos.model.ProductosResponse;
import pe.com.claro.miclaro.mfosiptel.productos.model.QuintoProxyResponse;

public class UtilitariosTest {
    @Test
    public void testBuildResponseProxy5() {
        Body body = new Body();
        body.setSucursales(new ArrayList<Sucursal>());

        MessageResponse messageResponse = new MessageResponse();
        messageResponse.setBody(body);

        QuintoProxyResponse quintoProxyResponse = new QuintoProxyResponse();
        quintoProxyResponse.setMessageResponse(messageResponse);

        ProxyProperties proxyProperties = new ProxyProperties();
        proxyProperties.setWsHeadersBodySystem("Not all who wander are lost");
        proxyProperties.setWsProxyDosMetodoMetodoUnoTimeoutConnection("Ws Proxy Dos Metodo Metodo Uno Timeout Connection");
        proxyProperties.setWsHeadersApimUserId("42");
        proxyProperties.setWsProxyTresMetodoMetodoDosUrl("https://example.org/example");
        proxyProperties.setWsHeadersBodyOperation("Not all who wander are lost");
        proxyProperties
                .setWsProxyTresMetodoMetodoDosTimeoutConnection("Ws Proxy Tres Metodo Metodo Dos Timeout Connection");
        proxyProperties.setWsProxyDosMetodoMetodoDosTimoutRequest("Ws Proxy Dos Metodo Metodo Dos Timout Request");
        proxyProperties
                .setWsProxyTresMetodoMetodoUnoTimeoutConnection("Ws Proxy Tres Metodo Metodo Uno Timeout Connection");
        proxyProperties.setTipoClienteMasivo("Tipo Cliente Masivo");
        proxyProperties.setWsHeadersBodyMsgType("Not all who wander are lost");
        proxyProperties.setWsProxyDosNombre("Ws Proxy Dos Nombre");
        proxyProperties.setWsHeadersBodyDispositivo("Not all who wander are lost");
        proxyProperties.setWsProxyTresNombre("Ws Proxy Tres Nombre");
        proxyProperties.setWsProxyTresMetodoMetodoUnoUrl("https://example.org/example");
        proxyProperties.setFlagFijaServ("Flag Fija Serv");
        proxyProperties.setWsProxyDosMetodoMetodoUnoNombre("Ws Proxy Dos Metodo Metodo Uno Nombre");
        proxyProperties.setFlagPostpagoAct("Flag Postpago Act");
        proxyProperties.setFlagFijaAct("Flag Fija Act");
        proxyProperties.setFlagPostpagoTecn("Flag Postpago Tecn");
        proxyProperties.setWsProxyDosMetodoMetodoUnoTimoutRequest("Ws Proxy Dos Metodo Metodo Uno Timout Request");
        proxyProperties.setWsHeadersBodyTimestamp("Not all who wander are lost");
        proxyProperties.setWsProxyTresMetodoMetodoUnoNombre("Ws Proxy Tres Metodo Metodo Uno Nombre");
        proxyProperties.setWsHeadersBodyCountry("GB");
        proxyProperties.setWsHeadersBodyConsumer("Not all who wander are lost");
        proxyProperties.setFlagPrepagoTecn("Flag Prepago Tecn");
        proxyProperties.setWsHeadersBodyModulo("Not all who wander are lost");
        proxyProperties.setWsHeadersBodyUserId("42");
        proxyProperties.setWsProxyCuatroNombre("Ws Proxy Cuatro Nombre");
        proxyProperties.setFlagPrepagoServ("Flag Prepago Serv");
        proxyProperties.setFlagPostpagoServ("Flag Postpago Serv");
        proxyProperties.setWsHeadersBodyPid("Not all who wander are lost");
        proxyProperties.setWsHeadersApimTimestamp("Ws Headers Apim Timestamp");
        proxyProperties.setFlagFijaTecn("Flag Fija Tecn");
        proxyProperties.setWsHeadersBodyLanguage("en");
        proxyProperties.setWsHeadersApimAccept("Ws Headers Apim Accept");
        proxyProperties.setWsProxyCuatroMetodoObtenerPayloadUrl("https://example.org/example");
        proxyProperties.setFlagPrepagoAct("Flag Prepago Act");
        proxyProperties.setWsProxyDosMetodoMetodoDosNombre("Ws Proxy Dos Metodo Metodo Dos Nombre");
        proxyProperties.setWsProxyTresMetodoMetodoDosNombre("Ws Proxy Tres Metodo Metodo Dos Nombre");
        proxyProperties.setWsProxyDosMetodoMetodoDosTimeoutConnection("Ws Proxy Dos Metodo Metodo Dos Timeout Connection");
        proxyProperties.setWsProxyTresMetodoMetodoUnoTimoutRequest("Ws Proxy Tres Metodo Metodo Uno Timout Request");
        proxyProperties.setWsProxyDosMetodoMetodoDosUrl("https://example.org/example");
        proxyProperties.setWsHeadersBodyWsIp("Not all who wander are lost");
        proxyProperties.setWsProxyTresMetodoMetodoDosTimoutRequest("Ws Proxy Tres Metodo Metodo Dos Timout Request");
        proxyProperties.setWsProxyCuatroMetodoObtenerPayloadNombre("Ws Proxy Cuatro Metodo Obtener Payload Nombre");
        proxyProperties
                .setWsProxyCuatroMetodoObtenerPayloadTimoutRequest("Ws Proxy Cuatro Metodo Obtener Payload Timout Request");
        proxyProperties.setWsProxyDosMetodoMetodoUnoUrl("https://example.org/example");
        proxyProperties.setWsProxyCuatroMetodoObtenerPayloadTimeoutConnection(
                "Ws Proxy Cuatro Metodo Obtener Payload Timeout Connection");

        AuditResponseType auditResponseType = new AuditResponseType();
        auditResponseType.setCodigoRespuesta("Codigo Respuesta");
        auditResponseType.setIdTransaccion("Id Transaccion");
        auditResponseType.setDescripcionRespuesta("Descripcion Respuesta");
        auditResponseType.setMetodo("Metodo");
        auditResponseType.setFecha("Fecha");
        ProductosResponse actualBuildResponseProxy5Result = Utilitarios.buildResponseProxy5(quintoProxyResponse,
                proxyProperties, auditResponseType, "7");
        assertSame(auditResponseType, actualBuildResponseProxy5Result.getAuditResponse());
        assertTrue(actualBuildResponseProxy5Result.getProductos().isEmpty());
    }

    @Test
    public void testBuildResponseProxy52() {
        Body body = mock(Body.class);
        when(body.getSucursales()).thenReturn(new ArrayList<Sucursal>());

        MessageResponse messageResponse = new MessageResponse();
        messageResponse.setBody(body);

        QuintoProxyResponse quintoProxyResponse = new QuintoProxyResponse();
        quintoProxyResponse.setMessageResponse(messageResponse);

        ProxyProperties proxyProperties = new ProxyProperties();
        proxyProperties.setWsHeadersBodySystem("Not all who wander are lost");
        proxyProperties.setWsProxyDosMetodoMetodoUnoTimeoutConnection("Ws Proxy Dos Metodo Metodo Uno Timeout Connection");
        proxyProperties.setWsHeadersApimUserId("42");
        proxyProperties.setWsProxyTresMetodoMetodoDosUrl("https://example.org/example");
        proxyProperties.setWsHeadersBodyOperation("Not all who wander are lost");
        proxyProperties
                .setWsProxyTresMetodoMetodoDosTimeoutConnection("Ws Proxy Tres Metodo Metodo Dos Timeout Connection");
        proxyProperties.setWsProxyDosMetodoMetodoDosTimoutRequest("Ws Proxy Dos Metodo Metodo Dos Timout Request");
        proxyProperties
                .setWsProxyTresMetodoMetodoUnoTimeoutConnection("Ws Proxy Tres Metodo Metodo Uno Timeout Connection");
        proxyProperties.setTipoClienteMasivo("Tipo Cliente Masivo");
        proxyProperties.setWsHeadersBodyMsgType("Not all who wander are lost");
        proxyProperties.setWsProxyDosNombre("Ws Proxy Dos Nombre");
        proxyProperties.setWsHeadersBodyDispositivo("Not all who wander are lost");
        proxyProperties.setWsProxyTresNombre("Ws Proxy Tres Nombre");
        proxyProperties.setWsProxyTresMetodoMetodoUnoUrl("https://example.org/example");
        proxyProperties.setFlagFijaServ("Flag Fija Serv");
        proxyProperties.setWsProxyDosMetodoMetodoUnoNombre("Ws Proxy Dos Metodo Metodo Uno Nombre");
        proxyProperties.setFlagPostpagoAct("Flag Postpago Act");
        proxyProperties.setFlagFijaAct("Flag Fija Act");
        proxyProperties.setFlagPostpagoTecn("Flag Postpago Tecn");
        proxyProperties.setWsProxyDosMetodoMetodoUnoTimoutRequest("Ws Proxy Dos Metodo Metodo Uno Timout Request");
        proxyProperties.setWsHeadersBodyTimestamp("Not all who wander are lost");
        proxyProperties.setWsProxyTresMetodoMetodoUnoNombre("Ws Proxy Tres Metodo Metodo Uno Nombre");
        proxyProperties.setWsHeadersBodyCountry("GB");
        proxyProperties.setWsHeadersBodyConsumer("Not all who wander are lost");
        proxyProperties.setFlagPrepagoTecn("Flag Prepago Tecn");
        proxyProperties.setWsHeadersBodyModulo("Not all who wander are lost");
        proxyProperties.setWsHeadersBodyUserId("42");
        proxyProperties.setWsProxyCuatroNombre("Ws Proxy Cuatro Nombre");
        proxyProperties.setFlagPrepagoServ("Flag Prepago Serv");
        proxyProperties.setFlagPostpagoServ("Flag Postpago Serv");
        proxyProperties.setWsHeadersBodyPid("Not all who wander are lost");
        proxyProperties.setWsHeadersApimTimestamp("Ws Headers Apim Timestamp");
        proxyProperties.setFlagFijaTecn("Flag Fija Tecn");
        proxyProperties.setWsHeadersBodyLanguage("en");
        proxyProperties.setWsHeadersApimAccept("Ws Headers Apim Accept");
        proxyProperties.setWsProxyCuatroMetodoObtenerPayloadUrl("https://example.org/example");
        proxyProperties.setFlagPrepagoAct("Flag Prepago Act");
        proxyProperties.setWsProxyDosMetodoMetodoDosNombre("Ws Proxy Dos Metodo Metodo Dos Nombre");
        proxyProperties.setWsProxyTresMetodoMetodoDosNombre("Ws Proxy Tres Metodo Metodo Dos Nombre");
        proxyProperties.setWsProxyDosMetodoMetodoDosTimeoutConnection("Ws Proxy Dos Metodo Metodo Dos Timeout Connection");
        proxyProperties.setWsProxyTresMetodoMetodoUnoTimoutRequest("Ws Proxy Tres Metodo Metodo Uno Timout Request");
        proxyProperties.setWsProxyDosMetodoMetodoDosUrl("https://example.org/example");
        proxyProperties.setWsHeadersBodyWsIp("Not all who wander are lost");
        proxyProperties.setWsProxyTresMetodoMetodoDosTimoutRequest("Ws Proxy Tres Metodo Metodo Dos Timout Request");
        proxyProperties.setWsProxyCuatroMetodoObtenerPayloadNombre("Ws Proxy Cuatro Metodo Obtener Payload Nombre");
        proxyProperties
                .setWsProxyCuatroMetodoObtenerPayloadTimoutRequest("Ws Proxy Cuatro Metodo Obtener Payload Timout Request");
        proxyProperties.setWsProxyDosMetodoMetodoUnoUrl("https://example.org/example");
        proxyProperties.setWsProxyCuatroMetodoObtenerPayloadTimeoutConnection(
                "Ws Proxy Cuatro Metodo Obtener Payload Timeout Connection");

        AuditResponseType auditResponseType = new AuditResponseType();
        auditResponseType.setCodigoRespuesta("Codigo Respuesta");
        auditResponseType.setIdTransaccion("Id Transaccion");
        auditResponseType.setDescripcionRespuesta("Descripcion Respuesta");
        auditResponseType.setMetodo("Metodo");
        auditResponseType.setFecha("Fecha");
        ProductosResponse actualBuildResponseProxy5Result = Utilitarios.buildResponseProxy5(quintoProxyResponse,
                proxyProperties, auditResponseType,"7");
        assertSame(auditResponseType, actualBuildResponseProxy5Result.getAuditResponse());
        assertTrue(actualBuildResponseProxy5Result.getProductos().isEmpty());
        verify(body).getSucursales();
    }

    @Test
    public void testBuildResponseProxy53() {
        ArrayList<Sucursal> sucursalList = new ArrayList<Sucursal>();
        sucursalList.add(new Sucursal("42", "42", "Customer CCLDB", "Alias", "Nombre Plan", "Nombre Paquete", "Id Tipo",
                "Tipo", "Plataforma", "Id Categoria", "Categoria", "Tecnologia", "Tecnologia Servicio", "Telefono",
                "Cargo Fijo", "Ciclo Facturacion", "Direccion", "Tipo Cliente", true, true, new ArrayList<DetalleSucursal>(), "4447", "49354367"));
        Body body = mock(Body.class);
        when(body.getSucursales()).thenReturn(sucursalList);

        MessageResponse messageResponse = new MessageResponse();
        messageResponse.setBody(body);

        QuintoProxyResponse quintoProxyResponse = new QuintoProxyResponse();
        quintoProxyResponse.setMessageResponse(messageResponse);

        ProxyProperties proxyProperties = new ProxyProperties();
        proxyProperties.setWsHeadersBodySystem("Not all who wander are lost");
        proxyProperties.setWsProxyDosMetodoMetodoUnoTimeoutConnection("Ws Proxy Dos Metodo Metodo Uno Timeout Connection");
        proxyProperties.setWsHeadersApimUserId("42");
        proxyProperties.setWsProxyTresMetodoMetodoDosUrl("https://example.org/example");
        proxyProperties.setWsHeadersBodyOperation("Not all who wander are lost");
        proxyProperties
                .setWsProxyTresMetodoMetodoDosTimeoutConnection("Ws Proxy Tres Metodo Metodo Dos Timeout Connection");
        proxyProperties.setWsProxyDosMetodoMetodoDosTimoutRequest("Ws Proxy Dos Metodo Metodo Dos Timout Request");
        proxyProperties
                .setWsProxyTresMetodoMetodoUnoTimeoutConnection("Ws Proxy Tres Metodo Metodo Uno Timeout Connection");
        proxyProperties.setTipoClienteMasivo("Tipo Cliente Masivo");
        proxyProperties.setWsHeadersBodyMsgType("Not all who wander are lost");
        proxyProperties.setWsProxyDosNombre("Ws Proxy Dos Nombre");
        proxyProperties.setWsHeadersBodyDispositivo("Not all who wander are lost");
        proxyProperties.setWsProxyTresNombre("Ws Proxy Tres Nombre");
        proxyProperties.setWsProxyTresMetodoMetodoUnoUrl("https://example.org/example");
        proxyProperties.setFlagFijaServ("Flag Fija Serv");
        proxyProperties.setWsProxyDosMetodoMetodoUnoNombre("Ws Proxy Dos Metodo Metodo Uno Nombre");
        proxyProperties.setFlagPostpagoAct("Flag Postpago Act");
        proxyProperties.setFlagFijaAct("Flag Fija Act");
        proxyProperties.setFlagPostpagoTecn("Flag Postpago Tecn");
        proxyProperties.setWsProxyDosMetodoMetodoUnoTimoutRequest("Ws Proxy Dos Metodo Metodo Uno Timout Request");
        proxyProperties.setWsHeadersBodyTimestamp("Not all who wander are lost");
        proxyProperties.setWsProxyTresMetodoMetodoUnoNombre("Ws Proxy Tres Metodo Metodo Uno Nombre");
        proxyProperties.setWsHeadersBodyCountry("GB");
        proxyProperties.setWsHeadersBodyConsumer("Not all who wander are lost");
        proxyProperties.setFlagPrepagoTecn("Flag Prepago Tecn");
        proxyProperties.setWsHeadersBodyModulo("Not all who wander are lost");
        proxyProperties.setWsHeadersBodyUserId("42");
        proxyProperties.setWsProxyCuatroNombre("Ws Proxy Cuatro Nombre");
        proxyProperties.setFlagPrepagoServ("Flag Prepago Serv");
        proxyProperties.setFlagPostpagoServ("Flag Postpago Serv");
        proxyProperties.setWsHeadersBodyPid("Not all who wander are lost");
        proxyProperties.setWsHeadersApimTimestamp("Ws Headers Apim Timestamp");
        proxyProperties.setFlagFijaTecn("Flag Fija Tecn");
        proxyProperties.setWsHeadersBodyLanguage("en");
        proxyProperties.setWsHeadersApimAccept("Ws Headers Apim Accept");
        proxyProperties.setWsProxyCuatroMetodoObtenerPayloadUrl("https://example.org/example");
        proxyProperties.setFlagPrepagoAct("Flag Prepago Act");
        proxyProperties.setWsProxyDosMetodoMetodoDosNombre("Ws Proxy Dos Metodo Metodo Dos Nombre");
        proxyProperties.setWsProxyTresMetodoMetodoDosNombre("Ws Proxy Tres Metodo Metodo Dos Nombre");
        proxyProperties.setWsProxyDosMetodoMetodoDosTimeoutConnection("Ws Proxy Dos Metodo Metodo Dos Timeout Connection");
        proxyProperties.setWsProxyTresMetodoMetodoUnoTimoutRequest("Ws Proxy Tres Metodo Metodo Uno Timout Request");
        proxyProperties.setWsProxyDosMetodoMetodoDosUrl("https://example.org/example");
        proxyProperties.setWsHeadersBodyWsIp("Not all who wander are lost");
        proxyProperties.setWsProxyTresMetodoMetodoDosTimoutRequest("Ws Proxy Tres Metodo Metodo Dos Timout Request");
        proxyProperties.setWsProxyCuatroMetodoObtenerPayloadNombre("Ws Proxy Cuatro Metodo Obtener Payload Nombre");
        proxyProperties
                .setWsProxyCuatroMetodoObtenerPayloadTimoutRequest("Ws Proxy Cuatro Metodo Obtener Payload Timout Request");
        proxyProperties.setWsProxyDosMetodoMetodoUnoUrl("https://example.org/example");
        proxyProperties.setWsProxyCuatroMetodoObtenerPayloadTimeoutConnection(
                "Ws Proxy Cuatro Metodo Obtener Payload Timeout Connection");

        AuditResponseType auditResponseType = new AuditResponseType();
        auditResponseType.setCodigoRespuesta("Codigo Respuesta");
        auditResponseType.setIdTransaccion("Id Transaccion");
        auditResponseType.setDescripcionRespuesta("Descripcion Respuesta");
        auditResponseType.setMetodo("Metodo");
        auditResponseType.setFecha("Fecha");
        ProductosResponse actualBuildResponseProxy5Result = Utilitarios.buildResponseProxy5(quintoProxyResponse,
                proxyProperties, auditResponseType,"7");
        assertSame(auditResponseType, actualBuildResponseProxy5Result.getAuditResponse());
        assertTrue(actualBuildResponseProxy5Result.getProductos().isEmpty());
        verify(body).getSucursales();
    }

    @Test
    public void testRequestObtenerListaLineas() {
        ProxyProperties proxyProperties = new ProxyProperties();
        proxyProperties.setWsHeadersBodySystem("Not all who wander are lost");
        proxyProperties.setWsProxyDosMetodoMetodoUnoTimeoutConnection("Ws Proxy Dos Metodo Metodo Uno Timeout Connection");
        proxyProperties.setWsHeadersApimUserId("42");
        proxyProperties.setWsProxyTresMetodoMetodoDosUrl("https://example.org/example");
        proxyProperties.setWsHeadersBodyOperation("Not all who wander are lost");
        proxyProperties
                .setWsProxyTresMetodoMetodoDosTimeoutConnection("Ws Proxy Tres Metodo Metodo Dos Timeout Connection");
        proxyProperties.setWsProxyDosMetodoMetodoDosTimoutRequest("Ws Proxy Dos Metodo Metodo Dos Timout Request");
        proxyProperties
                .setWsProxyTresMetodoMetodoUnoTimeoutConnection("Ws Proxy Tres Metodo Metodo Uno Timeout Connection");
        proxyProperties.setTipoClienteMasivo("Tipo Cliente Masivo");
        proxyProperties.setWsHeadersBodyMsgType("Not all who wander are lost");
        proxyProperties.setWsProxyDosNombre("Ws Proxy Dos Nombre");
        proxyProperties.setWsHeadersBodyDispositivo("Not all who wander are lost");
        proxyProperties.setWsProxyTresNombre("Ws Proxy Tres Nombre");
        proxyProperties.setWsProxyTresMetodoMetodoUnoUrl("https://example.org/example");
        proxyProperties.setFlagFijaServ("Flag Fija Serv");
        proxyProperties.setWsProxyDosMetodoMetodoUnoNombre("Ws Proxy Dos Metodo Metodo Uno Nombre");
        proxyProperties.setFlagPostpagoAct("Flag Postpago Act");
        proxyProperties.setFlagFijaAct("Flag Fija Act");
        proxyProperties.setFlagPostpagoTecn("Flag Postpago Tecn");
        proxyProperties.setWsProxyDosMetodoMetodoUnoTimoutRequest("Ws Proxy Dos Metodo Metodo Uno Timout Request");
        proxyProperties.setWsHeadersBodyTimestamp("42");
        proxyProperties.setWsProxyTresMetodoMetodoUnoNombre("Ws Proxy Tres Metodo Metodo Uno Nombre");
        proxyProperties.setWsHeadersBodyCountry("GB");
        proxyProperties.setWsHeadersBodyConsumer("Not all who wander are lost");
        proxyProperties.setFlagPrepagoTecn("Flag Prepago Tecn");
        proxyProperties.setWsHeadersBodyModulo("Not all who wander are lost");
        proxyProperties.setWsHeadersBodyUserId("42");
        proxyProperties.setWsProxyCuatroNombre("Ws Proxy Cuatro Nombre");
        proxyProperties.setFlagPrepagoServ("Flag Prepago Serv");
        proxyProperties.setFlagPostpagoServ("Flag Postpago Serv");
        proxyProperties.setWsHeadersBodyPid("Not all who wander are lost");
        proxyProperties.setWsHeadersApimTimestamp("Ws Headers Apim Timestamp");
        proxyProperties.setFlagFijaTecn("Flag Fija Tecn");
        proxyProperties.setWsHeadersBodyLanguage("en");
        proxyProperties.setWsHeadersApimAccept("Ws Headers Apim Accept");
        proxyProperties.setWsProxyCuatroMetodoObtenerPayloadUrl("https://example.org/example");
        proxyProperties.setFlagPrepagoAct("Flag Prepago Act");
        proxyProperties.setWsProxyDosMetodoMetodoDosNombre("Ws Proxy Dos Metodo Metodo Dos Nombre");
        proxyProperties.setWsProxyTresMetodoMetodoDosNombre("Ws Proxy Tres Metodo Metodo Dos Nombre");
        proxyProperties.setWsProxyDosMetodoMetodoDosTimeoutConnection("Ws Proxy Dos Metodo Metodo Dos Timeout Connection");
        proxyProperties.setWsProxyTresMetodoMetodoUnoTimoutRequest("Ws Proxy Tres Metodo Metodo Uno Timout Request");
        proxyProperties.setWsProxyDosMetodoMetodoDosUrl("https://example.org/example");
        proxyProperties.setWsHeadersBodyWsIp("Not all who wander are lost");
        proxyProperties.setWsProxyTresMetodoMetodoDosTimoutRequest("Ws Proxy Tres Metodo Metodo Dos Timout Request");
        proxyProperties.setWsProxyCuatroMetodoObtenerPayloadNombre("Ws Proxy Cuatro Metodo Obtener Payload Nombre");
        proxyProperties
                .setWsProxyCuatroMetodoObtenerPayloadTimoutRequest("Ws Proxy Cuatro Metodo Obtener Payload Timout Request");
        proxyProperties.setWsProxyDosMetodoMetodoUnoUrl("https://example.org/example");
        proxyProperties.setWsProxyCuatroMetodoObtenerPayloadTimeoutConnection(
                "Ws Proxy Cuatro Metodo Obtener Payload Timeout Connection");

        HashMap hashMap = new HashMap();
        hashMap.put((String) Constantes.JWT_TIPO_DOC, "foo");
        hashMap.put((String) Constantes.JWT_NUM_DOC, "foo");
        MessageRequest messageRequest = Utilitarios.requestObtenerListaLineas(proxyProperties, hashMap).getMessageRequest();
        Body body = messageRequest.getBody();
        assertEquals("foo", body.getTipoDocumento());
        assertEquals("foo", body.getNumeroDocumento());
        HeaderRequest headerRequest = messageRequest.getHeader().getHeaderRequest();
        assertEquals("Not all who wander are lost", headerRequest.getModulo());
        assertEquals("en", headerRequest.getLanguage());
        assertEquals("Not all who wander are lost", headerRequest.getDispositivo());
        assertEquals("GB", headerRequest.getCountry());
        assertEquals("Not all who wander are lost", headerRequest.getConsumer());
        assertEquals("Not all who wander are lost", headerRequest.getWsIp());
        assertEquals("Not all who wander are lost", headerRequest.getOperation());
        assertEquals("Not all who wander are lost", headerRequest.getPid());
        assertEquals("42", headerRequest.getTimestamp());
        assertEquals("42", headerRequest.getUserId());
        assertEquals("Not all who wander are lost", headerRequest.getMsgType());
        assertEquals("Not all who wander are lost", headerRequest.getSystem());
    }

    @Test
    public void testRequestObtenerListaLineas2() {
        ProxyProperties proxyProperties = new ProxyProperties();
        proxyProperties.setWsHeadersBodySystem("Not all who wander are lost");
        proxyProperties.setWsProxyDosMetodoMetodoUnoTimeoutConnection("Ws Proxy Dos Metodo Metodo Uno Timeout Connection");
        proxyProperties.setWsHeadersApimUserId("42");
        proxyProperties.setWsProxyTresMetodoMetodoDosUrl("https://example.org/example");
        proxyProperties.setWsHeadersBodyOperation("Not all who wander are lost");
        proxyProperties
                .setWsProxyTresMetodoMetodoDosTimeoutConnection("Ws Proxy Tres Metodo Metodo Dos Timeout Connection");
        proxyProperties.setWsProxyDosMetodoMetodoDosTimoutRequest("Ws Proxy Dos Metodo Metodo Dos Timout Request");
        proxyProperties
                .setWsProxyTresMetodoMetodoUnoTimeoutConnection("Ws Proxy Tres Metodo Metodo Uno Timeout Connection");
        proxyProperties.setTipoClienteMasivo("Tipo Cliente Masivo");
        proxyProperties.setWsHeadersBodyMsgType("Not all who wander are lost");
        proxyProperties.setWsProxyDosNombre("Ws Proxy Dos Nombre");
        proxyProperties.setWsHeadersBodyDispositivo("Not all who wander are lost");
        proxyProperties.setWsProxyTresNombre("Ws Proxy Tres Nombre");
        proxyProperties.setWsProxyTresMetodoMetodoUnoUrl("https://example.org/example");
        proxyProperties.setFlagFijaServ("Flag Fija Serv");
        proxyProperties.setWsProxyDosMetodoMetodoUnoNombre("Ws Proxy Dos Metodo Metodo Uno Nombre");
        proxyProperties.setFlagPostpagoAct("Flag Postpago Act");
        proxyProperties.setFlagFijaAct("Flag Fija Act");
        proxyProperties.setFlagPostpagoTecn("Flag Postpago Tecn");
        proxyProperties.setWsProxyDosMetodoMetodoUnoTimoutRequest("Ws Proxy Dos Metodo Metodo Uno Timout Request");
        proxyProperties.setWsHeadersBodyTimestamp(Constantes.STRING_EMPTY);
        proxyProperties.setWsProxyTresMetodoMetodoUnoNombre("Ws Proxy Tres Metodo Metodo Uno Nombre");
        proxyProperties.setWsHeadersBodyCountry("GB");
        proxyProperties.setWsHeadersBodyConsumer("Not all who wander are lost");
        proxyProperties.setFlagPrepagoTecn("Flag Prepago Tecn");
        proxyProperties.setWsHeadersBodyModulo("Not all who wander are lost");
        proxyProperties.setWsHeadersBodyUserId("42");
        proxyProperties.setWsProxyCuatroNombre("Ws Proxy Cuatro Nombre");
        proxyProperties.setFlagPrepagoServ("Flag Prepago Serv");
        proxyProperties.setFlagPostpagoServ("Flag Postpago Serv");
        proxyProperties.setWsHeadersBodyPid("Not all who wander are lost");
        proxyProperties.setWsHeadersApimTimestamp("Ws Headers Apim Timestamp");
        proxyProperties.setFlagFijaTecn("Flag Fija Tecn");
        proxyProperties.setWsHeadersBodyLanguage("en");
        proxyProperties.setWsHeadersApimAccept("Ws Headers Apim Accept");
        proxyProperties.setWsProxyCuatroMetodoObtenerPayloadUrl("https://example.org/example");
        proxyProperties.setFlagPrepagoAct("Flag Prepago Act");
        proxyProperties.setWsProxyDosMetodoMetodoDosNombre("Ws Proxy Dos Metodo Metodo Dos Nombre");
        proxyProperties.setWsProxyTresMetodoMetodoDosNombre("Ws Proxy Tres Metodo Metodo Dos Nombre");
        proxyProperties.setWsProxyDosMetodoMetodoDosTimeoutConnection("Ws Proxy Dos Metodo Metodo Dos Timeout Connection");
        proxyProperties.setWsProxyTresMetodoMetodoUnoTimoutRequest("Ws Proxy Tres Metodo Metodo Uno Timout Request");
        proxyProperties.setWsProxyDosMetodoMetodoDosUrl("https://example.org/example");
        proxyProperties.setWsHeadersBodyWsIp("Not all who wander are lost");
        proxyProperties.setWsProxyTresMetodoMetodoDosTimoutRequest("Ws Proxy Tres Metodo Metodo Dos Timout Request");
        proxyProperties.setWsProxyCuatroMetodoObtenerPayloadNombre("Ws Proxy Cuatro Metodo Obtener Payload Nombre");
        proxyProperties
                .setWsProxyCuatroMetodoObtenerPayloadTimoutRequest("Ws Proxy Cuatro Metodo Obtener Payload Timout Request");
        proxyProperties.setWsProxyDosMetodoMetodoUnoUrl("https://example.org/example");
        proxyProperties.setWsProxyCuatroMetodoObtenerPayloadTimeoutConnection(
                "Ws Proxy Cuatro Metodo Obtener Payload Timeout Connection");

        HashMap hashMap = new HashMap();
        hashMap.put((String) Constantes.JWT_TIPO_DOC, "foo");
        hashMap.put((String) Constantes.JWT_NUM_DOC, "foo");
        MessageRequest messageRequest = Utilitarios.requestObtenerListaLineas(proxyProperties, hashMap).getMessageRequest();
        Body body = messageRequest.getBody();
        assertEquals("foo", body.getTipoDocumento());
        assertEquals("foo", body.getNumeroDocumento());
        HeaderRequest headerRequest = messageRequest.getHeader().getHeaderRequest();
        assertEquals("Not all who wander are lost", headerRequest.getModulo());
        assertEquals("en", headerRequest.getLanguage());
        assertEquals("Not all who wander are lost", headerRequest.getDispositivo());
        assertEquals("GB", headerRequest.getCountry());
        assertEquals("Not all who wander are lost", headerRequest.getConsumer());
        assertEquals("Not all who wander are lost", headerRequest.getWsIp());
        assertEquals("Not all who wander are lost", headerRequest.getOperation());
        assertEquals("Not all who wander are lost", headerRequest.getPid());
        assertEquals(Constantes.STRING_EMPTY, headerRequest.getTimestamp());
        assertEquals("42", headerRequest.getUserId());
        assertEquals("Not all who wander are lost", headerRequest.getMsgType());
        assertEquals("Not all who wander are lost", headerRequest.getSystem());
    }

    @Test
    public void testParseDateFormat() {
        assertEquals("2020-03-01", Utilitarios.parseDateFormat("2020-03-01"));
        assertEquals(Constantes.COMA, Utilitarios.parseDateFormat(Constantes.COMA));
    }

    @Test
    public void testCargarHeadersApimListarLineas() {
        ProxyProperties proxyProperties = new ProxyProperties();
        proxyProperties.setWsHeadersBodySystem("Not all who wander are lost");
        proxyProperties.setWsProxyDosMetodoMetodoUnoTimeoutConnection("Ws Proxy Dos Metodo Metodo Uno Timeout Connection");
        proxyProperties.setWsHeadersApimUserId("42");
        proxyProperties.setWsProxyTresMetodoMetodoDosUrl("https://example.org/example");
        proxyProperties.setWsHeadersBodyOperation("Not all who wander are lost");
        proxyProperties
                .setWsProxyTresMetodoMetodoDosTimeoutConnection("Ws Proxy Tres Metodo Metodo Dos Timeout Connection");
        proxyProperties.setWsProxyDosMetodoMetodoDosTimoutRequest("Ws Proxy Dos Metodo Metodo Dos Timout Request");
        proxyProperties
                .setWsProxyTresMetodoMetodoUnoTimeoutConnection("Ws Proxy Tres Metodo Metodo Uno Timeout Connection");
        proxyProperties.setTipoClienteMasivo("Tipo Cliente Masivo");
        proxyProperties.setWsHeadersBodyMsgType("Not all who wander are lost");
        proxyProperties.setWsProxyDosNombre("Ws Proxy Dos Nombre");
        proxyProperties.setWsHeadersBodyDispositivo("Not all who wander are lost");
        proxyProperties.setWsProxyTresNombre("Ws Proxy Tres Nombre");
        proxyProperties.setWsProxyTresMetodoMetodoUnoUrl("https://example.org/example");
        proxyProperties.setFlagFijaServ("Flag Fija Serv");
        proxyProperties.setWsProxyDosMetodoMetodoUnoNombre("Ws Proxy Dos Metodo Metodo Uno Nombre");
        proxyProperties.setFlagPostpagoAct("Flag Postpago Act");
        proxyProperties.setFlagFijaAct("Flag Fija Act");
        proxyProperties.setFlagPostpagoTecn("Flag Postpago Tecn");
        proxyProperties.setWsProxyDosMetodoMetodoUnoTimoutRequest("Ws Proxy Dos Metodo Metodo Uno Timout Request");
        proxyProperties.setWsHeadersBodyTimestamp("Not all who wander are lost");
        proxyProperties.setWsProxyTresMetodoMetodoUnoNombre("Ws Proxy Tres Metodo Metodo Uno Nombre");
        proxyProperties.setWsHeadersBodyCountry("GB");
        proxyProperties.setWsHeadersBodyConsumer("Not all who wander are lost");
        proxyProperties.setFlagPrepagoTecn("Flag Prepago Tecn");
        proxyProperties.setWsHeadersBodyModulo("Not all who wander are lost");
        proxyProperties.setWsHeadersBodyUserId("42");
        proxyProperties.setWsProxyCuatroNombre("Ws Proxy Cuatro Nombre");
        proxyProperties.setFlagPrepagoServ("Flag Prepago Serv");
        proxyProperties.setFlagPostpagoServ("Flag Postpago Serv");
        proxyProperties.setWsHeadersBodyPid("Not all who wander are lost");
        proxyProperties.setWsHeadersApimTimestamp("42");
        proxyProperties.setFlagFijaTecn("Flag Fija Tecn");
        proxyProperties.setWsHeadersBodyLanguage("en");
        proxyProperties.setWsHeadersApimAccept("Ws Headers Apim Accept");
        proxyProperties.setWsProxyCuatroMetodoObtenerPayloadUrl("https://example.org/example");
        proxyProperties.setFlagPrepagoAct("Flag Prepago Act");
        proxyProperties.setWsProxyDosMetodoMetodoDosNombre("Ws Proxy Dos Metodo Metodo Dos Nombre");
        proxyProperties.setWsProxyTresMetodoMetodoDosNombre("Ws Proxy Tres Metodo Metodo Dos Nombre");
        proxyProperties.setWsProxyDosMetodoMetodoDosTimeoutConnection("Ws Proxy Dos Metodo Metodo Dos Timeout Connection");
        proxyProperties.setWsProxyTresMetodoMetodoUnoTimoutRequest("Ws Proxy Tres Metodo Metodo Uno Timout Request");
        proxyProperties.setWsProxyDosMetodoMetodoDosUrl("https://example.org/example");
        proxyProperties.setWsHeadersBodyWsIp("Not all who wander are lost");
        proxyProperties.setWsProxyTresMetodoMetodoDosTimoutRequest("Ws Proxy Tres Metodo Metodo Dos Timout Request");
        proxyProperties.setWsProxyCuatroMetodoObtenerPayloadNombre("Ws Proxy Cuatro Metodo Obtener Payload Nombre");
        proxyProperties
                .setWsProxyCuatroMetodoObtenerPayloadTimoutRequest("Ws Proxy Cuatro Metodo Obtener Payload Timout Request");
        proxyProperties.setWsProxyDosMetodoMetodoUnoUrl("https://example.org/example");
        proxyProperties.setWsProxyCuatroMetodoObtenerPayloadTimeoutConnection(
                "Ws Proxy Cuatro Metodo Obtener Payload Timeout Connection");
        HttpHeaders actualCargarHeadersApimListarLineasResult = Utilitarios.cargarHeadersApimListarLineas("ABC123",
                proxyProperties, "Id Transaccion");
        assertEquals(6, actualCargarHeadersApimListarLineasResult.size());
        List<String> getResult = actualCargarHeadersApimListarLineasResult.get(Constantes.ACCESS_TOKEN);
        assertEquals(1, getResult.size());
        assertEquals("ABC123", getResult.get(0));
        List<String> getResult1 = actualCargarHeadersApimListarLineasResult.get(HttpHeaders.CONTENT_TYPE);
        assertEquals(1, getResult1.size());
        assertEquals("application/json", getResult1.get(0));
        List<String> getResult2 = actualCargarHeadersApimListarLineasResult.get(Constantes.HEADER_TIMESTAMP);
        assertEquals(1, getResult2.size());
        assertEquals("42.000Z", getResult2.get(0));
        List<String> getResult3 = actualCargarHeadersApimListarLineasResult.get(Constantes.HEADER_USER_ID);
        assertEquals(1, getResult3.size());
        assertEquals("42", getResult3.get(0));
        List<String> getResult4 = actualCargarHeadersApimListarLineasResult.get(HttpHeaders.ACCEPT);
        assertEquals(1, getResult4.size());
        assertEquals("Ws Headers Apim Accept", getResult4.get(0));
        List<String> getResult5 = actualCargarHeadersApimListarLineasResult.get(Constantes.JWT_IDTRANSACCION);
        assertEquals(1, getResult5.size());
        assertEquals("Id Transaccion", getResult5.get(0));
    }

    @Test
    public void testRegistroLogRequestInterno() {
        // TODO: This test is incomplete.
        //   Reason: No meaningful assertions found.
        //   Diffblue Cover was unable to create an assertion.
        //   Make sure that fields modified by registroLogRequestInterno(HttpHeaders, Object, String)
        //   have package-private, protected, or public getters.
        //   See https://diff.blue/R004 to resolve this issue.

        Utilitarios.registroLogRequestInterno(new HttpHeaders(), "Body", "Msj Transaccion");
    }

    @Test
    public void testRegistroLogRequestInterno2() {
        // TODO: This test is incomplete.
        //   Reason: No meaningful assertions found.
        //   Diffblue Cover was unable to create an assertion.
        //   Make sure that fields modified by registroLogRequestInterno(HttpHeaders, Object, String)
        //   have package-private, protected, or public getters.
        //   See https://diff.blue/R004 to resolve this issue.

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.put("https://example.org/example", new ArrayList<String>());
        Utilitarios.registroLogRequestInterno(httpHeaders, "Body", "Msj Transaccion");
    }

    @Test
    public void testRegistroLogRequestInterno3() {
        // TODO: This test is incomplete.
        //   Reason: No meaningful assertions found.
        //   Diffblue Cover was unable to create an assertion.
        //   Make sure that fields modified by registroLogRequestInterno(HttpHeaders, Object, String)
        //   have package-private, protected, or public getters.
        //   See https://diff.blue/R004 to resolve this issue.

        Utilitarios.registroLogRequestInterno(new HttpHeaders(), 0, "Msj Transaccion");
    }

    @Test
    public void testRegistroLogRequestInterno4() {
        // TODO: This test is incomplete.
        //   Reason: No meaningful assertions found.
        //   Diffblue Cover was unable to create an assertion.
        //   Make sure that fields modified by registroLogRequestInterno(HttpHeaders, Object, String)
        //   have package-private, protected, or public getters.
        //   See https://diff.blue/R004 to resolve this issue.

        Utilitarios.registroLogRequestInterno(new HttpHeaders(), Constantes.STRING_EMPTY, "Msj Transaccion");
    }

    @Test
    public void testRegistroLogResponseInterno() {
        // TODO: This test is incomplete.
        //   Reason: No meaningful assertions found.
        //   Diffblue Cover was unable to create an assertion.
        //   Make sure that fields modified by registroLogResponseInterno(ResponseEntity, String)
        //   have package-private, protected, or public getters.
        //   See https://diff.blue/R004 to resolve this issue.

        Utilitarios.registroLogResponseInterno(new ResponseEntity<String>(HttpStatus.CONTINUE), "Msj Transaccion2");
    }

    @Test
    public void testRegistroLogResponseInterno2() {
        ResponseEntity<String> responseEntity = (ResponseEntity<String>) mock(ResponseEntity.class);
        when(responseEntity.getStatusCode()).thenReturn(HttpStatus.CONTINUE);
        when(responseEntity.getBody()).thenReturn("Not all who wander are lost");
        when(responseEntity.getHeaders()).thenReturn(new HttpHeaders());
        Utilitarios.registroLogResponseInterno(responseEntity, "Msj Transaccion2");
        verify(responseEntity).getBody();
        verify(responseEntity).getHeaders();
        verify(responseEntity).getStatusCode();
    }

    @Test
    public void testRegistroLogResponseInterno3() {
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.put("https://example.org/example", new ArrayList<String>());
        ResponseEntity<String> responseEntity = (ResponseEntity<String>) mock(ResponseEntity.class);
        when(responseEntity.getStatusCode()).thenReturn(HttpStatus.CONTINUE);
        when(responseEntity.getBody()).thenReturn("Not all who wander are lost");
        when(responseEntity.getHeaders()).thenReturn(httpHeaders);
        Utilitarios.registroLogResponseInterno(responseEntity, "Msj Transaccion2");
        verify(responseEntity).getBody();
        verify(responseEntity).getHeaders();
        verify(responseEntity).getStatusCode();
    }

    @Test
    public void testRegistroLogResponseInterno4() {
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.add("https://example.org/example", "42");
        ResponseEntity<String> responseEntity = (ResponseEntity<String>) mock(ResponseEntity.class);
        when(responseEntity.getStatusCode()).thenReturn(HttpStatus.CONTINUE);
        when(responseEntity.getBody()).thenReturn("Not all who wander are lost");
        when(responseEntity.getHeaders()).thenReturn(httpHeaders);
        Utilitarios.registroLogResponseInterno(responseEntity, "Msj Transaccion2");
        verify(responseEntity).getBody();
        verify(responseEntity).getHeaders();
        verify(responseEntity).getStatusCode();
    }

    @Test
    public void testRegistroLogResponseInterno5() {
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.add("https://example.org/example", "42");
        httpHeaders.add("https://example.org/example", "42");
        ResponseEntity<String> responseEntity = (ResponseEntity<String>) mock(ResponseEntity.class);
        when(responseEntity.getStatusCode()).thenReturn(HttpStatus.CONTINUE);
        when(responseEntity.getBody()).thenReturn("Not all who wander are lost");
        when(responseEntity.getHeaders()).thenReturn(httpHeaders);
        Utilitarios.registroLogResponseInterno(responseEntity, "Msj Transaccion2");
        verify(responseEntity).getBody();
        verify(responseEntity).getHeaders();
        verify(responseEntity).getStatusCode();
    }

    @Test
    public void testRegistroLogResponseInterno6() {
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.add("https://example.org/example", "42");
        httpHeaders.add(Constantes.LOG_DATOS_STATUS, "42");
        ResponseEntity<String> responseEntity = (ResponseEntity<String>) mock(ResponseEntity.class);
        when(responseEntity.getStatusCode()).thenReturn(HttpStatus.CONTINUE);
        when(responseEntity.getBody()).thenReturn("Not all who wander are lost");
        when(responseEntity.getHeaders()).thenReturn(httpHeaders);
        Utilitarios.registroLogResponseInterno(responseEntity, "Msj Transaccion2");
        verify(responseEntity).getBody();
        verify(responseEntity).getHeaders();
        verify(responseEntity).getStatusCode();
    }

    @Test
    public void testRegistroLogResponseInterno7() {
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.add("https://example.org/example", "42");
        httpHeaders.add("\"", "42");
        ResponseEntity<String> responseEntity = (ResponseEntity<String>) mock(ResponseEntity.class);
        when(responseEntity.getStatusCode()).thenReturn(HttpStatus.CONTINUE);
        when(responseEntity.getBody()).thenReturn("Not all who wander are lost");
        when(responseEntity.getHeaders()).thenReturn(httpHeaders);
        Utilitarios.registroLogResponseInterno(responseEntity, "Msj Transaccion2");
        verify(responseEntity).getBody();
        verify(responseEntity).getHeaders();
        verify(responseEntity).getStatusCode();
    }

    @Test
    public void testCheck() {
        assertFalse(Utilitarios.check(new String[]{"Arr"}, "42"));
        assertTrue(Utilitarios.check(new String[]{"42"}, "42"));
    }

    @Test
    public void testValidatorSucursal() {
        assertFalse(Utilitarios.validatorSucursal("Flgactivo", new Sucursal(), "Condicion"));
        assertFalse(Utilitarios.validatorSucursal(Constantes.ERROR_CODE_TIMEOUT,
                new Sucursal("42", "42", "Customer CCLDB", "Alias", "Nombre Plan", "Nombre Paquete", "Id Tipo", "Tipo",
                        "Plataforma", "Id Categoria", "Categoria", "Tecnologia", "Tecnologia Servicio", "Telefono", "Cargo Fijo",
                        "Ciclo Facturacion", "Direccion", "Tipo Cliente", true, true, new ArrayList<DetalleSucursal>(), "4447", "49354367"),
                "Condicion"));
    }

    @Test
    public void testValidatorSucursal2() {
        Sucursal sucursal = mock(Sucursal.class);
        when(sucursal.getTipoCliente()).thenReturn("Tipo Cliente");
        assertFalse(Utilitarios.validatorSucursal(Constantes.ERROR_CODE_TIMEOUT, sucursal, "Condicion"));
        verify(sucursal).getTipoCliente();
    }

    @Test
    public void testValidatorSucursal3() {
        Sucursal sucursal = mock(Sucursal.class);
        when(sucursal.getTipoCliente()).thenReturn("Condicion");
        assertTrue(Utilitarios.validatorSucursal(Constantes.ERROR_CODE_TIMEOUT, sucursal, "Condicion"));
        verify(sucursal).getTipoCliente();
    }
}

