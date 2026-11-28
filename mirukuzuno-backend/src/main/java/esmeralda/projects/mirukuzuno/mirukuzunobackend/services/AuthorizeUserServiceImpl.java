package esmeralda.projects.mirukuzuno.mirukuzunobackend.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.User;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.repositories.UserRepository;

@Service
public class AuthorizeUserServiceImpl implements AuthorizeUserService {

	@Autowired
	private UserRepository userRepository;
	
	@Transactional(readOnly = true)
	@Override
	public User getUser() {
		
		Authentication authentication;
		User retval;
		
		retval=null;
		
		authentication=SecurityContextHolder.getContext().getAuthentication();
		if (authentication!=null && authentication.isAuthenticated()==true &&  !(authentication instanceof AnonymousAuthenticationToken)) {
		
			retval=userRepository.findByEmail(authentication.getName()).orElse(null);
			
			
		}
		
		return retval;
	}

	@Override
	public boolean isAdmin() {

		boolean retval;
		retval=this.hasRole("ROLE_ADMIN");
		
		return retval;
	}

	@Override
	public boolean hasRole(String role) {
	
		User user;
		boolean retval;
		
		retval=false;
		user=this.getUser();
		
		retval=user.getRole().getName().equalsIgnoreCase(role);
		
		
		return retval;
	}

}
