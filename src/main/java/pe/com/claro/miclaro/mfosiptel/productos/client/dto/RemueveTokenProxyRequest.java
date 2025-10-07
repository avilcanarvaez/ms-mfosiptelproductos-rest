package pe.com.claro.miclaro.mfosiptel.productos.client.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RemueveTokenProxyRequest {
	private String access_token;
}
