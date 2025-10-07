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
public class OfertaProducto {
	private String idOfertaProducto;
	private String nombreComercial;
	private String tipoOferta;
	private String accion;
	private String metodoPago;
	private Producto producto;
	private PrecioOfertaProducto precioOfertaProducto;
	private List<BolsaConsumo> bolsaConsumo;
}
