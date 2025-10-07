package pe.com.claro.miclaro.mfosiptel.productos.util.client;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Answers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import pe.com.claro.miclaro.mfosiptel.productos.cfg.ApplicationProperties;
import pe.com.claro.miclaro.mfosiptel.productos.cfg.ProxyProperties;
import pe.com.claro.miclaro.mfosiptel.productos.client.HashSessionProxyImp;
import pe.com.claro.miclaro.mfosiptel.productos.exception.BaseException;
import pe.com.claro.miclaro.mfosiptel.productos.model.RequestRedis;
import pe.com.claro.miclaro.mfosiptel.productos.model.ResponseRedis;
import pe.com.claro.miclaro.mfosiptel.productos.util.util.Util;

@ExtendWith(MockitoExtension.class)
class HashSessionProxyImplTest {

  @InjectMocks
  private HashSessionProxyImp hashSessionProxyImp;
  private HttpHeaders headers;
  private String body;

  @Spy
  private ProxyProperties proxyProperties;

  @Spy
  private ApplicationProperties properties;

  @Mock
  private ResponseEntity<String> responseEntity;

  @Mock(answer = Answers.RETURNS_MOCKS)
  private RestTemplateBuilder restTemplateBuilder;

  @Mock
  private RestTemplate restTemplate;

  @BeforeEach
  public void setUp() {
    headers = Util.buildHeader();

    lenient().when(restTemplateBuilder.requestFactory(any(HttpComponentsClientHttpRequestFactory.class)))
      .thenReturn(restTemplateBuilder);
    lenient().when(restTemplateBuilder.additionalMessageConverters(any(StringHttpMessageConverter.class)))
      .thenReturn(restTemplateBuilder);
    lenient().when(restTemplateBuilder.build()).thenReturn(restTemplate);

    proxyProperties.wsProxyTresNombre = "hash-session";
    proxyProperties.wsProxyTresMetodoMetodoDosNombre = "consultarRedis";
    proxyProperties.wsProxyTresMetodoMetodoDosTimeoutConnection = "1000";
    proxyProperties.wsProxyTresMetodoMetodoDosTimoutRequest = "1000";
    proxyProperties.wsProxyTresMetodoMetodoDosUrl = "http://172.17.0.1:8090/api/session/hash/{idTransaccion}";
    proxyProperties.wsProxyTresMetodoMetodoUnoNombre = "hashsession";
    proxyProperties.wsProxyTresMetodoMetodoUnoTimeoutConnection = "1000";
    proxyProperties.wsProxyTresMetodoMetodoUnoTimoutRequest = "1000";
    proxyProperties.wsProxyTresMetodoMetodoUnoUrl = "http://172.17.0.1:8090/api/session/hash/";
  }

  @Test
  @DisplayName("Return success when call adicionarProducto")
  void returnSuccessWhenCallAdicionarProducto() throws BaseException {
    // Arrange
    RequestRedis request = new RequestRedis();
    request.setAccess_token("Token");

    body = "{\r\n" + "    \"MessageResponse\": {\r\n" + "        \"Header\": {\r\n"
      + "            \"HeaderResponse\": {\r\n"
      + "                \"timestamp\": \"Thu, 21 Mar 2024 21:41:40\",\r\n"
      + "                \"varArg\": \"\",\r\n" + "                \"status\": {\r\n"
      + "                    \"type\": \"0\",\r\n" + "                    \"code\": \"0\",\r\n"
      + "                    \"message\": \"EJECUCIÓN CON ÉXITO\",\r\n"
      + "                    \"msgid\": \"72c912b2-f0e8-4b80-ba53-a4f707574ba0\"\r\n"
      + "                }\r\n" + "            }\r\n" + "        },\r\n" + "        \"Body\": {\r\n"
      + "            \"idRespuesta\": \"-2\",\r\n"
      + "            \"mensaje\": \"El request no cuenta con la estructura correcta\",\r\n"
      + "            \"transactionId\": \"\"\r\n" + "        }\r\n" + "    }\r\n" + "}";

    when(responseEntity.getHeaders()).thenReturn(headers);
    when(responseEntity.getBody()).thenReturn(body);

    lenient().when(restTemplate.postForEntity(any(String.class), any(HttpEntity.class),
      any(Class.class))).thenReturn(responseEntity);

    // Act
    ResponseRedis response = hashSessionProxyImp.adicionarProducto("123", request);

    // Assert
    Assertions.assertNotNull(response);
  }

  @Test
  @DisplayName("Throw when call methods with ResourceAccessException")
  void throwWhenCallMethodsWithResourceAccessException() {
    // Arrange
    RequestRedis request = new RequestRedis();
    request.setAccess_token("Token");

    properties.fallasCodigoIdt1 = "-1";
    properties.fallasMensajeIdt1 = "Error de timeout en el insumo [$e] causado por :$c";

    ResourceAccessException errorException = new ResourceAccessException("Error Message");
    lenient().when(restTemplate.exchange(any(String.class), any(HttpMethod.class), any(HttpEntity.class),
      any(Class.class))).thenThrow(errorException);
    lenient().when(restTemplate.postForEntity(any(String.class), any(HttpEntity.class), any(Class.class)))
      .thenThrow(errorException);

    // Assert & Act
    Assertions.assertThrows(BaseException.class, () ->
      hashSessionProxyImp.obtenerRedis(headers, "123"));
    Assertions.assertThrows(BaseException.class, () ->
      hashSessionProxyImp.adicionarProducto("123", request));
  }

}
