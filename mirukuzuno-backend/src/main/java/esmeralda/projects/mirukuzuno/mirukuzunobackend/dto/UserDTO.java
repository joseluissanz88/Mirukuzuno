package esmeralda.projects.mirukuzuno.mirukuzunobackend.dto;

import java.io.Serializable;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Mobile;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class UserDTO implements Serializable {//class
	private static final long serialVersionUID = 1L;
	private long id;
	@NotEmpty(message = "Email can not be empty")
	@Size(min = 6,max = 55,message = "Email length must be between 6 and 5 characters")	
	@Email(message = "Email is not valid")
	private String email;
	@NotEmpty(message = "Password can not be empty")
	@Size(min = 8,max = 15,message = "Password length must be between 8 and 15 characters")	
	private String password;
	@NotNull(message = "Role can not be null")
	private RoleDTO role;
	@NotEmpty(message = "Name can not be empty")
	@Size(min = 3,max = 50,message = "Name length must be between 3 and 50 characters")	
	private String name;
	@NotEmpty(message = "Last name can not be empty")
	@Size(min = 3,max = 50,message = "Last name length must be between 3 and 50 characters")	
	private String lastname;
	
	
}//class
