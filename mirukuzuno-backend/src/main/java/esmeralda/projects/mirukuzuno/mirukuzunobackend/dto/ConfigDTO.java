package esmeralda.projects.mirukuzuno.mirukuzunobackend.dto;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class ConfigDTO  implements Serializable {

	private static final long serialVersionUID = 1L;
	private long id;
	private String key;
	private String data;

	
	
}
