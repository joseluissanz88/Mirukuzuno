package esmeralda.projects.mirukuzuno.mirukuzunobackend.dto;

import java.io.Serializable;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@NoArgsConstructor
@AllArgsConstructor
@Data
public class DateRecordDTO implements Serializable {
	private static final long serialVersionUID = 1L;
	private long id; 
	private Date date;
	private UserDTO victim;
	

}
