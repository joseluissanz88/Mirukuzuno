package esmeralda.projects.mirukuzuno.mirukuzunobackend.services;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.dto.LiveSignalDTO;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Coordinate;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Mobile;

@Service
public class CronServiceImpl implements CronService {

	@Autowired
	private MobileService mobileService;
	
	@Autowired
	private CoordinateService coordinateService;
	
	@Autowired
	private MailMessageService mailMessageService;
	
	@Transactional
	@Override
	public void updateLiveInfo(long id_mobile,LiveSignalDTO signal) {
		// TODO Auto-generated method stub
		
		Mobile mobile;
		Coordinate coordinate;
		
		
		mobile=this.mobileService.findById(id_mobile);
		if (mobile!=null) {
			
			mobile.setUpdate(new Date());
			mobile.setBatery(signal.getBatery());
			mobile.setStatus("LOGON");
			this.mobileService.update(mobile.getId(), mobile);
			coordinate=new Coordinate();
			coordinate.setLat(signal.getLat());
			coordinate.setLng(signal.getLng());
			coordinate.setDatetime(new Date());
			coordinate.setMobile(mobile);
			this.coordinateService.insert(coordinate);
			
			
		}
		else {
			
			throw new RuntimeException("Mobile not found");
			
		}
		
		
		
		
	}

	@Transactional(readOnly = true)
	@Override
	public void checkAlert() {
		// TODO Auto-generated method stub
		
		
		List<Mobile> mobiles;
		List<Coordinate> coordinates;
        Coordinate coordinate;
	    
	    
		
		
		mobiles=this.mobileService.findByAlertAndViewalert(true,false);
		for (int i=0;i<mobiles.size();i++) {
			coordinate=null;
			coordinates=this.coordinateService.findByToday(mobiles.get(i).getId());
			if (coordinates.size()>=1) {
				
				coordinate=coordinates.get(coordinates.size()-1);
				
				
			}
			
			mailMessageService.alertActive(mobiles.get(i),coordinate);
			
			
		}
		
		mobiles=this.mobileService.findByStatus("FORCED LOGOUT");
		for (int i=0;i<mobiles.size();i++) {
			coordinate=null;
			coordinates=this.coordinateService.findByToday(mobiles.get(i).getId());
			if (coordinates.size()>=1) {
				
				coordinate=coordinates.get(coordinates.size()-1);
				
				
			}
			
			mailMessageService.forcedLogout(mobiles.get(i),coordinate);
			
			
		}
		
		mobiles=this.mobileService.findByUpdateLessOrEqualsAndStatus(new Date((new Date()).getTime()-120000), "LOGON");
		for (int i=0;i<mobiles.size();i++) {
			coordinate=null;
			coordinates=this.coordinateService.findByToday(mobiles.get(i).getId());
			if (coordinates.size()>=1) {
				
				coordinate=coordinates.get(coordinates.size()-1);
				
				
			}
			
			mailMessageService.noSignal(mobiles.get(i),coordinate);
			
			
		}

		
		mobiles=this.mobileService.findByBateryLessOrEquals((byte)5);
		for (int i=0;i<mobiles.size();i++) {
			coordinate=null;
			coordinates=this.coordinateService.findByToday(mobiles.get(i).getId());
			if (coordinates.size()>=1) {
				
				coordinate=coordinates.get(coordinates.size()-1);
				
				
			}
			
			mailMessageService.bateryLow(mobiles.get(i));
			
			
		}

		
		
	}

}
