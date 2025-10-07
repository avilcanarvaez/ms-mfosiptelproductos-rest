package pe.com.claro.miclaro.mfosiptel.canonical;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ResponseStatus {
	private int status;
	private String codigoRespuesta;
	private String descripcionRespuesta;
	private String ubicacionError;
	private String fecha;
	private String origen;
	private List<DetalleError> detalleError;
}
