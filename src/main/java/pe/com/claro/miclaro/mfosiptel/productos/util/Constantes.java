package pe.com.claro.miclaro.mfosiptel.productos.util;

public class Constantes {

	private Constantes() {
	}
	
	public static final String LOG_CHAR_METODO = "&M";
	public static final String LOG_CHAR_INSUMO = "$e";
	public static final String LOG_CHAR_CAUSA = "$c";
	
	public static final Object OBJECT_EMPTY = null;
	public static final String HEADER_TIMESTAMP = "timestamp";
	public static final String STRING_EMPTY = "";

	public static final String FORMAT_DATE_TIME_ZONE = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX";
	public static final String TIME_ZONE_LIMA = "America/Lima";

	public static final String HEADER_AUTHORIZATION_API = "AuthorizationApi";
	public static final String ACCESS_TOKEN = "access_token";

	// Response codes
	public static final String SUCCESSFUL_CODE = "0";
	public static final String SUCCESSFUL_MESSAGE = "EXITO";
	public static final String ERROR_MESSAGE = "Ocurrió un error inesperado";

	public static final String RESPONSE_EXCEPTION_TIMEOUT = "TIMEOUT";
	public static final String RESPONSE_EXCEPTION_TIMEOUT2 = "TIME OUT";

	public static final String LOG_INICIO_METODO = "{} [INICIO de metodo: {}]";
	public static final String LOG_URL = "{} Se invoca al Api Rest, URL = {}";
	public static final String LOG_DATOS_HEADER = "{} Datos de Header: {}";
	public static final String LOG_DATOS_BODY = "{} Datos de Body: {}";
	public static final String LOG_DATOS_STATUS = "{} Datos de Status: {}";
	public static final String HEADER_USER_ID = "userId";
	public static final String CONSUMER = "Usuario App ClaroHogar";

	public static final String LOG_REQUEST_HEADER = "{} Request Header: {}";
	public static final String LOG_REQUEST_BODY = "{} Request Body: {}";

	public static final String LOG_TIEMPOS_CONEXION = "{} Tiempo de Timeout de Conexion: {}";
	public static final String LOG_TIEMPOS_EJECUCION = "{} Tiempo de Timeout de Ejecucion: {}";
	public static final String LOG_TIEMPOS_TOTAL_PROCESAMIENTO = "{} Tiempo total de proceso del llamado al componente: {} Metodo: {} (ms):{}";
	public static final String LOG_ERROR_DESCRIPCION = "{} ERROR: [Exception] - [{}]";
	public static final String LOG_TIEMPOS_PROCESO = "{} Tiempo total de proceso(ms):{}";
	public static final String LOG_FIN_METODO = "{} [FIN de metodo: {}]";
	public static final String ERROR_CODE_TIMEOUT = "1";
	public static final String ERROR_SERIAL_NUMBER = "2";
	public static final String MENSAJE_ERROR_EJECUTAR = "[{}] Error al ejecutar metodo: ";

	public static final String SEPARADOR = "----------------------------------------------";
	public static final String INICIO_ACTIVIDAD = "{} [INICIO: {}]";
	public static final String FIN_ACTIVIDAD = "{} [FIN: {}]";
	public static final String M1_A1 = "1. Obtener payload token JWT";
	public static final String M1_A2 = "2. Leer valores de Redis";
	public static final String M1_A3 = "3. Validar token";
	public static final String M1_A4 = "4. Generar Request";
	public static final String M1_A5 = "5. Consumir Servicio Listar Linea";
	public static final String M1_A6 = "6. Generar response ms";

	public static final String JWT_TOKEN = "jwtToken";
	public static final String JWT_IDTRANSACCION = "idTransaccion";
	public static final String JWT_TRANSACCION_NEGOCIO = "transaccionNegocio";
	public static final String JWT_NUMERO_LINEA = "numeroLinea";
	public static final String JWT_TECNOLOGIA = "tecnologia";
	public static final String JWT_ALIAS = "alias";
	public static final String JWT_TIPO_DOC = "tipoDocumento";
	public static final String JWT_NUM_DOC = "numeroDocumento";
	
	
	public static final String CODIGO_TRANSACCION_NEGOCIO_CAMBIO_NUMERO = "5";
	public static final String CODIGO_TRANSACCION_NEGOCIO_SUSPENSION_TEMPORAL = "7";

	public static final String REPLACE_ID_TRANSACCION = "{idTransaccion}";

	public static final String STRING_CERO = "0";
	public static final String UNO = "1";
	public static final String FLAG_TRUE_STRING = "true";
	public static final String FLAG_FALSE_STRING = "false";

	// header Apim
	public static final String HEADER_ACCESS_TOKEN = "access_token";
	public static final String HEADER_ID_APLICACION = "idAplicacion";
	public static final String HEADER_ACCEPT = "Accept";
	public static final String HEADER_ID_TRANSACCION = "idTransaccion";
	public static final String HEADER_ID_TRANSACCION_ESB = "idTransaccionESB";
	public static final String HEADER_ID_TRANSACCION_NEGOCIO = "idTransaccionNegocio";
	public static final String HEADER_FECHA_INICIO = "fechaInicio";
	public static final String HEADER_NODO_ADICIONAL = "nodoAdicional";
	public static final String HEADER_CANAL = "canal";
	public static final String HEADER_USUARIO_SESION = "usuarioSesion";
	public static final String HEADER_USUARIO_APLICACION = "usuarioAplicacion";
	public static final String HEADER_CONTENT_TYPE = "Content-type";
	public static final String FORMAT_TIME_STAMP = "yyyy-MM-dd'T'HH:mm:ssZ";
	
	public static final String PALOTE = "\\|";
	public static final String CODIGO_MIGRACION_POST_PRE_PROG = "3";
	public static final String CODIGO_PLATAFORMA_MIGRACION_TO_BE = "BSCSIX";
	
	public static final String CODIGO_ID_TECNOLOGIA_MOVIL = "1";
	public static final String CODIGO_ID_TECNOLOGIA_FIJA = "2";
	public static final String CODIGO_ID_TECNOLOGIA_INTERNET = "3";
	
	public static final String CODIGO_ID_TIPO_SERV_POST = "2";
	public static final String CODIGO_ID_TIPO_SERV_PRE = "1";
	
	public static final String FLAG_ACTIVO = "1";
	
	public static final String COMA = ",";
	public static final String SLASH = "/";
	
	public static final String MASIVO = "Masivo";
	public static final String EQUIVALENCIA_CONSUMER = "CONSUMER";

	public static final String ID_TRANSACCION_NEGOCIO_SUSPENSION = "7";
	public static final String SUSP_FAMILIA_1 = "HFC";
	public static final String SUSP_FAMILIA_2 = "FTTH";
}
