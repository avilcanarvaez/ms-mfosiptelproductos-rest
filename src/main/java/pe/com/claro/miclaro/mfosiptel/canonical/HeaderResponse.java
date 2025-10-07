package pe.com.claro.miclaro.mfosiptel.canonical;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class HeaderResponse {
	private String consumer;
	private String pid;
	private String timestamp;
	private String VarArg;
	private Status status;
}
