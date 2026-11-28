package esmeralda.projects.mirukuzuno.mirukuzunobackend.services;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Coordinate;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Guard;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.VictimRecord;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.repositories.GuardRepository;

@Service
public class GuardCoordinateServiceImpl implements GuardCoordinateService {

	
	
	@Autowired
	private GuardRepository guardRepository;
	
	@Autowired
	private CoordinateService coordinateService;
	
	
	
	@Transactional(readOnly = true)
	@Override
	public List<Coordinate> findByDay(String token, Date day) {

		Guard guard;
		List<Coordinate>retval;
		
		retval=new ArrayList<>();
		
		
		guard=this.guardRepository.findByToken(token).orElse(null);
		if (guard!=null) {
			
			retval=this.coordinateService.findByDay(guard.getVictim().getMobile().getId(),day);
			
			
		}
		
		
		
		
		return retval;
		
	}

}
