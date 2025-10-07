package pe.com.claro.miclaro.mfosiptel.canonical;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class HeaderRequest {
	private String consumer;
	private String country;
	private String dispositivo;
	private String language;
	private String modulo;
	private String msgType;
	private String operation;
	private String pid;
	private String system;
	private String timestamp;
	private String userId;
	private String wsIp;
}
