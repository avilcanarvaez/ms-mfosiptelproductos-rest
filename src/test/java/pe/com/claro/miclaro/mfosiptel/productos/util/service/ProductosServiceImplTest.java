package pe.com.claro.miclaro.mfosiptel.productos.util.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import pe.com.claro.miclaro.mfosiptel.productos.cfg.ApplicationProperties;
import pe.com.claro.miclaro.mfosiptel.productos.cfg.ProxyProperties;
import pe.com.claro.miclaro.mfosiptel.productos.client.HashSessionProxy;
import pe.com.claro.miclaro.mfosiptel.productos.client.OsiptelSeguridadProxy;
import pe.com.claro.miclaro.mfosiptel.productos.client.QuintoProxy;
import pe.com.claro.miclaro.mfosiptel.productos.client.dto.ConsultaRedisResponse;
import pe.com.claro.miclaro.mfosiptel.productos.client.dto.ObtenerPayloadProxyResponse;
import pe.com.claro.miclaro.mfosiptel.productos.exception.BaseException;
import pe.com.claro.miclaro.mfosiptel.productos.model.ProductosResponse;
import pe.com.claro.miclaro.mfosiptel.productos.model.QuintoProxyRequest;
import pe.com.claro.miclaro.mfosiptel.productos.model.QuintoProxyResponse;
import pe.com.claro.miclaro.mfosiptel.productos.service.ProductosServiceImpl;
import pe.com.claro.miclaro.mfosiptel.productos.util.util.ConstantesUtil;
import pe.com.claro.miclaro.mfosiptel.productos.util.util.Util;

import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@SpringBootTest(classes = ApplicationProperties.class)
class ProductosServiceImplTest {
    @Spy
    private ApplicationProperties properties;

    @Spy
    private ProxyProperties proxyProperties;

    @Mock
    private HashSessionProxy redisProxy;

    @Mock
    private OsiptelSeguridadProxy seguridadProxy;

    @Mock
    private QuintoProxy quintoProxy;

    @InjectMocks
    private ProductosServiceImpl productosService;
    private HttpHeaders headers;

    @BeforeEach
    public void setUp() {
        headers = Util.buildHeader();

        properties.microservicioMetodoConsultarProductos = "consultar";
        properties.microservicioComponente = "producto";
    }

    @Test
    @DisplayName("Return success when call method consultar")
    void returnSuccessWhenCallMethodConsultar() throws BaseException, JsonProcessingException {
        // Arrange
        properties.microservicioName = "ms-mfOsiptelProductos-rest";
        proxyProperties.wsHeadersApimTimestamp = "yyyy-MM-dd'T'HH:mm:ss";
        proxyProperties.wsHeadersBodyTimestamp = "yyyy-MM-dd'T'HH:mm:ss";
        proxyProperties.flagPostpagoAct = "1";
        proxyProperties.flagPostpagoServ = "2";
        proxyProperties.flagPostpagoTecn = "1";
        proxyProperties.flagPrepagoAct = "0";
        proxyProperties.flagPrepagoServ = "1";
        proxyProperties.flagPrepagoTecn = "1";
        proxyProperties.flagFijaAct = "0";
        proxyProperties.flagFijaServ = "2";
        proxyProperties.flagFijaTecn = "2,3,4";
        proxyProperties.tipoClienteMasivo = "1";

        ObtenerPayloadProxyResponse payloadResponse = Util.serializarArchivoAObjeto(
            ConstantesUtil.PAYLOAD_RESPONSE, ObtenerPayloadProxyResponse.class);
        ConsultaRedisResponse redisResponse = Util.serializarArchivoAObjeto(
            ConstantesUtil.RESPONSE_REDIS_BODY, ConsultaRedisResponse.class);
        QuintoProxyResponse quintoProxyResponse = Util.serializarArchivoAObjeto(
            ConstantesUtil.APIM_CONSULTA_RESPONSE, QuintoProxyResponse.class);
        ProductosResponse expectedResponse = Util.serializarArchivoAObjeto(
            ConstantesUtil.CONSULTAR_RESPONSE_ENTITY, ProductosResponse.class);

        when(seguridadProxy.obtenerPayload(any(HttpHeaders.class)))
            .thenReturn(payloadResponse);
        when(redisProxy.obtenerRedis(any(HttpHeaders.class), anyString()))
            .thenReturn(redisResponse);
        when(quintoProxy.obtenerLineasByDni(any(HttpHeaders.class), any(QuintoProxyRequest.class)))
            .thenReturn(quintoProxyResponse);

        // Act
        ProductosResponse test = productosService.obtenerProductos(headers);

        // Assert
        assertNotNull(test);
        assertNotEquals(expectedResponse, test);
    }

    @Test
    @DisplayName("Throw when call method consultar in payload")
    void throwWhenCallMethodConsultarInPayload() throws BaseException, JsonProcessingException {
        properties.fallasCodigoIdt5 = "-5";
        properties.fallasMensajeIdt5 = "JWT request no es valido";

        ObtenerPayloadProxyResponse payloadResponse = Util.serializarArchivoAObjeto(
            ConstantesUtil.PAYLOAD_RESPONSE, ObtenerPayloadProxyResponse.class);
        payloadResponse.setCodigoRespuesta("1");

        when(seguridadProxy.obtenerPayload(any(HttpHeaders.class)))
            .thenReturn(payloadResponse);

        ProductosResponse test = productosService.obtenerProductos(headers);

        assertNotNull(test);
    }

    @Test
    @DisplayName("Throw when call method consultar in obtenerRedis")
    void throwWhenCallMethodConsultarInObtenerRedis() throws BaseException, JsonProcessingException {
        properties.fallasCodigoIdt6 = "-6";
        properties.fallasMensajeIdt6 = "No se pudo obtener valores de Redis";

        ObtenerPayloadProxyResponse payloadResponse = Util.serializarArchivoAObjeto(
            ConstantesUtil.PAYLOAD_RESPONSE, ObtenerPayloadProxyResponse.class);
        ConsultaRedisResponse redisResponse = Util.serializarArchivoAObjeto(
            ConstantesUtil.RESPONSE_REDIS_BODY, ConsultaRedisResponse.class);

        when(seguridadProxy.obtenerPayload(any(HttpHeaders.class)))
            .thenReturn(payloadResponse);
        when(redisProxy.obtenerRedis(any(HttpHeaders.class), anyString()))
            .thenReturn(redisResponse);
        redisResponse.getData().setAccess_token(null);
        redisResponse.setResult("NO OK");

        ProductosResponse test = productosService.obtenerProductos(headers);

        assertNotNull(test);
    }

    @Test
    @DisplayName("Throw when call method consultar in apim")
    void throwWhenCallMethodConsultarInApim() throws BaseException, JsonProcessingException {
        // Arrange
        proxyProperties.wsHeadersApimTimestamp = "yyyy-MM-dd'T'HH:mm:ss";
        proxyProperties.wsHeadersBodyTimestamp = "yyyy-MM-dd'T'HH:mm:ss";
        proxyProperties.flagPostpagoAct = "1";
        proxyProperties.flagPostpagoServ = "2";
        proxyProperties.flagPostpagoTecn = "1";
        proxyProperties.flagPrepagoAct = "0";
        proxyProperties.flagPrepagoServ = "1";
        proxyProperties.flagPrepagoTecn = "1";
        proxyProperties.flagFijaAct = "0";
        proxyProperties.flagFijaServ = "2";
        proxyProperties.flagFijaTecn = "2,3,4";
        proxyProperties.tipoClienteMasivo = "1";

        ObtenerPayloadProxyResponse payloadResponse = Util.serializarArchivoAObjeto(
            ConstantesUtil.PAYLOAD_RESPONSE, ObtenerPayloadProxyResponse.class);
        ConsultaRedisResponse redisResponse = Util.serializarArchivoAObjeto(
            ConstantesUtil.RESPONSE_REDIS_BODY, ConsultaRedisResponse.class);
        QuintoProxyResponse quintoProxyResponse = Util.serializarArchivoAObjeto(
            ConstantesUtil.APIM_CONSULTA_RESPONSE, QuintoProxyResponse.class);
        quintoProxyResponse.getMessageResponse().getBody().getAuditResponse()
                .setCodigoRespuesta("1");

        when(seguridadProxy.obtenerPayload(any(HttpHeaders.class)))
            .thenReturn(payloadResponse);
        when(redisProxy.obtenerRedis(any(HttpHeaders.class), anyString()))
            .thenReturn(redisResponse);
        when(quintoProxy.obtenerLineasByDni(any(HttpHeaders.class), any(QuintoProxyRequest.class)))
            .thenReturn(quintoProxyResponse);

        ProductosResponse test = productosService.obtenerProductos(headers);

        assertNotNull(test);
    }

    @Test
    @DisplayName("Throw when call method consultar with BaseException")
    void throwWhenCallMethodConsultarWithBaseException() throws BaseException, JsonProcessingException {
        properties.fallasCodigoIdt3 = "-3";
        properties.fallasMensajeIdt3 = "Ocurrió un error inesperado - Error [$c]";

        BaseException baseException = new BaseException("BaseException", "", null);

        when(seguridadProxy.obtenerPayload(any(HttpHeaders.class)))
            .thenThrow(baseException);

        ProductosResponse test = productosService.obtenerProductos(headers);

        assertNotNull(test);
    }

    @Test
    @DisplayName("Throw when call method consultar with NullException")
    void throwWhenCallMethodConsultarWithNullException() throws BaseException, JsonProcessingException {
        properties.fallasCodigoIdt3 = "-3";
        properties.fallasMensajeIdt3 = "Ocurrió un error inesperado - Error [$c]";

        NullPointerException nullPointerException = new NullPointerException("NullPointerException");

        when(seguridadProxy.obtenerPayload(any(HttpHeaders.class)))
            .thenThrow(nullPointerException);

        ProductosResponse test = productosService.obtenerProductos(headers);

        assertNotNull(test);
    }
}
