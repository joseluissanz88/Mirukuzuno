package esmeralda.projects.mirukuzuno.mirukuzunobackend.entities;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "coordinates")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Coordinate implements Serializable {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@Column(name="lat",nullable = false)
	private double lat;
	

	@Column(name="lng",nullable = false)
	private double lng;
	
	@Column(name="datetime",nullable = false)
	private Date datetime;
	
	@ManyToOne
	private Mobile mobile;
	
	

}
