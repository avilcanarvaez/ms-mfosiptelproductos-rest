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
public class CaracteristicaProducto {
	private String tecnologia;
	private String tipoServicio;
	private String limiteConsumo;
	private String tipoLimiteCredito;
	private String campania;
	private String limiteCredito;
	private String umbralLimiteCredito;
	private List<AtributoAdicional> atributoAdicional;
}
