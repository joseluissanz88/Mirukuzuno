package esmeralda.projects.mirukuzuno.mirukuzunobackend.dto;

import java.io.Serializable;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class RoleDTO  implements Serializable {//class
	
	private static final long serialVersionUID = 1L;
	private long id;
	@NotEmpty(message = "Name can not be empty")
	@Size(min = 3,max = 50,message = "Name length must be between 3 and 50 characters")
	private String name;
	
}//class
