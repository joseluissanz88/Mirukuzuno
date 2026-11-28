package esmeralda.projects.mirukuzuno.mirukuzunobackend.services;

import java.util.Date;
import java.util.List;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Coordinate;

public interface CoordinateService {

	
	public abstract List<Coordinate> findAll();
	public abstract Coordinate findById(long id);
	public abstract List<Coordinate> findByToday(long id_mobile);
	public abstract List<Coordinate> findByDay(long id_mobile,Date day);
	public abstract Coordinate insert(Coordinate cordinate);
	
	
	
	//findBetweenDateAndIdMobile()
	
	
}
