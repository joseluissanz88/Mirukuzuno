package esmeralda.projects.mirukuzuno.mirukuzunobackend.services;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.exception.DataException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Admin;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.User;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Victim;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.repositories.AdminRepository;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.repositories.UserRepository;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.repositories.VictimRepository;

@Service
public class UserServiceImpl implements UserService, UserDetailsService {

	@Autowired
	private UserRepository userrepo;

	@Autowired
	private AuthorizeUserService authorizeuserservice;

	@Autowired
	private AdminRepository adminRepository;

	@Autowired
	private VictimRepository victimRepository;

	@Autowired
	private BCryptPasswordEncoder passwordEncoder;

	@Transactional(readOnly = true)
	@Override
	public List<User> findAll() {
		// TODO Auto-generated method stub

		List<User> retval;
		retval = new ArrayList<>();

		if (this.authorizeuserservice.isAdmin() == true) {

			retval = this.userrepo.findAll();

		} else if (this.authorizeuserservice.hasRole("ROLE_VICTIM") == true) {

			retval.add(((Victim) this.authorizeuserservice.getUser()));

		}

		return retval;
	}

	@Transactional(readOnly = true)
	@Override
	public User findById(long id) {
		// TODO Auto-generated method stub

		User retval;
		retval = null;

		if (this.authorizeuserservice.isAdmin() == true || this.authorizeuserservice.getUser().getId() == id) {

			retval = this.userrepo.findById(id).orElse(null);

		} else if (this.authorizeuserservice.hasRole("ROLE_VICTIM") == true
				&& this.authorizeuserservice.getUser().getId() == id) {

			retval = ((Victim) this.authorizeuserservice.getUser());
		}

		return retval;
	}

	@Transactional(readOnly = true)
	@Override
	public User findByEmail(String email) {

		return this.userrepo.findByEmail(email).orElse(null);
	}

	@Transactional(readOnly = true)
	@Override
	public User getCurrentUser() {
		// TODO Auto-generated method stub
		return this.authorizeuserservice.getUser();
	}

	
	
	@Transactional
	@Override
	public Admin insert(Admin admin) {

		Admin retval;
		retval = null;
		if (this.authorizeuserservice.isAdmin() == true) {
			retval = new Admin();
			retval.setId(0);
			retval.setEmail(admin.getEmail());
			retval.setPassword(passwordEncoder.encode(admin.getPassword()));
			retval.setRole(admin.getRole());
			retval.setName(admin.getName());
			retval.setLastname(admin.getLastname());
			retval = this.adminRepository.save(retval);
		} else {

			throw new DataException("Has not permision", new SQLException());
		}
		return retval;
	}

	@Transactional
	@Override
	public Victim insert(Victim victim) {

		Victim retval;
		retval = null;
		retval = new Victim();
		retval.setId(0);
		retval.setEmail(victim.getEmail());
		retval.setPassword(passwordEncoder.encode(victim.getPassword()));
		retval.setRole(victim.getRole());
		retval.setName(victim.getName());
		retval.setLastname(victim.getLastname());
		retval = this.victimRepository.save(retval);

		return retval;

	}



	@Transactional
	@Override
	public Admin update(long id, Admin admin) {
		Admin retval;
		retval = null;
		if (this.authorizeuserservice.isAdmin() == true) {

			retval = this.adminRepository.findById(id).orElse(null);
			if (retval != null) {
				//retval.setEmail(admin.getEmail());
				retval.setPassword(passwordEncoder.encode(admin.getPassword()));
				retval.setName(admin.getName());
				retval.setLastname(admin.getLastname());
				retval = this.adminRepository.save(retval);
			}

		} else {

			throw new DataException("Has not permision", new SQLException());
		}

		return retval;
	}

	@Transactional
	@Override
	public Victim update(long id, Victim victim) {

		Victim retval;
		retval = null;
		if (this.authorizeuserservice.isAdmin() == true) {

			retval = this.victimRepository.findById(id).orElse(null);
		} else if (this.authorizeuserservice.hasRole("ROLE_VICTIM") == true
				&& this.authorizeuserservice.getUser().getId() == id) {

			retval = (Victim) this.authorizeuserservice.getUser();

		} else {

			throw new DataException("Has not permision", new SQLException());
		}

		if (retval != null) {
			//retval.setEmail(victim.getEmail());
			retval.setPassword(passwordEncoder.encode(victim.getPassword()));
			retval.setName(victim.getName());
			retval.setLastname(victim.getLastname());
			retval = this.victimRepository.save(retval);
		}

		return retval;

	}



	@Transactional
	@Override
	public void deleteById(long id) {
		// TODO Auto-generated method stub
		if (this.findById(id) != null) {
			this.userrepo.deleteById(id);
		}

	}

	@Override
	public AuthorizeUserService getAuthorizeUser() {

		return this.authorizeuserservice;

	}

	@Transactional(readOnly = true)
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

		User user;
		List<SimpleGrantedAuthority> roles;
		UserDetails retval;

		retval = null;
		user = this.findByEmail(username);
		if (user != null) {
			roles = new ArrayList<>();
			roles.add(new SimpleGrantedAuthority(user.getRole().getName()));
			retval = new org.springframework.security.core.userdetails.User(user.getEmail(), user.getPassword(), roles);

		} else {
			throw new UsernameNotFoundException("Username Not Found");
		}

		return retval;
	}

}
