package pe.com.claro.miclaro.mfosiptel.productos.client.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import pe.com.claro.miclaro.mfosiptel.productos.model.AuditResponse;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RemueveTokenProxyResponse {
	private AuditResponse auditResponse;
	private String result;
	private String mensaje;
}
