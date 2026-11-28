package esmeralda.projects.mirukuzuno.mirukuzunobackend.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Guard;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.VictimRecord;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.repositories.GuardRepository;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.repositories.VictimRecordRepository;

@Service
public class GuardRecordServiceImpl implements GuardRecordService {

	@Autowired
	private GuardRepository guardRepository;
	
	@Autowired
	private VictimRecordRepository victimRecordRepository;
	
	
	@Transactional(readOnly = true)
	@Override
	public List<VictimRecord> findAll(String token) {

		Guard guard;
		List<VictimRecord> retval;
		
		retval=new ArrayList<>();
		
		
		guard=this.guardRepository.findByToken(token).orElse(null);
		if (guard!=null) {
			
			retval=this.victimRecordRepository.findByVictim(guard.getVictim());
			
			
		}
		
		
		
		
		return retval;
	}

	@Transactional(readOnly = true)
	@Override
	public VictimRecord findById(String token, long id) {

		Guard guard;
		VictimRecord retval;
		
		retval=null;
		
		
		guard=this.guardRepository.findByToken(token).orElse(null);
		if (guard!=null) {
			
			retval=this.victimRecordRepository.findByIdAndVictim(id,guard.getVictim()).orElse(null);
			
			
		}
		
		
		
		
		return retval;
		
		
	}

}
