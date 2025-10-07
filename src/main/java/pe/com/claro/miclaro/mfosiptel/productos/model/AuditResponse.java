package pe.com.claro.miclaro.mfosiptel.productos.model;

import java.io.Serializable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

import org.springframework.http.HttpStatus;

import com.fasterxml.jackson.annotation.JsonIgnore;

import pe.com.claro.miclaro.mfosiptel.productos.util.Constantes;


public class AuditResponse implements Serializable {

  private static final long serialVersionUID = 1L;

  private String idTransaccion;
  private String metodo;
  private String fecha;
  private String servicio;
  private String codigoRespuesta;
  private String descripcionRespuesta;

  @JsonIgnore
  private HttpStatus status;

  public AuditResponse() {
    DateFormat sdf = new SimpleDateFormat(Constantes.FORMAT_DATE_TIME_ZONE);
    sdf.setTimeZone(TimeZone.getTimeZone(Constantes.TIME_ZONE_LIMA));
    String fechaActual = sdf.format(new Date());
    this.fecha = fechaActual;
  }

  public String getIdTransaccion() {
    return idTransaccion;
  }

  public void setIdTransaccion(String idTransaccion) {
    this.idTransaccion = idTransaccion;
  }

  public String getFecha() {
    return fecha;
  }

  public void setFecha(String fecha) {
    this.fecha = fecha;
  }

  public String getCodigoRespuesta() {
    return codigoRespuesta;
  }

  public void setCodigoRespuesta(String codigoRespuesta) {
    this.codigoRespuesta = codigoRespuesta;
  }

  public String getDescripcionRespuesta() {
    return descripcionRespuesta;
  }

  public void setDescripcionRespuesta(String descripcionRespuesta) {
    this.descripcionRespuesta = descripcionRespuesta;
  }

  public HttpStatus getStatus() {
    return status;
  }

  public void setStatus(HttpStatus status) {
    this.status = status;
  }

  public String getMetodo() {
    return metodo;
  }

  public void setMetodo(String metodo) {
    this.metodo = metodo;
  }

  public String getServicio() {
    return servicio;
  }

  public void setServicio(String servicio) {
    this.servicio = servicio;
  }

}