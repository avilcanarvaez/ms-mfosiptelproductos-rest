package pe.com.claro.miclaro.mfosiptel.productos.util;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.Test;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import pe.com.claro.miclaro.mfosiptel.productos.cfg.ApplicationProperties;
import pe.com.claro.miclaro.mfosiptel.productos.model.AuditResponse;

public class UtilsTest {
    @Test
    public void testGetZonedDate() {
        // TODO: This test is incomplete.
        //   Reason: No meaningful assertions found.
        //   Diffblue Cover was unable to create an assertion.
        //   Make sure that fields modified by getZonedDate()
        //   have package-private, protected, or public getters.
        //   See https://diff.blue/R004 to resolve this issue.

        Utils.getZonedDate();
    }

    @Test
    public void testValidaParametrosHeader() {
        assertTrue(Utils.validaParametrosHeader(new HttpHeaders()));
    }

    @Test
    public void testValidaParametrosHeader2() {
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.put("https://example.org/example", new ArrayList<String>());
        assertTrue(Utils.validaParametrosHeader(httpHeaders));
    }

    @Test
    public void testValidaParametrosHeader3() {
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.put("Key", new ArrayList<String>());
        assertTrue(Utils.validaParametrosHeader(httpHeaders));
    }

    @Test
    public void testValidaParametrosHeader4() {
        ArrayList<String> stringList = new ArrayList<String>();
        stringList.add(Constantes.JWT_IDTRANSACCION);

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.put(Constantes.JWT_IDTRANSACCION, stringList);
        assertTrue(Utils.validaParametrosHeader(httpHeaders));
    }

    @Test
    public void testValidaParametrosHeader5() {
        ArrayList<String> stringList = new ArrayList<String>();
        stringList.add(Constantes.STRING_EMPTY);

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.put(Constantes.JWT_IDTRANSACCION, stringList);
        assertTrue(Utils.validaParametrosHeader(httpHeaders));
    }

    @Test
    public void testValidarVacioObjecto() {
        assertFalse(Utils.validarVacioObjecto("Objeto"));
    }

    @Test
    public void testParseDateFormat() {
        assertEquals("2020-03-01", Utils.parseDateFormat("2020-03-01"));
        assertEquals("42", Utils.parseDateFormat("42"));
    }

    @Test
    public void testRegistroAuditoriaResponse() {
        Exception e = new Exception("foo");

        ApplicationProperties applicationProperties = new ApplicationProperties();
        applicationProperties.setFallasMensajeIdf0("Fallas Mensaje Idf0");
        applicationProperties.setFallasCodigoIdt1("Fallas Codigo Idt1");
        applicationProperties.setFallasCodigoIdt2("Fallas Codigo Idt2");
        applicationProperties.setFallasCodigoIdt3("Fallas Codigo Idt3");
        applicationProperties.setFallasMensajeIdt6("Fallas Mensaje Idt6");
        applicationProperties.setFallasCodigoIdt4("Fallas Codigo Idt4");
        applicationProperties.setFallasCodigoIdt5("Fallas Codigo Idt5");
        applicationProperties.setFallasCodigoIdt6("Fallas Codigo Idt6");
        applicationProperties.setFallasMensajeIdt3("Fallas Mensaje Idt3");
        applicationProperties.setMicroservicioName("Microservicio Name");
        applicationProperties.setMicroservicioComponente("Microservicio Componente");
        applicationProperties.setFallasMensajeIdt2("Fallas Mensaje Idt2");
        applicationProperties.setFallasMensajeIdt5("Fallas Mensaje Idt5");
        applicationProperties.setFallasMensajeIdt4("Fallas Mensaje Idt4");
        applicationProperties.setMicroservicioMetodoConsultarProductos("Microservicio Metodo Consultar Productos");
        applicationProperties.setFallasMensajeIdt1("Fallas Mensaje Idt1");
        applicationProperties.setFallasCodigoIdf0("Fallas Codigo Idf0");
        AuditResponse actualRegistroAuditoriaResponseResult = Utils.registroAuditoriaResponse(e, applicationProperties,
                new HttpHeaders(), "Metodo", "Servicio");
        assertEquals("Fallas Codigo Idt3", actualRegistroAuditoriaResponseResult.getCodigoRespuesta());
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, actualRegistroAuditoriaResponseResult.getStatus());
        assertEquals("Servicio", actualRegistroAuditoriaResponseResult.getServicio());
        assertEquals("Metodo", actualRegistroAuditoriaResponseResult.getMetodo());
        assertEquals(Constantes.STRING_EMPTY, actualRegistroAuditoriaResponseResult.getIdTransaccion());
        assertEquals("Fallas Mensaje Idt3", actualRegistroAuditoriaResponseResult.getDescripcionRespuesta());
    }

    @Test
    public void testRegistroAuditoriaResponse2() {
        Exception e = new Exception((String) null);

        ApplicationProperties applicationProperties = new ApplicationProperties();
        applicationProperties.setFallasMensajeIdf0("Fallas Mensaje Idf0");
        applicationProperties.setFallasCodigoIdt1("Fallas Codigo Idt1");
        applicationProperties.setFallasCodigoIdt2("Fallas Codigo Idt2");
        applicationProperties.setFallasCodigoIdt3("Fallas Codigo Idt3");
        applicationProperties.setFallasMensajeIdt6("Fallas Mensaje Idt6");
        applicationProperties.setFallasCodigoIdt4("Fallas Codigo Idt4");
        applicationProperties.setFallasCodigoIdt5("Fallas Codigo Idt5");
        applicationProperties.setFallasCodigoIdt6("Fallas Codigo Idt6");
        applicationProperties.setFallasMensajeIdt3("Fallas Mensaje Idt3");
        applicationProperties.setMicroservicioName("Microservicio Name");
        applicationProperties.setMicroservicioComponente("Microservicio Componente");
        applicationProperties.setFallasMensajeIdt2("Fallas Mensaje Idt2");
        applicationProperties.setFallasMensajeIdt5("Fallas Mensaje Idt5");
        applicationProperties.setFallasMensajeIdt4("Fallas Mensaje Idt4");
        applicationProperties.setMicroservicioMetodoConsultarProductos("Microservicio Metodo Consultar Productos");
        applicationProperties.setFallasMensajeIdt1("Fallas Mensaje Idt1");
        applicationProperties.setFallasCodigoIdf0("Fallas Codigo Idf0");
        AuditResponse actualRegistroAuditoriaResponseResult = Utils.registroAuditoriaResponse(e, applicationProperties,
                new HttpHeaders(), "Metodo", "Servicio");
        assertEquals("Fallas Codigo Idt3", actualRegistroAuditoriaResponseResult.getCodigoRespuesta());
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, actualRegistroAuditoriaResponseResult.getStatus());
        assertEquals("Servicio", actualRegistroAuditoriaResponseResult.getServicio());
        assertEquals("Metodo", actualRegistroAuditoriaResponseResult.getMetodo());
        assertEquals(Constantes.STRING_EMPTY, actualRegistroAuditoriaResponseResult.getIdTransaccion());
        assertEquals("Fallas Mensaje Idt3", actualRegistroAuditoriaResponseResult.getDescripcionRespuesta());
    }

    @Test
    public void testRegistroLogResponseInterno() {
        // TODO: This test is incomplete.
        //   Reason: No meaningful assertions found.
        //   Diffblue Cover was unable to create an assertion.
        //   Make sure that fields modified by registroLogResponseInterno(ResponseEntity, String)
        //   have package-private, protected, or public getters.
        //   See https://diff.blue/R004 to resolve this issue.

        Utils.registroLogResponseInterno(new ResponseEntity<String>(HttpStatus.CONTINUE), "Msj Transaccion2");
    }

    @Test
    public void testRegistroLogResponseInterno2() {
        // TODO: This test is incomplete.
        //   Reason: No meaningful assertions found.
        //   Diffblue Cover was unable to create an assertion.
        //   Make sure that fields modified by registroLogResponseInterno(ResponseEntity, String)
        //   have package-private, protected, or public getters.
        //   See https://diff.blue/R004 to resolve this issue.

        Utils.registroLogResponseInterno(new ResponseEntity<String>("Not all who wander are lost", HttpStatus.CONTINUE),
                "Msj Transaccion2");
    }

    @Test
    public void testRegistroLogResponseInterno3() {
        ResponseEntity<String> responseEntity = (ResponseEntity<String>) mock(ResponseEntity.class);
        when(responseEntity.getStatusCode()).thenReturn(HttpStatus.CONTINUE);
        when(responseEntity.getBody()).thenReturn("Not all who wander are lost");
        when(responseEntity.getHeaders()).thenReturn(new HttpHeaders());
        Utils.registroLogResponseInterno(responseEntity, "Msj Transaccion2");
        verify(responseEntity).getBody();
        verify(responseEntity).getHeaders();
        verify(responseEntity).getStatusCode();
    }

    @Test
    public void testRegistroLogResponseInterno4() {
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.put("https://example.org/example", new ArrayList<String>());
        ResponseEntity<String> responseEntity = (ResponseEntity<String>) mock(ResponseEntity.class);
        when(responseEntity.getStatusCode()).thenReturn(HttpStatus.CONTINUE);
        when(responseEntity.getBody()).thenReturn("Not all who wander are lost");
        when(responseEntity.getHeaders()).thenReturn(httpHeaders);
        Utils.registroLogResponseInterno(responseEntity, "Msj Transaccion2");
        verify(responseEntity).getBody();
        verify(responseEntity).getHeaders();
        verify(responseEntity).getStatusCode();
    }

    @Test
    public void testRegistroLogResponseInterno5() {
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.add("https://example.org/example", "42");
        ResponseEntity<String> responseEntity = (ResponseEntity<String>) mock(ResponseEntity.class);
        when(responseEntity.getStatusCode()).thenReturn(HttpStatus.CONTINUE);
        when(responseEntity.getBody()).thenReturn("Not all who wander are lost");
        when(responseEntity.getHeaders()).thenReturn(httpHeaders);
        Utils.registroLogResponseInterno(responseEntity, "Msj Transaccion2");
        verify(responseEntity).getBody();
        verify(responseEntity).getHeaders();
        verify(responseEntity).getStatusCode();
    }

    @Test
    public void testRegistroLogResponseInterno6() {
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.add("https://example.org/example", "42");
        httpHeaders.add("https://example.org/example", "42");
        ResponseEntity<String> responseEntity = (ResponseEntity<String>) mock(ResponseEntity.class);
        when(responseEntity.getStatusCode()).thenReturn(HttpStatus.CONTINUE);
        when(responseEntity.getBody()).thenReturn("Not all who wander are lost");
        when(responseEntity.getHeaders()).thenReturn(httpHeaders);
        Utils.registroLogResponseInterno(responseEntity, "Msj Transaccion2");
        verify(responseEntity).getBody();
        verify(responseEntity).getHeaders();
        verify(responseEntity).getStatusCode();
    }

    @Test
    public void testRegistroLogResponseInterno7() {
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.add("https://example.org/example", "42");
        httpHeaders.add(Constantes.LOG_DATOS_STATUS, "42");
        ResponseEntity<String> responseEntity = (ResponseEntity<String>) mock(ResponseEntity.class);
        when(responseEntity.getStatusCode()).thenReturn(HttpStatus.CONTINUE);
        when(responseEntity.getBody()).thenReturn("Not all who wander are lost");
        when(responseEntity.getHeaders()).thenReturn(httpHeaders);
        Utils.registroLogResponseInterno(responseEntity, "Msj Transaccion2");
        verify(responseEntity).getBody();
        verify(responseEntity).getHeaders();
        verify(responseEntity).getStatusCode();
    }

    @Test
    public void testCargarCabeceraAPIMToken() {
        HttpHeaders actualCargarCabeceraAPIMTokenResult = Utils.cargarCabeceraAPIMToken("ABC123",
                "Id Transaccion");
        assertEquals(4, actualCargarCabeceraAPIMTokenResult.size());
        List<String> getResult = actualCargarCabeceraAPIMTokenResult.get(Constantes.HEADER_TIMESTAMP);
        assertEquals(1, getResult.size());
        assertEquals(Constantes.STRING_EMPTY, getResult.get(0));
        List<String> getResult1 = actualCargarCabeceraAPIMTokenResult.get(HttpHeaders.CONTENT_TYPE);
        assertEquals(1, getResult1.size());
        assertEquals("application/json", getResult1.get(0));
        List<String> getResult2 = actualCargarCabeceraAPIMTokenResult.get(Constantes.ACCESS_TOKEN);
        assertEquals(1, getResult2.size());
        assertEquals("ABC123", getResult2.get(0));
        List<String> getResult3 = actualCargarCabeceraAPIMTokenResult.get(Constantes.JWT_IDTRANSACCION);
        assertEquals(1, getResult3.size());
        assertEquals("Id Transaccion", getResult3.get(0));
    }

    @Test
    public void testRegistroLogRequestInterno() {
        // TODO: This test is incomplete.
        //   Reason: No meaningful assertions found.
        //   Diffblue Cover was unable to create an assertion.
        //   Make sure that fields modified by registroLogRequestInterno(HttpHeaders, Object, String)
        //   have package-private, protected, or public getters.
        //   See https://diff.blue/R004 to resolve this issue.

        Utils.registroLogRequestInterno(new HttpHeaders(), "Body", "Msj Transaccion");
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
        Utils.registroLogRequestInterno(httpHeaders, "Body", "Msj Transaccion");
    }

    @Test
    public void testRegistroLogRequestInterno3() {
        // TODO: This test is incomplete.
        //   Reason: No meaningful assertions found.
        //   Diffblue Cover was unable to create an assertion.
        //   Make sure that fields modified by registroLogRequestInterno(HttpHeaders, Object, String)
        //   have package-private, protected, or public getters.
        //   See https://diff.blue/R004 to resolve this issue.

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.add("https://example.org/example", "42");
        Utils.registroLogRequestInterno(httpHeaders, "Body", "Msj Transaccion");
    }

    @Test
    public void testRegistroLogRequestInterno4() {
        // TODO: This test is incomplete.
        //   Reason: No meaningful assertions found.
        //   Diffblue Cover was unable to create an assertion.
        //   Make sure that fields modified by registroLogRequestInterno(HttpHeaders, Object, String)
        //   have package-private, protected, or public getters.
        //   See https://diff.blue/R004 to resolve this issue.

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.put("\"", new ArrayList<String>());
        Utils.registroLogRequestInterno(httpHeaders, "Body", "Msj Transaccion");
    }

    @Test
    public void testRegistroLogRequestInterno5() {
        // TODO: This test is incomplete.
        //   Reason: No meaningful assertions found.
        //   Diffblue Cover was unable to create an assertion.
        //   Make sure that fields modified by registroLogRequestInterno(HttpHeaders, Object, String)
        //   have package-private, protected, or public getters.
        //   See https://diff.blue/R004 to resolve this issue.

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.add("https://example.org/example", "42");
        httpHeaders.add("https://example.org/example", "42");
        Utils.registroLogRequestInterno(httpHeaders, "Body", "Msj Transaccion");
    }

    @Test
    public void testRegistroLogRequestInterno6() {
        // TODO: This test is incomplete.
        //   Reason: No meaningful assertions found.
        //   Diffblue Cover was unable to create an assertion.
        //   Make sure that fields modified by registroLogRequestInterno(HttpHeaders, Object, String)
        //   have package-private, protected, or public getters.
        //   See https://diff.blue/R004 to resolve this issue.

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.put("Key", new ArrayList<String>());
        httpHeaders.put("https://example.org/example", new ArrayList<String>());
        Utils.registroLogRequestInterno(httpHeaders, "Body", "Msj Transaccion");
    }

    @Test
    public void testRegistroLogRequestInterno7() {
        // TODO: This test is incomplete.
        //   Reason: No meaningful assertions found.
        //   Diffblue Cover was unable to create an assertion.
        //   Make sure that fields modified by registroLogRequestInterno(HttpHeaders, Object, String)
        //   have package-private, protected, or public getters.
        //   See https://diff.blue/R004 to resolve this issue.

        Utils.registroLogRequestInterno(new HttpHeaders(), 0, "Msj Transaccion");
    }
}

