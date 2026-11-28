package esmeralda.projects.mirukuzuno.mirukuzunobackend.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Victim;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.VictimRecord;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.repositories.VictimRecordRepository;

@Service
public class VictimRecordServiceImpl implements VictimRecordService {

	@Autowired
	private VictimRecordRepository victimrecordrepo;

	@Autowired
	private AuthorizeUserService authorizuserservice;

	@Override
	public List<VictimRecord> findAll() {

		List<VictimRecord> retval;

		if (this.authorizuserservice.isAdmin() == true) {

			retval = this.victimrecordrepo.findAll();

		} else {

			retval = this.victimrecordrepo.findByVictim((Victim) this.authorizuserservice.getUser());

		}

		return retval;
	}

	@Override
	public VictimRecord findById(long id) {
		// TODO Auto-generated method stub
		VictimRecord retval;

		if (this.authorizuserservice.isAdmin() == true) {

			retval = this.victimrecordrepo.findById(id).orElse(null);

		} else {

			retval = this.victimrecordrepo.findByIdAndVictim(id, (Victim) this.authorizuserservice.getUser())
					.orElse(null);

		}

		return retval;
	}

	@Override
	public VictimRecord insert(VictimRecord victimrecord) {
		// TODO Auto-generated method stub
		VictimRecord retval;

		retval = new VictimRecord();
		retval.setId(0);
		retval.setDate(victimrecord.getDate());
		retval.setEncripteddata(victimrecord.getEncripteddata());
		retval.setPostencriptedhash(victimrecord.getPostencriptedhash());
		retval.setPreencriptedhash(victimrecord.getPreencriptedhash());
		if (this.authorizuserservice.isAdmin() == true) {

			retval.setVictim(victimrecord.getVictim());

		} else {

			retval.setVictim((Victim) this.authorizuserservice.getUser());

		}

		retval = this.victimrecordrepo.save(retval);

		return retval;
	}

	@Override
	public VictimRecord update(long id, VictimRecord victimrecord) {
		// TODO Auto-generated method stub
		VictimRecord retval;

		retval = this.findById(id);
		if (retval != null) {

			retval.setDate(victimrecord.getDate());
			retval.setEncripteddata(victimrecord.getEncripteddata());
			retval.setPostencriptedhash(victimrecord.getPostencriptedhash());
			retval.setPreencriptedhash(victimrecord.getPreencriptedhash());
			retval.setVictim(victimrecord.getVictim());
			retval = this.victimrecordrepo.save(retval);

		}
		return retval;
	}

	@Override
	public void deleteById(long id) {
		// TODO Auto-generated method stub

		if (this.findById(id) != null) {

			this.victimrecordrepo.deleteById(id);
		}

	}

}
