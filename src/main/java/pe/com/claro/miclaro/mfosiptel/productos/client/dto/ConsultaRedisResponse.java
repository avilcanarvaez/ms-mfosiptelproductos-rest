package pe.com.claro.miclaro.mfosiptel.productos.client.dto;

import lombok.Getter;
import lombok.Setter;
import pe.com.claro.miclaro.mfosiptel.productos.bean.JsonDinamicoBean;

@Getter
@Setter
public class ConsultaRedisResponse {

  private String result;
  private JsonDinamicoBean data;

}
