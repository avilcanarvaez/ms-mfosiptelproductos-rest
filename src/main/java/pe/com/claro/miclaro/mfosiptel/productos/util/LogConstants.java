package pe.com.claro.miclaro.mfosiptel.productos.util;

public class LogConstants {

  private LogConstants() {

  }

  public static final String LOG_INICIO_METODO = "[INICIO de Controller metodo: {}]";
  public static final String LOG_INICIO_VALIDACION="[INICIO]- Validando parametros obligatorios";
  public static final String LOG_FIN_VALIDACION="[FIN]- Validando parametros obligatorios";
  public static final String LOG_REQUEST_HEADER="[{}]- Request Header: {}";
  public static final String LOG_REQUEST_BODY="[{}]- Request Body: {}";
  public static final String LOG_TIEMPOS_PROCESO="[{}]- Tiempo total de proceso(ms):{}";
  public static final String LOG_RESPONSE_CONTROLADOR="[{}]- Response del proceso:{}";
  public static final String LOG_FIN_CONTROLADOR="[FIN de Controller Componente: {}]";
  public static final String LOG_FIN_METODO="[FIN de metodo: {}]";
  public static final String LOG_DATOS_STATUS="[{}]- Datos de Status: {}";
  public static final String LOG_DATOS_HEADER="[{}]- Datos de Header: {}";
  public static final String LOG_DATOS_BODY="[{}]- Datos de Body: {}";
  public static final String LOG_VALIDACION="[Resultado logico: {}";

  public static final String LOG_ERROR_SERVER_REDIS = "{} ERROR SERVER REDIS: [Exception] - [{}]";
  public static final String LOG_ERROR_CLIENT_REDIS = "{} ERROR CLIENT REDIS: [Exception] - [{}]";
  public static final String LOG_ERROR_RESOURCE_REDIS = "{} ERROR RESOURCE REDIS: [Exception] - [{}]";

  public static final String LOG_ERROR_SERVER_ADICIONAR = "{} ERROR SERVER ADICIONAR: [Exception] - [{}]";
  public static final String LOG_ERROR_CLIENT_ADICIONAR = "{} ERROR CLIENT ADICIONAR: [Exception] - [{}]";
  public static final String LOG_ERROR_RESOURCE_ADICIONAR = "{} ERROR RESOURCE ADICIONAR: [Exception] - [{}]";

  public static final String LOG_ERROR_SERVER_PAYLOAD = "{} ERROR SERVER PAYLOAD: [Exception] - [{}]";
  public static final String LOG_ERROR_CLIENT_PAYLOAD = "{} ERROR CLIENT PAYLOAD: [Exception] - [{}]";
  public static final String LOG_ERROR_RESOURCE_PAYLOAD = "{} ERROR RESOURCE PAYLOAD: [Exception] - [{}]";

  public static final String LOG_ERROR_SERVER_G_TOKEN = "{} ERROR SERVER G_TOKEN: [Exception] - [{}]";
  public static final String LOG_ERROR_CLIENT_G_TOKEN = "{} ERROR CLIENT G_TOKEN: [Exception] - [{}]";
  public static final String LOG_ERROR_RESOURCE_G_TOKEN = "{} ERROR RESOURCE G_TOKEN: [Exception] - [{}]";

  public static final String LOG_ERROR_SERVER_R_TOKEN = "{} ERROR SERVER R_TOKEN: [Exception] - [{}]";
  public static final String LOG_ERROR_CLIENT_R_TOKEN = "{} ERROR CLIENT R_TOKEN: [Exception] - [{}]";
  public static final String LOG_ERROR_RESOURCE_R_TOKEN = "{} ERROR RESOURCE R_TOKEN: [Exception] - [{}]";

  public static final String LOG_ERROR_SERVER_OBTENER = "{} ERROR SERVER OBTENER: [Exception] - [{}]";
  public static final String LOG_ERROR_CLIENT_OBTENER = "{} ERROR CLIENT OBTENER: [Exception] - [{}]";
  public static final String LOG_ERROR_RESOURCE_OBTENER = "{} ERROR RESOURCE OBTENER: [Exception] - [{}]";
}
