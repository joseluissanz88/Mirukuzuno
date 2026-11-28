package esmeralda.projects.mirukuzuno.mirukuzunobackend.entities;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Index;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "victimrecords",indexes = {@Index(columnList = "date,victim_id")})
@NoArgsConstructor
@AllArgsConstructor
@Data
public class VictimRecord implements Serializable {
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;


	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id; 
	
	
	@Column(name="date",nullable = false)
	private Date date;
	
	@Column(name="preencriptedhash",length = 255,nullable = false)
	private String preencriptedhash;
	
	
	@Column(name="encripteddata",nullable = false,columnDefinition = "TEXT")
	private String encripteddata;
	
	@Column(name="postencriptedhash",length = 255,nullable = false)
	private String postencriptedhash;

	@ManyToOne
	private Victim victim;
	
	

}
