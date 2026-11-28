package esmeralda.projects.mirukuzuno.mirukuzunobackend.services;

import java.util.List;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Admin;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.User;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Victim;

public interface UserService {

	public abstract List<User> findAll();
	public abstract User findById(long id);	
	public abstract User findByEmail(String email);
	public abstract User getCurrentUser();	
	public abstract Admin insert(Admin admin);
	public abstract Victim insert(Victim victim);
	public abstract Admin update(long id,Admin admin);
	public abstract Victim update(long id,Victim victim);
	public abstract void deleteById(long id);
	public abstract AuthorizeUserService getAuthorizeUser();


}
