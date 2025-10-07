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
public class Producto {
	private List<RecursoLogico> recursoLogico;
	private List<Servicio> servicio;
	private CaracteristicaProducto caracteristicaProducto;
	private List<RecursoFisico> recursoFisico;
	private String codigoProducto;
	private String idProducto;
}
