package esmeralda.projects.mirukuzuno.mirukuzunobackend.dto;

import java.io.Serializable;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@AllArgsConstructor
@Data
public class GuardDTO implements Serializable {
	private static final long serialVersionUID = 1L;
	private long id;
	
	@NotEmpty(message = "name can not be empty")
	@Size(min = 3,max = 55,message = "name length must be between 3 and 55 characters")	
	private String name;
	@NotEmpty(message = "Email can not be empty")
	@Size(min = 6,max = 55,message = "Email length must be between 6 and 5 characters")	
	@Email(message = "Email is not valid")
	private String email;
	@Pattern(regexp = "[0-9]{5,15}",message = "Phone must have between 5 and 15 characters")
	private String phone;		
	@NotNull(message = "Victim can not be null")
	private UserDTO victim;
	
	
}
