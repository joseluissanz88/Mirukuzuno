package esmeralda.projects.mirukuzuno.mirukuzunobackend.services;

import java.util.Date;
import java.util.List;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Coordinate;

public interface GuardCoordinateService {
	
	
	public abstract List<Coordinate> findByDay(String token,Date day);

}
