package esmeralda.projects.mirukuzuno.mirukuzunobackend.entities;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="configs")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Config  implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@Column(name = "key",length = 55,nullable = false,unique = true)
	private String key;

	@Column(name = "data",length = 255,nullable = false)
	private String data;

	
	
}
