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
import org.springframework.web.bind.annotation.RestController;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.dto.MobileDTO;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.dto.PinDTO;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.dto.UserDTO;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Admin;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Mobile;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.User;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Victim;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.services.MobileService;

@RestController
@RequestMapping("/Mobile")
public class MobileController {
	
	@Autowired
	private MobileService mobileservice;
	
	@Autowired
	private ModelMapper modelMapper;
	
	
	
	@GetMapping("/Mobile")
	public ResponseEntity<?> findAll() {

		HashMap<String, Object> datas;
		ResponseEntity<?> retval;
		try {
			retval = new ResponseEntity<>(
					this.mobileservice.findAll().stream().map(this::convertToDto).collect(Collectors.toList()),
					HttpStatus.OK);
			// .stream().map(this::convertToDto).collect(Collectors.toList())

		} catch (DataAccessException e) {

			datas = new HashMap<>();
			datas.put("message", "error to access to mobiles");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return retval;

	}

	@GetMapping("/Mobile/{id}")
	public ResponseEntity<?> findById(@PathVariable("id") long id) {

		HashMap<String, Object> datas;
		Mobile mobile;
		ResponseEntity<?> retval;
		try {

			mobile = this.mobileservice.findById(id);
			if (mobile != null) {
				retval = new ResponseEntity<>(this.convertToDto(mobile), HttpStatus.OK);
			} else {

				datas = new HashMap<>();
				datas.put("message", "mobile not found");
				datas.put("error", "");
				retval = new ResponseEntity<>(datas, HttpStatus.NOT_FOUND);

			}
		} catch (DataAccessException e) {

			datas = new HashMap<>();
			datas.put("message", "error to access to mobile");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return retval;

	}

	@PostMapping("/Mobile")
	public ResponseEntity<?> insert(@Validated @RequestBody MobileDTO dto) {

		HashMap<String, Object> datas;
		Mobile mobile;
		ResponseEntity<?> retval;
		retval = null;

		try {
			mobile = this.convertToEntity(dto);


				retval = new ResponseEntity<>(this.convertToDto(this.mobileservice.insert(mobile)),HttpStatus.CREATED);

		} catch (Exception e) {

			datas = new HashMap<>();
			datas.put("message", "error to insert the mobile");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);

		}

		return retval;

	}

	@PutMapping("/Mobile/{id}")
	public ResponseEntity<?> update(@PathVariable("id") long id, @Validated @RequestBody MobileDTO dto) {

		HashMap<String, Object> datas;
		Mobile mobile;
		ResponseEntity<?> retval;
		retval = null;

		try {
			mobile = this.convertToEntity(dto);

		
				mobile =this.mobileservice.update(id,mobile);

				
				
		

			if (mobile!=null) {
				
				retval = new ResponseEntity<>(this.convertToDto(mobile),HttpStatus.CREATED);
				
			}
			else {
				
				datas = new HashMap<>();
				datas.put("message", "mobile not found");
				datas.put("error", "");
				retval = new ResponseEntity<>(datas, HttpStatus.NOT_FOUND);
			}
			
		} catch (Exception e) {

			datas = new HashMap<>();
			datas.put("message", "error to update the mobile");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);

		}

		return retval;

	}

	@DeleteMapping("/Mobile/{id}")
	public ResponseEntity<?> delete(@PathVariable("id") long id) {

		HashMap<String, Object> datas;
		ResponseEntity<?> retval;
		retval = new ResponseEntity<>(HttpStatus.NO_CONTENT);

		try {

			this.mobileservice.deleteById(id);
		} catch (Exception e) {

			datas = new HashMap<>();
			datas.put("message", "error to delete the mobile");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);

		}
		return retval;

	}

	
	
	@PutMapping("/Logon/{id}")
	public ResponseEntity<?> logon(@PathVariable("id") long id) {

		HashMap<String, Object> datas;
		Mobile mobile;
		ResponseEntity<?> retval;
		retval = null;

		try {
				
			retval = new ResponseEntity<>(this.mobileservice.logon(id),HttpStatus.CREATED);
				
			
		} catch (Exception e) {

			datas = new HashMap<>();
			datas.put("message", "error to logon the mobile");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);

		}

		return retval;

	}
	
	
	
	@PutMapping("/Logout/{id}")
	public ResponseEntity<?> logout(@PathVariable("id") long id, @Validated @RequestBody PinDTO dto) {

		HashMap<String, Object> datas;
		Mobile mobile;
		ResponseEntity<?> retval;
		retval = null;

		try {
				
			retval = new ResponseEntity<>(this.mobileservice.logout(id, dto),HttpStatus.CREATED);
				
			
		} catch (Exception e) {

			datas = new HashMap<>();
			datas.put("message", "error to logout the mobile");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);

		}

		return retval;

	}
	
	
	@PutMapping("/ActiveAlert/{id}")
	public ResponseEntity<?> activeAlert(@PathVariable("id") long id) {

		HashMap<String, Object> datas;
		Mobile mobile;
		ResponseEntity<?> retval;
		retval = null;

		try {
				
			retval = new ResponseEntity<>(this.mobileservice.activealert(id),HttpStatus.CREATED);
				
			
		} catch (Exception e) {

			datas = new HashMap<>();
			datas.put("message", "error to active alert");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);

		}

		return retval;

	}
	
	@PutMapping("/DeactiveAlert/{id}")
	public ResponseEntity<?> deactiveAlert(@PathVariable("id") long id) {

		HashMap<String, Object> datas;
		Mobile mobile;
		ResponseEntity<?> retval;
		retval = null;

		try {
				
			retval = new ResponseEntity<>(this.mobileservice.deactivealert(id),HttpStatus.CREATED);
				
			
		} catch (Exception e) {

			datas = new HashMap<>();
			datas.put("message", "error to deactive alert");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);

		}

		return retval;

	}
	
	@PutMapping("/MarkViewAlert/{id}")
	public ResponseEntity<?> markViewAlert(@PathVariable("id") long id) {

		HashMap<String, Object> datas;
		Mobile mobile;
		ResponseEntity<?> retval;
		retval = null;

		try {
				
			retval = new ResponseEntity<>(this.mobileservice.markviewalert(id),HttpStatus.CREATED);
				
			
		} catch (Exception e) {

			datas = new HashMap<>();
			datas.put("message", "error to mark view alert");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);

		}

		return retval;

	}
	
	
	
	private MobileDTO convertToDto(Mobile entity) {
		MobileDTO retval;
		retval = null;
		
		if (entity != null) {

			retval = modelMapper.map(entity, MobileDTO.class);
		}
		return retval;
	}

	private Mobile convertToEntity(MobileDTO dto) throws ParseException {
	    Mobile retval;
		retval = null;
		
        retval = modelMapper.map(dto, Mobile.class);

		return retval;
	}
	
}
