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
public class OrdenCliente {
	private String idOrden;
	private String transaccionNegocio;
	private String idTransaccionApp;
	private String razonComercial;
	private String fechaEjecucion;
	private String canal;
	private String usuarioRegistro;
	private String comentario;
	private String fechaRegistro;
	private String fechaProgramacion;
	private String estado;
	private String tipoEjecucion;
	private String codMotivoTransaccion;
	private Cliente cliente;
	private List<CaracteristicaAdicional> caracteristicaAdicional;
}
