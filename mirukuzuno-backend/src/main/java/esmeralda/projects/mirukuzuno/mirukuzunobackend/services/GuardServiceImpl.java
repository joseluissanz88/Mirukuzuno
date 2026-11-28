package esmeralda.projects.mirukuzuno.mirukuzunobackend.services;

import java.util.Date;
import java.util.List;

import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Guard;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Victim;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.repositories.GuardRepository;

@Service
public class GuardServiceImpl implements GuardService {

	@Autowired
	private GuardRepository guardrepo;

	@Autowired
	private AuthorizeUserService authorizeuserservice;

	@Autowired
	private MailMessageService mailmessageservice;

	@Transactional(readOnly = true)
	@Override
	public List<Guard> findAll() {

		List<Guard> retval;

		if (this.authorizeuserservice.isAdmin() == true) {

			retval = this.guardrepo.findAll();

		} else {

			retval = this.guardrepo.findByVictim((Victim) this.authorizeuserservice.getUser());

		}

		return retval;
	}

	@Transactional(readOnly = true)
	@Override
	public Guard findById(long id) {
		Guard retval;

		if (this.authorizeuserservice.isAdmin() == true) {

			retval = this.guardrepo.findById(id).orElse(null);

		} else {

			retval = this.guardrepo.findByIdAndVictim(id, (Victim) this.authorizeuserservice.getUser()).orElse(null);

		}

		return retval;
	}

	@Transactional
	@Override
	public Guard insert(Guard guard) {

		Guard retval;
		retval = new Guard();
		retval.setEmail(guard.getEmail());
		retval.setName(guard.getName());
		retval.setPhone(guard.getPhone());
		retval.setToken(DigestUtils.sha256Hex(guard.getName() + (new Date().toString())));
		if (this.authorizeuserservice.isAdmin() == true) {

			retval.setVictim(guard.getVictim());

		} else {

			retval.setVictim((Victim) this.authorizeuserservice.getUser());

		}

		retval = this.guardrepo.save(retval);
		this.mailmessageservice.guardAddedMessage(retval);

		return retval;
	}

	@Transactional
	@Override
	public Guard update(long id, Guard guard) {

		Guard retval;
		retval = this.findById(id);
		if (retval != null) {

			retval.setEmail(guard.getEmail());
			retval.setName(guard.getName());
			retval.setPhone(guard.getPhone());
			retval = this.guardrepo.save(retval);

		}

		return retval;
	}

	@Transactional
	@Override
	public void deleteById(long id) {
		// TODO Auto-generated method stub
		if (this.findById(id) != null) {

			this.guardrepo.deleteById(id);

		}
	}

}
