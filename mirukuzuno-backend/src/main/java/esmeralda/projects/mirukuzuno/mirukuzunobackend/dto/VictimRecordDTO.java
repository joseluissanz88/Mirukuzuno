package esmeralda.projects.mirukuzuno.mirukuzunobackend.dto;

import java.io.Serializable;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@NoArgsConstructor
@AllArgsConstructor
@Data
public class VictimRecordDTO implements Serializable {
	private static final long serialVersionUID = 1L;
	private long id; 
	private Date date;
	private String preencriptedhash;
	private String encripteddata;
	private String postencriptedhash;
	private UserDTO victim;
	
	

}
