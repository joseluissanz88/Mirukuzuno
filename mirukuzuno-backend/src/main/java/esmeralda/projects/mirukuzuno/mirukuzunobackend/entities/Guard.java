package esmeralda.projects.mirukuzuno.mirukuzunobackend.entities;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Index;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="guards",indexes = {@Index(name = "name_index",  columnList="name,victim_id", unique = true)})
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Guard implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	@Column(name="name",length=55,nullable = false)
	private String name;
	@Column(name="email",length=55,nullable = false)	
	private String email;
	@Column(name="phone",length=15,nullable = false)	
	private String phone;
	@Column(name="token",length=255,nullable =false,unique=true)	
	private String token;
	@ManyToOne
	private Victim victim;
	
	
}
