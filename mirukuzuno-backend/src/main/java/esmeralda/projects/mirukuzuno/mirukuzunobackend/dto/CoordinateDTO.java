package esmeralda.projects.mirukuzuno.mirukuzunobackend.dto;

import java.io.Serializable;
import java.util.Date;

import javax.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class CoordinateDTO implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private long id;	
	@NotNull(message = "Lat can not be null")
	private float lat;
	@NotNull(message = "Lng can not be null")
	private float lng;
	private Date datetime;
	@NotNull(message = "Mobile can not be null")
	private MobileDTO mobile;
	
	

}
