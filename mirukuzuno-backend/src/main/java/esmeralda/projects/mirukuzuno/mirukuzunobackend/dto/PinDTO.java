package esmeralda.projects.mirukuzuno.mirukuzunobackend.dto;

import java.io.Serializable;

import javax.validation.constraints.Pattern;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@NoArgsConstructor
@AllArgsConstructor
@Data
public class PinDTO implements Serializable{

	@Pattern(regexp = "[0-9]{4,8}",message = "pinok must have between 4 and 8 characters")
	private String pin;
	
	
}
