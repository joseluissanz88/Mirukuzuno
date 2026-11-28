package esmeralda.projects.mirukuzuno.mirukuzunobackend.repositories;



import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Guard;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Victim;

public interface GuardRepository extends JpaRepository<Guard, Long>{//interface

	
	public List<Guard> findByVictim(Victim victim);
	public Optional<Guard> findByIdAndVictim(long id,Victim victim);
	public Optional<Guard> findByToken(String token);

	
}//interface
