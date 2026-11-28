package esmeralda.projects.mirukuzuno.mirukuzunobackend.services;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Coordinate;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Guard;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Mobile;

public interface MailMessageService {
	
	public abstract void guardAddedMessage(Guard guard); 
	public abstract void alertActive(Mobile mobile,Coordinate coordinate);
	public abstract void forcedLogout(Mobile mobile,Coordinate coordinate);
	public abstract void noSignal(Mobile mobile,Coordinate coordinate);
	public abstract void bateryLow(Mobile mobilee);
	
}
