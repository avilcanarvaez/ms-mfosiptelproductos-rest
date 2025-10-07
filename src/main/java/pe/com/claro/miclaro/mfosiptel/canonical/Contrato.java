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
public class Contrato {
	private String idContrato;
	private String fechaActivacion;
	private String idPublicoContrato;
	private List<OfertaProducto> ofertaProducto;
	private CuentaFacturacion cuentaFacturacion;
	private List<CaracteristicaAdicional> caracteristicaAdicional;
	private Suscripcion suscripcion;
}