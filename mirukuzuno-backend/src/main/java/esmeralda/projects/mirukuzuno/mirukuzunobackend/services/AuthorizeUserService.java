package esmeralda.projects.mirukuzuno.mirukuzunobackend.services;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.User;

public interface AuthorizeUserService {

	public abstract User getUser(); 
	public abstract boolean isAdmin();
	public abstract boolean hasRole(String role);
	
	
	
	
	
}
