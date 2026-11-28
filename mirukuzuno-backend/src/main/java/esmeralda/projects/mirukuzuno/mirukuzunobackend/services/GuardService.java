package esmeralda.projects.mirukuzuno.mirukuzunobackend.services;

import java.util.List;
import java.util.Optional;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Guard;

public interface GuardService {
	
	
	public abstract List<Guard> findAll();
	public abstract Guard findById(long id);
	public abstract Guard insert(Guard guard);
	public abstract Guard update(long id,Guard guard);
	public abstract void deleteById(long id);
	

}
