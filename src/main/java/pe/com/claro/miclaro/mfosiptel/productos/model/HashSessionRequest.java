package pe.com.claro.miclaro.mfosiptel.productos.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class HashSessionRequest {
	private String tipoLimiteCredito;
	private String roaming;
	private String idCliente;
	private String idPublicoCliente;
	private String nroCuenta;
	private String segmento;
}
