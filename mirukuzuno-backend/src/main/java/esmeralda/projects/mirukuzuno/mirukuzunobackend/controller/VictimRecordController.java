package esmeralda.projects.mirukuzuno.mirukuzunobackend.controller;

import java.util.HashMap;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.dto.DateRecordDTO;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.dto.MobileDTO;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.dto.VictimRecordDTO;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Mobile;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.VictimRecord;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.services.VictimRecordService;

@RestController
@RequestMapping("/VictimRecord")
public class VictimRecordController {

	@Autowired
	private ModelMapper modelMapper;
	
	@Autowired
	private VictimRecordService victimrecordservice;
	
	
	@GetMapping("/VictimRecord")
	public ResponseEntity<?> findAll() {
		
		HashMap<String, Object> datas;
		ResponseEntity<?> retval;
		try {
			retval = new ResponseEntity<>(
					this.victimrecordservice.findAll().stream().map(this::convertToDateRecordDTO).collect(Collectors.toList()),
					HttpStatus.OK);
			// .stream().map(this::convertToDto).collect(Collectors.toList())

		} catch (DataAccessException e) {

			datas = new HashMap<>();
			datas.put("message", "error to access to victim record");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return retval;

		
	}
	
	
	
	@GetMapping("/VictimRecord/{id}")
	public ResponseEntity<?> findById(@PathVariable("id") long id) {

		HashMap<String, Object> datas;
		VictimRecord victimrecord;
		ResponseEntity<?> retval;
		try {

			victimrecord = this.victimrecordservice.findById(id);
			if (victimrecord != null) {
				retval = new ResponseEntity<>(this.convertToDto(victimrecord), HttpStatus.OK);
			} else {

				datas = new HashMap<>();
				datas.put("message", "victim record not found");
				datas.put("error", "");
				retval = new ResponseEntity<>(datas, HttpStatus.NOT_FOUND);

			}
		} catch (DataAccessException e) {

			datas = new HashMap<>();
			datas.put("message", "error to access to victim record");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return retval;

	}
	
	
	@PostMapping("/VictimRecord")
	public ResponseEntity<?> insert(@Validated @RequestBody VictimRecordDTO dto) {

		HashMap<String, Object> datas;
		VictimRecord victimrecord;
		ResponseEntity<?> retval;
		retval = null;

		try {
			victimrecord = this.convertToEntity(dto);


				retval = new ResponseEntity<>(this.convertToDto(this.victimrecordservice.insert(victimrecord)),HttpStatus.CREATED);

		} catch (Exception e) {

			datas = new HashMap<>();
			datas.put("message", "error to insert the victim record");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);

		}

		return retval;

	}
	
	
	@PutMapping("/VictimRecord/{id}")
	public ResponseEntity<?> update(@PathVariable("id") long id, @Validated @RequestBody VictimRecordDTO dto) {

		HashMap<String, Object> datas;
		VictimRecord victimrecord;
		ResponseEntity<?> retval;
		retval = null;

		try {
			victimrecord = this.convertToEntity(dto);

		
				victimrecord =this.victimrecordservice.update(id,victimrecord);

				
				
		

			if (victimrecord!=null) {
				
				retval = new ResponseEntity<>(this.convertToDto(victimrecord),HttpStatus.CREATED);
				
			}
			else {
				
				datas = new HashMap<>();
				datas.put("message", "victim record not found");
				datas.put("error", "");
				retval = new ResponseEntity<>(datas, HttpStatus.NOT_FOUND);
			}
			
		} catch (Exception e) {

			datas = new HashMap<>();
			datas.put("message", "error to update the victim record");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);

		}

		return retval;

	}

	@DeleteMapping("/VictimRecord/{id}")
	public ResponseEntity<?> delete(@PathVariable("id") long id) {

		HashMap<String, Object> datas;
		ResponseEntity<?> retval;
		retval = new ResponseEntity<>(HttpStatus.NO_CONTENT);

		try {

			this.victimrecordservice.deleteById(id);
		} catch (Exception e) {

			datas = new HashMap<>();
			datas.put("message", "error to delete the mobile");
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
