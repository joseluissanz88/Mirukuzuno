package esmeralda.projects.mirukuzuno.mirukuzunobackend.services;

import java.util.List;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.VictimRecord;

public interface GuardRecordService {
	
	public List<VictimRecord> findAll(String token);
	public VictimRecord findById(String token,long id);
	
	
	

}
