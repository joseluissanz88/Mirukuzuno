package esmeralda.projects.mirukuzuno.mirukuzunobackend.entities;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "mobiles")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Mobile implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	@Column(name = "phonenumber",length = 15,nullable = false,unique = true)
	private String phonenumber;
	@Column(name = "pinok",length = 8,nullable  = false)
	private String pinok;
	@Column(name = "pinfail",length = 8,nullable  = false)
	private String pinfail;
	@Column(name = "batery",nullable  = false)
	private byte batery;
	@Column(name = "status",length = 25,nullable  = false)
	private String status;
	@Column(name = "update",nullable  = false)	
	private Date update;
	@Column(name = "alert",nullable  = false)	
	private boolean alert;
	@Column(name = "viewalert",nullable  = false)
	private boolean viewalert;
	@OneToOne
	@JoinColumn(name = "victim_id")
	@OnDelete(action = OnDeleteAction.CASCADE)
	private Victim victim;

}
