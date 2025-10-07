package pe.com.claro.miclaro.mfosiptel.canonical;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class IdentificacionPersona {
	private String numeroDocumento;
	private String tipoDocumento;
	private String fechaNacimiento;
	private String nombre;
	private String apellidoCompleto;
	private String email;
}