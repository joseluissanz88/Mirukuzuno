package esmeralda.projects.mirukuzuno.mirukuzunobackend.services;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Coordinate;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Mobile;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Victim;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.repositories.CoordinateRepository;

@Service
public class CoordinateServiceImpl implements CoordinateService {

	@Autowired
	private CoordinateRepository coordinaterepo;

	@Autowired
	private AuthorizeUserService authorizeuserservice;

	@Transactional(readOnly = true)
	@Override
	public List<Coordinate> findAll() {
		// TODO Auto-generated method stub

		Mobile mobile;
		List<Coordinate> retval;

		retval = new ArrayList<>();
		mobile = null;

		if (this.authorizeuserservice.isAdmin() == true) {

			retval = this.coordinaterepo.findAll();

		} else {
			try {
				mobile = ((Victim) this.authorizeuserservice.getUser()).getMobile();

			} catch (Exception e) {

			}

			retval = this.coordinaterepo.findByMobile(mobile);

		}

		return retval;
	}

	@Override
	public Coordinate findById(long id) {
		// TODO Auto-generated method stub

		Mobile mobile;
		Coordinate retval;

		retval = null;
		mobile = null;

		if (this.authorizeuserservice.isAdmin() == true) {

			retval = this.coordinaterepo.findById(id).orElse(null);

		} else {
			try {
				mobile = ((Victim) this.authorizeuserservice.getUser()).getMobile();

			} catch (Exception e) {

			}

			retval = this.coordinaterepo.findByIdAndMobile(id, mobile).orElse(null);

		}

		return retval;

	}

	@Override
	public List<Coordinate> findByToday(long id_mobile) {
		// TODO Auto-generated method stub

		Calendar calendar;
		Date start;
		Date end;

		calendar = Calendar.getInstance();
		calendar.set(Calendar.HOUR_OF_DAY, 0);
		calendar.set(Calendar.MINUTE, 0);
		calendar.set(Calendar.SECOND, 0);

		start = calendar.getTime();

		calendar = Calendar.getInstance();
		calendar.set(Calendar.HOUR_OF_DAY, 23);
		calendar.set(Calendar.MINUTE, 59);
		calendar.set(Calendar.SECOND, 58);

		end = calendar.getTime();

		return this.coordinaterepo.findBetweenDateAndIdMobile(start, end, id_mobile);
	}

	
	@Override
	public List<Coordinate> findByDay(long id_mobile, Date day) {
	
		Calendar calendar;
		Date start;
		Date end;

		calendar = Calendar.getInstance();
		calendar.setTime(day);
		calendar.set(Calendar.HOUR_OF_DAY, 0);
		calendar.set(Calendar.MINUTE, 0);
		calendar.set(Calendar.SECOND, 0);

		start = calendar.getTime();

		calendar = Calendar.getInstance();
		calendar.setTime(day);
		calendar.set(Calendar.HOUR_OF_DAY, 23);
		calendar.set(Calendar.MINUTE, 59);
		calendar.set(Calendar.SECOND, 58);

		end = calendar.getTime();

		return this.coordinaterepo.findBetweenDateAndIdMobile(start, end, id_mobile);
		
	}
	
	
	@Override
	public Coordinate insert(Coordinate coordinate) {
		// TODO Auto-generated method stub

		Mobile mobile;
		Coordinate retval;

		retval = null;
		mobile = null;

		retval = new Coordinate();
		retval.setId(0);
		retval.setLat(coordinate.getLat());
		retval.setLng(coordinate.getLng());
		retval.setDatetime(new Date());

		if (this.authorizeuserservice.isAdmin() == true) {

			retval.setMobile(coordinate.getMobile());
		}
		else {
			
			try {
				mobile = ((Victim) this.authorizeuserservice.getUser()).getMobile();

			} catch (Exception e) {

			}
			
			retval.setMobile(mobile);
			
		}
		retval = this.coordinaterepo.save(coordinate);
		return retval;
	}



}
