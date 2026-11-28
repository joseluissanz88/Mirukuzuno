package esmeralda.projects.mirukuzuno.mirukuzunobackend.repositories;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.JpaRepositoryConfigExtension;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Mobile;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Victim;

public interface  MobileRepository extends JpaRepository<Mobile,Long>{

	
	public abstract List<Mobile> findByVictim(Victim victim);
	public abstract Optional<Mobile> findByIdAndVictim(long id, Victim victim);
	public abstract List<Mobile> findByStatus(String status);
	public abstract List<Mobile> findByAlertAndViewalert(boolean alert,boolean viewalert);
    @Query("select m from Mobile m where m.update<?1 and m.status=?2")
	public abstract List<Mobile> findByUpdateLessOrEqualsAndStatus(Date update,String status);
    @Query("select m from Mobile m where m.batery<=?1")
	public abstract List<Mobile> findByBateryLessOrEquals(byte batery);
	
	
	
	
	
}
