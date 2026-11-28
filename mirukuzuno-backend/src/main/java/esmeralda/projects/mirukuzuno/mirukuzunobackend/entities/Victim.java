package esmeralda.projects.mirukuzuno.mirukuzunobackend.entities;


import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "victims")
@OnDelete(action = OnDeleteAction.CASCADE)
@NoArgsConstructor
@AllArgsConstructor
@Data

public class Victim extends User {

	private static final long serialVersionUID = 1L;
	@Column(name = "name",length = 55,nullable = false)
	private String name;
	@Column(name = "lastname",length = 55,nullable = false)
	private String lastname;
	@OneToMany(cascade = CascadeType.DETACH,mappedBy = "victim")
	@OnDelete(action = OnDeleteAction.CASCADE)
	private List<Guard> guards;
    @OneToOne(cascade = CascadeType.DETACH,mappedBy = "victim")
    @OnDelete(action = OnDeleteAction.CASCADE)
	private Mobile mobile;
	@OneToMany(cascade = CascadeType.DETACH,mappedBy = "victim")
	@OnDelete(action = OnDeleteAction.CASCADE)
	private List<VictimRecord> records;
	
		
}
