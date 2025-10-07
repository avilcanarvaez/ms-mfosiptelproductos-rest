package pe.com.claro.miclaro.mfosiptel.productos.model;

import java.io.Serializable;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class AuditResponseType implements Serializable {
	private static final long serialVersionUID = 1L;
	private String idTransaccion;
	private String metodo;
	private String fecha;
	private String codigoRespuesta;
	private String descripcionRespuesta;
}