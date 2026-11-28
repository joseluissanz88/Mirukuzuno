package esmeralda.projects.mirukuzuno.mirukuzunobackend.controller;

import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.dto.LiveSignalDTO;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Mobile;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.services.CronService;

@RestController
@RequestMapping("Cron")
public class CronController {

	@Autowired
	private CronService cronService;
	
	
	@PutMapping("LiveInfo/{id_mobile}")
	public ResponseEntity<?> updateLiveInfo(@PathVariable("id_mobile") long id_mobile,@Validated @RequestBody LiveSignalDTO signal) {
		
		HashMap<String, Object> datas;
		Mobile mobile;
		ResponseEntity<?> retval;
		retval = null;

		try {

				
				retval = new ResponseEntity<>("OK",HttpStatus.CREATED);
				cronService.updateLiveInfo(id_mobile, signal);
				
				
		} catch (Exception e) {

			datas = new HashMap<>();
			datas.put("message", "error to update info");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);

		}

		return retval;
		
		
		
		
	}
	
	
	@GetMapping("CheckAlert")
	public ResponseEntity<?> checkAlert() {
		
		HashMap<String, Object> datas;
		Mobile mobile;
		ResponseEntity<?> retval;
		retval = null;

		try {

				
				retval = new ResponseEntity<>("OK",HttpStatus.OK);
				cronService.checkAlert();
				
				
		} catch (Exception e) {

			datas = new HashMap<>();
			datas.put("message", "error to update info");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);

		}

		return retval;
		
		
		
		
	}
	
	
}
