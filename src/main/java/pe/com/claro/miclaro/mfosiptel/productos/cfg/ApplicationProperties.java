package pe.com.claro.miclaro.mfosiptel.productos.cfg;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Configuration;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Configuration
@RefreshScope
public class ApplicationProperties {

	@Value("${microservicio.name}")
	public String microservicioName;
	
	@Value("${microservicio.componente}")
	public String microservicioComponente;

	@Value("${microservicio.metodo.consultarProductos}")
	public String microservicioMetodoConsultarProductos;

	@Value("${fallas.codigo.idf0}")
	public String fallasCodigoIdf0;

	@Value("${fallas.codigo.idt1}")
	public String fallasCodigoIdt1;

	@Value("${fallas.codigo.idt2}")
	public String fallasCodigoIdt2;

	@Value("${fallas.codigo.idt3}")
	public String fallasCodigoIdt3;
	
	@Value("${fallas.codigo.idt4}")
	public String fallasCodigoIdt4;
	
	@Value("${fallas.codigo.idt5}")
	public String fallasCodigoIdt5;
	
	@Value("${fallas.codigo.idt6}")
	public String fallasCodigoIdt6;

	@Value("${fallas.mensaje.idf0}")
	public String fallasMensajeIdf0;

	@Value("${fallas.mensaje.idt1}")
	public String fallasMensajeIdt1;

	@Value("${fallas.mensaje.idt2}")
	public String fallasMensajeIdt2;

	@Value("${fallas.mensaje.idt3}")
	public String fallasMensajeIdt3;

	@Value("${fallas.mensaje.idt4}")
	public String fallasMensajeIdt4;

	@Value("${fallas.mensaje.idt5}")
	public String fallasMensajeIdt5;

	@Value("${fallas.mensaje.idt6}")
	public String fallasMensajeIdt6;

}
