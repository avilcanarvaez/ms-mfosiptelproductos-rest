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
public class CuentaFacturacion {
	private CicloFacturacionCliente ciclofacturacionCliente;
	private String idCuentaFact;
	private String idCicloFact;
	private CuentaCliente cuentaCliente;
	private List<Contrato> contrato;
}
