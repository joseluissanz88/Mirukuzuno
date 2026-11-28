package esmeralda.projects.mirukuzuno.mirukuzunobackend.services;

import java.util.List;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.VictimRecord;

public interface VictimRecordService {
	
	public List<VictimRecord> findAll();
	public VictimRecord findById(long id);
	public VictimRecord insert(VictimRecord victimrecord);
	public VictimRecord update(long id,VictimRecord victimrecord);
	public void deleteById(long id);
	
	

}
