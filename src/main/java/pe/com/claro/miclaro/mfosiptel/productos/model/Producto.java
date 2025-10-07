package pe.com.claro.miclaro.mfosiptel.productos.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Producto {
	
	private String tipoServicio;
	private String numeroLinea;
	private String cargoMensual;
	private String idPublicoContrato;
	private String idPublicoCliente;
	private String idCicloFact;
	private String tecnologia;
	private String tecnologiaServicio;
	private Boolean suspendido;
	private String fechaReactivacion;
	private String flagMigracion;
	private String nombrePaquete;
	private String nombreComercial;
	private String tipoCliente;
	private String idPrivadoCustomer;
	private String direccion;
	private String alias;
	
}
