package pe.com.claro.miclaro.mfosiptel.canonical;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class CuentaCliente {
	private String idCliente;
	private String idPublicoCliente;
	private String nroCuenta;
	private String segmento;
	private String fechaActivacion;
	private Cliente cliente;
	private List<CuentaFacturacion> cuentaFacturacion;
}
