package esmeralda.projects.mirukuzuno.mirukuzunobackend.repositories;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Coordinate;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Mobile;

public interface CoordinateRepository extends JpaRepository<Coordinate, Long> {
	
	public List<Coordinate> findByMobile(Mobile mobile);
	public Optional<Coordinate> findByIdAndMobile(long id,Mobile mobile);
	@Query("select c from Coordinate c where datetime between ?1 and ?2 and mobile_id=?3 order by datetime asc")
	public List<Coordinate> findBetweenDateAndIdMobile(Date start,Date end,long mobile_id);	

}
