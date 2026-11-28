package esmeralda.projects.mirukuzuno.mirukuzunobackend.controller;

import java.text.ParseException;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.dto.GuardDTO;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Guard;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.services.GuardService;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.services.MailMessageService;

@RestController
@RequestMapping("/Guard")
public class GuardController {

	@Autowired
	private GuardService guardservice;

	
	@Autowired
	private ModelMapper modelMapper;

	
	
	
	@GetMapping("/Guard")
	public ResponseEntity<?> findAll() {

		HashMap<String, Object> datas;
		ResponseEntity<?> retval;

		try {
			retval = new ResponseEntity<>(
					this.guardservice.findAll().stream().map(this::convertToDto).collect(Collectors.toList()),
					HttpStatus.OK);
			
			
			
			
		} catch (DataAccessException e) {

			datas = new HashMap<>();
			datas.put("message", "error to access to guards");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);

		}
		return retval;

	}

	@GetMapping("/Guard/{id}")
	public ResponseEntity<?> findById(@PathVariable("id") long id) {

		Guard guard;
		HashMap<String, Object> datas;
		ResponseEntity<?> retval;

		try {
			guard = this.guardservice.findById(id);
			if (guard != null) {

				retval = new ResponseEntity<>(this.convertToDto(guard), HttpStatus.OK);

			} else {

				datas = new HashMap<>();
				datas.put("message", "guard not found");
				datas.put("error", "");
				retval = new ResponseEntity<>(datas, HttpStatus.NOT_FOUND);

			}
		} catch (DataAccessException e) {

			datas = new HashMap<>();
			datas.put("message", "error to access to guards");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);

		}
		return retval;

	}

	@PostMapping("/Guard")
	public ResponseEntity<?> insert(@Validated @RequestBody GuardDTO dto) {

		HashMap<String, Object> datas;
		ResponseEntity<?> retval;
		Guard guard;
		retval = null;

		try {

			guard=this.guardservice.insert(this.convertToEntity(dto));
			retval = new ResponseEntity<>(this.convertToDto(guard),
					HttpStatus.CREATED);

		} catch (Exception e) {

			datas = new HashMap<>();
			datas.put("message", "error to insert the guard");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);

		}

		return retval;

	}

	@PutMapping("/Guard/{id}")
	public ResponseEntity<?> update(@PathVariable("id") long id, @Validated @RequestBody GuardDTO dto) {

		HashMap<String, Object> datas;
		Guard guard;
		ResponseEntity<?> retval;
		retval = null;

		try {

			guard = this.convertToEntity(dto);
			guard = this.guardservice.update(id, guard);

			if (guard != null) {

				retval = new ResponseEntity<>(this.convertToDto(guard),
						HttpStatus.CREATED);

			} else {
				datas = new HashMap<>();
				datas.put("message", "guard not found");
				datas.put("error", "");
				retval = new ResponseEntity<>(datas, HttpStatus.NOT_FOUND);

			}

		} catch (Exception e) {

			datas = new HashMap<>();
			datas.put("message", "error to update the guard");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);

		}

		return retval;

	}

	
	@DeleteMapping("/Guard/{id}")
	public ResponseEntity<?> delete(@PathVariable("id") long id) {

		HashMap<String, Object> datas;
		ResponseEntity<?> retval;
		retval = new ResponseEntity<>(HttpStatus.NO_CONTENT);




		try {

			
			this.guardservice.deleteById(id);
			
			
			

		} catch (Exception e) {

			datas = new HashMap<>();
			datas.put("message", "error to delete the guard");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);

		}

		return retval;

	}
		
	private GuardDTO convertToDto(Guard entity) {
		GuardDTO retval;
		retval = null;

		if (entity != null) {

			retval = modelMapper.map(entity, GuardDTO.class);
			retval.getVictim().setPassword("");
		}
		return retval;
	}

	private Guard convertToEntity(GuardDTO dto) throws ParseException {
		Guard retval;
		retval = null;

		retval = modelMapper.map(dto, Guard.class);

		return retval;
	}

}
