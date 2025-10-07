package pe.com.claro.miclaro.mfosiptel.productos.util.controller;

import com.fasterxml.jackson.core.JsonProcessingException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;

import pe.com.claro.miclaro.mfosiptel.productos.controller.ProductosController;
import pe.com.claro.miclaro.mfosiptel.productos.exception.BaseException;
import pe.com.claro.miclaro.mfosiptel.productos.model.ProductosResponse;
import pe.com.claro.miclaro.mfosiptel.productos.service.ProductosService;
import pe.com.claro.miclaro.mfosiptel.productos.util.util.ConstantesUtil;
import pe.com.claro.miclaro.mfosiptel.productos.util.util.Util;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductosControllerTest {
    @Mock
    private ProductosService productosService;

    @InjectMocks
    private ProductosController productosController;
    private HttpHeaders headers;

    @BeforeEach
    public void init() { headers = Util.buildHeader(); }

    @Test
    @DisplayName("Return success when consultar method is called")
    void returnSuccessWhenConsultarMethodIsCalled() throws BaseException, JsonProcessingException {
        ResponseEntity<ProductosResponse> expected = Util.entityBuilder(
            Util.serializarArchivoAObjeto(ConstantesUtil.CONSULTAR_RESPONSE_ENTITY, ProductosResponse.class));

        when(productosService.obtenerProductos(headers)).thenReturn(
            Util.serializarArchivoAObjeto(ConstantesUtil.CONSULTAR_RESPONSE_ENTITY, ProductosResponse.class));

        ResponseEntity<ProductosResponse> test = productosController.consultarProductos(headers);

        assertThat(test).isEqualToComparingFieldByFieldRecursively(expected);
    }
}
