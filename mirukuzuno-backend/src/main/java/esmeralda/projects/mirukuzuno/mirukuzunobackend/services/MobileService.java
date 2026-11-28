package esmeralda.projects.mirukuzuno.mirukuzunobackend.services;

import java.util.Date;
import java.util.List;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.dto.PinDTO;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Mobile;

public interface MobileService {
	
	
	public abstract List<Mobile> findAll();
	public abstract Mobile findById(long id);
	public abstract List<Mobile> findByStatus(String status);
	public abstract List<Mobile> findByAlertAndViewalert(boolean alert,boolean viewalert);
	public abstract List<Mobile> findByUpdateLessOrEqualsAndStatus(Date update,String status);
	public abstract List<Mobile> findByBateryLessOrEquals(byte batery);
	public abstract Mobile insert(Mobile mobile);
	public abstract Mobile update(long id,Mobile mobile);
	public abstract void deleteById(long id);
	public abstract boolean logon(long id);
	public abstract boolean logout(long id,PinDTO pin);
	public abstract boolean activealert(long id);
	public abstract boolean deactivealert(long id);
	public boolean markviewalert(long id);
	

}
