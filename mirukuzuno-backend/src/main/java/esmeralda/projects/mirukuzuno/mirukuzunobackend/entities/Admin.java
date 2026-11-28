package esmeralda.projects.mirukuzuno.mirukuzunobackend.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "admins")
@OnDelete(action = OnDeleteAction.CASCADE)
@NoArgsConstructor
@AllArgsConstructor
@Data

public class Admin extends User {

	private static final long serialVersionUID = 1L;
	@Column(name = "name",length = 55,nullable = false)
	private String name;
	@Column(name = "lastname",length = 55,nullable = false)
	private String lastname;	

    
	
		
}
