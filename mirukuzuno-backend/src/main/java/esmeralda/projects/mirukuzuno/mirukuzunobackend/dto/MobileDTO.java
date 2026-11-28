package esmeralda.projects.mirukuzuno.mirukuzunobackend.dto;

import java.io.Serializable;
import java.util.Date;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class MobileDTO implements Serializable {
	
	private long id;
	
	@Pattern(regexp = "[0-9]{5,15}",message = "Phonenumber must have between 5 and 15 characters")
	private String phonenumber;
	@Pattern(regexp = "[0-9]{4,8}",message = "Pinok must have between 4 and 8 characters")
	private String pinok;
	@Pattern(regexp = "[0-9]{4,8}",message = "Pinfail must have between 4 and 8 characters")
	private String pinfail;
	@Min(value=0,message = "Batery level must be 0% and 100%")
	@Max(value=100,message = "Batery level must be 0% and 100%")
	private byte batery;
	@NotEmpty(message = "Status can not be empty")
	private String status;
	@NotNull(message = "Update can not be null")
	private Date update;
	@NotNull(message = "Alert can not be null")
	private boolean alert;
	@NotNull(message = "Viewalert can not be null")
	private boolean viewalert;
	@NotNull(message = "Victim can not be null")
	private UserDTO victim;


}
