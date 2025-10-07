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
public class Body {
	private Contrato contrato;
	private OrdenCliente ordenCliente;
	private ResponseStatus responseStatus;
	private ResponseData responseData;
	private String numeroDocumento;
	private String tipoDocumento;
	private AuditResponse auditResponse;
	private String aliasUsuario;
	private List<Sucursal> sucursales;
}
