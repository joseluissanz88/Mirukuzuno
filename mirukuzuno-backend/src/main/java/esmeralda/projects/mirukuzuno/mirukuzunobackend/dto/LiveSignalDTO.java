package esmeralda.projects.mirukuzuno.mirukuzunobackend.dto;

import java.io.Serializable;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class LiveSignalDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private double lat;
	private double lng;
	@Min(value = 0,message = "Batery level must be 0% and 100%")
	@Max(value = 100,message = "Batery level must be 0% and 100%")		
	private byte batery;
	private long id_mobile;
	
}
