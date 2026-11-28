package esmeralda.projects.mirukuzuno.mirukuzunobackend.services;

import java.util.Date;
import java.util.List;

import javax.validation.constraints.NotNull;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.dto.PinDTO;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Mobile;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Victim;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.repositories.MobileRepository;

@Service
public class MobileServiceImpl implements MobileService {

	@Autowired
	private MobileRepository mobilerepo;

	@Autowired
	private AuthorizeUserService authorizeuserservice;

	@Transactional(readOnly = true)
	@Override
	public List<Mobile> findAll() {
		// TODO Auto-generated method stub

		List<Mobile> retval;
		if (this.authorizeuserservice.isAdmin() == true) {

			retval = this.mobilerepo.findAll();

		} else {

			retval = this.mobilerepo.findByVictim((Victim) this.authorizeuserservice.getUser());

		}

		return retval;
	}

	@Transactional(readOnly = true)
	@Override
	public Mobile findById(long id) {
		// TODO Auto-generated method stub
		Mobile retval;
		if (this.authorizeuserservice.isAdmin() == true) {

			retval = this.mobilerepo.findById(id).orElse(null);
		} else {

			retval = this.mobilerepo.findByIdAndVictim(id, (Victim) this.authorizeuserservice.getUser()).orElse(null);

		}

		return retval;
	}

	@Transactional(readOnly = true)
	@Override
	public List<Mobile> findByStatus(String status) {
		// TODO Auto-generated method stub
		List<Mobile> retval;

		retval = this.mobilerepo.findByStatus(status);

		return retval;
	}

	@Transactional(readOnly = true)
	@Override
	public List<Mobile> findByAlertAndViewalert(boolean alert,boolean viewalert) {
		// TODO Auto-generated method stub

		List<Mobile> retval;

		retval = this.mobilerepo.findByAlertAndViewalert(alert,viewalert);

		return retval;

	}

	@Transactional(readOnly = true)
	@Override
	public List<Mobile> findByUpdateLessOrEqualsAndStatus(Date update,String status) {
		// TODO Auto-generated method stub

		List<Mobile> retval;

		retval = this.mobilerepo.findByUpdateLessOrEqualsAndStatus(update, status);

		return retval;

	
	
	}
	
	@Transactional(readOnly = true)
	@Override
	public List<Mobile> findByBateryLessOrEquals(byte batery) {
		// TODO Auto-generated method stub

		List<Mobile> retval;

		retval = this.mobilerepo.findByBateryLessOrEquals(batery);

		return retval;
	}


	
	@Transactional
	@Override
	public Mobile insert(Mobile mobile) {
		// TODO Auto-generated method stub

		Mobile retval;
		retval = new Mobile();
		retval.setBatery(mobile.getBatery());
		retval.setPhonenumber(mobile.getPhonenumber());
		retval.setPinok(mobile.getPinok());
		retval.setPinfail(mobile.getPinfail());
		retval.setStatus(mobile.getStatus());
		retval.setUpdate(mobile.getUpdate());
		retval.setAlert(mobile.isAlert());
		retval.setViewalert(mobile.isViewalert());
		
		if (this.authorizeuserservice.isAdmin() == true) {
			retval.setVictim(mobile.getVictim());
		} else {
			retval.setVictim((Victim) this.authorizeuserservice.getUser());
		}

		retval = this.mobilerepo.save(retval);

		return retval;
	}

	@Transactional
	@Override
	public Mobile update(long id, Mobile mobile) {
		Mobile retval;
		retval = this.findById(id);
		if (retval != null) {
			retval.setBatery(mobile.getBatery());
			retval.setPhonenumber(mobile.getPhonenumber());
			retval.setPinok(mobile.getPinok());
			retval.setPinfail(mobile.getPinfail());
			// retval.setStatus(mobile.getStatus());
			// retval.setUpdate(mobile.getUpdate());
			retval.setAlert(mobile.isAlert());
			retval.setViewalert(mobile.isViewalert());
			retval = this.mobilerepo.save(retval);
		}
		return retval;
	}

	@Transactional
	@Override
	public void deleteById(long id) {
		// TODO Auto-generated method stub

		if (this.findById(id) != null) {

			this.mobilerepo.deleteById(id);

		}

	}

	@Transactional
	@Override
	public boolean logon(long id) {
		Mobile mobile;
		boolean retval;

		retval = false;
		mobile = this.findById(id);

		if (mobile != null) {

			mobile.setStatus("LOGON");
			mobile.setUpdate(new Date());
			mobilerepo.save(mobile);
			retval = true;

		}

		return retval;
	}

	@Transactional
	@Override
	public boolean logout(long id, PinDTO pin) {
		// TODO Auto-generated method stub

		Mobile mobile;
		boolean retval;

		retval = false;
		mobile = this.findById(id);

		if (mobile != null) {

			if (mobile.getPinok() != null && mobile.getPinok().equals(pin.getPin()) == true) {

				mobile.setStatus("NORMAL LOGOUT");
				mobile.setUpdate(new Date());
				mobilerepo.save(mobile);
				retval = true;

			}

			else if (mobile.getPinfail() != null && mobile.getPinfail().equals(pin.getPin()) == true) {

				mobile.setStatus("FORCED LOGOUT");
				mobile.setUpdate(new Date());
				mobilerepo.save(mobile);
				retval = true;

			}

		}

		return retval;
	}

	@Transactional
	@Override
	public boolean activealert(long id) {
		// TODO Auto-generated method stub

		Mobile mobile;
		boolean retval;

		retval = false;
		mobile = this.findById(id);
		if (mobile != null) {
			mobile.setAlert(true);
			mobile.setViewalert(false);
			this.update(id, mobile);
			retval=true;
		}

		return retval;

	}

	@Transactional
	@Override
	public boolean deactivealert(long id) {
		// TODO Auto-generated method stub

		Mobile mobile;
		boolean retval;

		retval = false;
		mobile = this.findById(id);
		if (mobile != null) {
			mobile.setAlert(false);
			this.update(id, mobile);
			retval=true;
		}

		return retval;

		
		
	}
	
	
	@Transactional
	@Override
	public boolean markviewalert(long id) {
		// TODO Auto-generated method stub

		Mobile mobile;
		boolean retval;

		retval = false;
		mobile = this.findById(id);
		if (mobile != null) {
			mobile.setViewalert(true);
			this.update(id, mobile);
			retval=true;
		}

		return retval;

	}
	



}
