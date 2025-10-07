package pe.com.claro.miclaro.mfosiptel.canonical;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class AuditResponse {
	
	private String idTransaccion;
	private String mensajeError;
	private String codigoRespuesta;
	private String mensajeRespuesta;

}
