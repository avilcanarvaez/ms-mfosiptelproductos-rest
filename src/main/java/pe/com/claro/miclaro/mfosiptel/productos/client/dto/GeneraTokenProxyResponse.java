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
public class GeneraTokenProxyResponse {
	private AuditResponse auditResponse;
	private String access_token;
	private String token_type;
	private String expires_in;
	private String scope;
	private String error;
	private String error_description;
	private String mensaje;
}
