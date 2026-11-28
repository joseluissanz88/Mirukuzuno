package esmeralda.projects.mirukuzuno.mirukuzunobackend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Victim;

public interface VictimRepository extends JpaRepository<Victim, Long>{

}
