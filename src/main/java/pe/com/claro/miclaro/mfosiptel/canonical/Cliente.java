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
public class Cliente {
	private String idTipoCliente;
	private String segmentoComercial;
	private IdentificacionPersona identificacionPersona;
	private String segmento;
	private List<CuentaCliente> cuentaCliente; 
	private List<PerfilCrediticioCliente> perfilCrediticioCliente;
	private String tipoCliente;
	private List<CaracteristicaAdicional> caracteristicaAdicional;
}
