package esmeralda.projects.mirukuzuno.mirukuzunobackend.repositories;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Victim;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.VictimRecord;

public interface VictimRecordRepository extends JpaRepository<VictimRecord, Long> {

	public List<VictimRecord> findByVictim(Victim victim);
	public Optional<VictimRecord> findByIdAndVictim(Long id,Victim victim);

}
