package esmeralda.projects.mirukuzuno.mirukuzunobackend.services;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.dto.LiveSignalDTO;

public interface CronService {

	
	public void updateLiveInfo(long id_mobile,LiveSignalDTO signal);	
	public void checkAlert();
	
}
