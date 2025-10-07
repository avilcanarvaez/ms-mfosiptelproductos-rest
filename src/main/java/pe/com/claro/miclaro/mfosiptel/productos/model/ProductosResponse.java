package pe.com.claro.miclaro.mfosiptel.productos.model;

import java.io.Serializable;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductosResponse implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private AuditResponseType auditResponse;
	private List<Producto> productos;
}
