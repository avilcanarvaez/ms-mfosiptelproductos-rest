package pe.com.claro.miclaro.mfosiptel.productos.util.util;

import com.google.gson.Gson;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import pe.com.claro.miclaro.mfosiptel.productos.model.ProductosResponse;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class Util {

    private static final Logger logger = LoggerFactory.getLogger(Util.class);

    @SuppressWarnings("unchecked")
    public static <T> T serializarArchivoAObjeto(String jsonFile, Class<?> clase) {
        Gson gson = new Gson();

        T response = null;

        String bit;
        String json = "";

        File file = new File("src/test/resources/json/" + jsonFile);

        try (BufferedReader input = new BufferedReader(
            new InputStreamReader(new FileInputStream(file), StandardCharsets.ISO_8859_1));) {
            while ((bit = input.readLine()) != null) {
                json += bit;
            }
            InputStream stream = new ByteArrayInputStream(json.getBytes());
            response = (T) gson.fromJson(new InputStreamReader(stream), clase);
        } catch (Exception e) {
            logger.debug("{}", e);
        }

        return response;
    }

    public static HttpHeaders buildHeader() {
        HttpHeaders http = new HttpHeaders();
        http.add("access_token", "1f252c9e-ef65-4ee6-83dd-2fb6e8d5ed44");
        http.add("idAplicacion", "EAI");
        http.add("idTransaccion", "123445");
        http.add("idTransaccionESB", "DPS01-e512327c-0d51-4906-b6cf-efc974d883bb");
        http.add("idTransaccionNegocio", "44c8k3ag47mfa97ablaj");
        http.add("fechaInicio", "2024-02-22T11:57:17.486-05:00");
        http.add("nodoAdicional", "");
        http.add("canal", "20220225APIPREPRODODFI002");
        http.add("usuarioSesion", "20220225APIPREPRODODFI002");
        http.add("usuarioAplicacion", "20220225APIPREPRODODFI002");

        http.add("Content-Type", "application/json;charset=UTF-8");
        http.add("jwtToken",
            "eyJ0eXAiOiJKV1QiLCJhbGciOiJSUzI1NiJ9.eyJmYW1pbHlfbmFtZSI6IkFwZWxsaWRvcyBUZXN0IiwiZ2l2ZW5fbmFtZSI6Ik5vbWJyZXMgVGVzdCIsIm51bWVyb0RvY3VtZW50byI6IjQ0NzY0Njc1IiwidGlwb0NsaWVudGUiOiJDT05TVU1FUiIsInRpcG9Eb2N1bWVudG8iOiIyIiwiaWRQdWJsaWNvQ2xpZW50ZSI6IjM3NzQxNTU1IiwiaWRQdWJsaWNvQ29udHJhdG8iOiIyNDg5Mjc0OSIsImNvcnJlb0NsaWVudGUiOiJ0ZXN0QGV2ZXJpcy5jb20ucGUiLCJudW1lcm9MaW5lYSI6IjE2MDUxMTcwIiwidGlwb1NlcnZpY2lvIjoiUG9zdHBhZ28iLCJmbGFnTWlncmFjaW9uIjoiMCIsImNhbmFsIjoiQVBQTUlDTEFSTyIsInRlY25vbG9naWEiOiJGaWphIiwidGVjbm9sb2dpYVNlcnZpY2lvIjoiSEZDIiwiaWRDaWNsb0ZhY3QiOiIxMiIsImNvZGlnb1BsYW4iOiIiLCJpZENsaWVudGUiOiIzNzc0MTU1NSIsIm5vbWJyZUNsaWVudGUiOiJOb21icmUgVGVzdCIsImFwZWxsaWRvQ2xpZW50ZSI6IkFwZWxsaWRvcyBUZXN0IiwiaWRUcmFuc2FjY2lvbiI6IjNtNmhmbTU5ZW5sZGlkaDY5bTZsIiwiZmVjaGFOYWNpbWllbnRvIjoiIiwiaWRPZmVydGFQcm9kdWN0byI6IiIsImNvZGlnb1NlcnZpY2lvIjoiIiwibm9tYnJlQ29tZXJjaWFsIjoiIiwidG9rZW5TU08iOiIiLCJwdW50b1ZlbnRhIjoiQVBQTUlDTEFSTyIsImlkVGlwb0NsaWVudGUiOiIyIiwidW1icmFsTGltaXRlQ3JlZGl0byI6IjAiLCJmYW1pbGlhIjoiSEZDIiwidHJhbnNhY2Npb25OZWdvY2lvIjoiMiIsImV4cCI6MTY3OTUyNzkxMn0.kbo9nrVKGYkvALLhGKCIIgJglWIvysIgtfPjFLkorSmUnm1PnvNbyue4Szimf5BAO9L7U5c6eseOFuP4Ycx1MJ06uYqBIbemc6bp4KCAsu4lc5ddBVNhRYuy1Mym-7GZlzrVGAW7MxLprGIEjaTLVtTisz2UcF30Rdy_CpqGrZQ");

        return http;
    }

    public static HttpHeaders buildHeader2() {
        HttpHeaders http = new HttpHeaders();
        http.add("timestamp", "4tldees44h");
        http.add("varArg", "Root=1-65d77cf0-0fb0c4681c9923122f2f2416");
        http.add("status", "AmazonAPIGateway_4tldees44h");

        return http;
    }

    public static ResponseEntity<ProductosResponse> entityBuilder(ProductosResponse response) {
        HttpStatus status = HttpStatus.OK;
        return new ResponseEntity<>(response, status);
    }
}
