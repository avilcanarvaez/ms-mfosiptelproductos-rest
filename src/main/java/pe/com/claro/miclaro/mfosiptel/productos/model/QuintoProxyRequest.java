package pe.com.claro.miclaro.mfosiptel.productos.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import pe.com.claro.miclaro.mfosiptel.canonical.MessageRequest;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class QuintoProxyRequest {
	
	private MessageRequest MessageRequest;
	
}
