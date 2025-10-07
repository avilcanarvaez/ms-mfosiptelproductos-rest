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
public class Sucursal {
	
	private String codId;
	private String customerId;
	private String customerCCLDB;
	private String alias;
	private String nombrePlan;
	private String nombrePaquete;
	private String idTipo;
	private String tipo;
	private String plataforma;
	private String idCategoria;	
	private String categoria;
	private String tecnologia;
	private String tecnologiaServicio;
	private String telefono;
	private String cargoFijo;
	private String cicloFacturacion;
	private String direccion;
	private String tipoCliente;
	private Boolean flagEmpleado;
	private Boolean flagFullClaro;
	private List<DetalleSucursal> detalleSucursales;
	private String codPlan;
	private String customerIdPrivado;
}
