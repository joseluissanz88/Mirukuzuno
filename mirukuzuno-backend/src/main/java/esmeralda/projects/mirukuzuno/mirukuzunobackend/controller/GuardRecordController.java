package esmeralda.projects.mirukuzuno.mirukuzunobackend.controller;

import java.util.HashMap;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.dto.DateRecordDTO;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.dto.VictimRecordDTO;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.VictimRecord;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.services.GuardRecordService;

@RestController
@RequestMapping("/GuardRecord")
public class GuardRecordController {
	
	@Autowired
	private ModelMapper modelMapper;

	@Autowired
	private GuardRecordService guardRecordService;
	
	@GetMapping("/GuardRecord")
	public ResponseEntity<?> findAll(@RequestParam("token") String token) {

		
		HashMap<String, Object> datas;
		ResponseEntity<?> retval;
		try {
			retval = new ResponseEntity<>(
					this.guardRecordService.findAll(token).stream().map(this::convertToDateRecordDTO).collect(Collectors.toList()),
					HttpStatus.OK);
			// .stream().map(this::convertToDto).collect(Collectors.toList())

		} catch (DataAccessException e) {

			datas = new HashMap<>();
			datas.put("message", "error to access to record");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return retval;


	}
	
	@GetMapping("/GuardRecord/{id}")
	public ResponseEntity<?> findById(@RequestParam("token") String token,@PathVariable("id") long id) {

		
		HashMap<String, Object> datas;
		VictimRecord victimrecord;
		ResponseEntity<?> retval;
		try {

			victimrecord = this.guardRecordService.findById(token,id);
			if (victimrecord != null) {
				retval = new ResponseEntity<>(this.convertToDto(victimrecord), HttpStatus.OK);
			} else {

				datas = new HashMap<>();
				datas.put("message", "record not found");
				datas.put("error", "");
				retval = new ResponseEntity<>(datas, HttpStatus.NOT_FOUND);

			}
		} catch (DataAccessException e) {

			datas = new HashMap<>();
			datas.put("message", "error to access to record");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return retval;



	}
	private VictimRecordDTO convertToDto(VictimRecord entity) {
		VictimRecordDTO retval;
		retval = null;
		
		if (entity != null) {

			retval = modelMapper.map(entity, VictimRecordDTO.class);
			retval.getVictim().setPassword("");
			
		}
		return retval;
	}
	

	private VictimRecord convertToEntity(VictimRecordDTO dto) {
	    VictimRecord retval;
		retval = null;
		
        retval = modelMapper.map(dto, VictimRecord.class);

		return retval;
	}	
	

	private DateRecordDTO  convertToDateRecordDTO(VictimRecord entity) {
		DateRecordDTO retval;
		retval = null;
		
		if (entity != null) {

			retval = modelMapper.map(entity, DateRecordDTO.class);
			retval.getVictim().setPassword("");
		}
		return retval;
	}

	

}
