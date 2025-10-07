package pe.com.claro.miclaro.mfosiptel.canonical;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Status {
	private String type;
	private String code;
	private String message;
	private String msgid;
}
