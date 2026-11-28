package esmeralda.projects.mirukuzuno.mirukuzunobackend.controller;

import java.text.ParseException;
import java.util.HashMap;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.dto.UserDTO;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Admin;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.User;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Victim;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.services.UserService;

@RestController
@RequestMapping("/User")
public class UserController {

	@Autowired
	private UserService userService;

	@Autowired
	private ModelMapper modelMapper;

	@GetMapping("/User")
	public ResponseEntity<?> findAll() {

		HashMap<String, Object> datas;
		ResponseEntity<?> retval;
		try {
			retval = new ResponseEntity<>(
					this.userService.findAll().stream().map(this::convertToDto).collect(Collectors.toList()),
					HttpStatus.OK);
			// .stream().map(this::convertToDto).collect(Collectors.toList())

		} catch (DataAccessException e) {

			datas = new HashMap<>();
			datas.put("message", "error to access to users");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return retval;

	}

	@GetMapping("/User/{id}")
	public ResponseEntity<?> findById(@PathVariable("id") long id) {

		HashMap<String, Object> datas;
		User user;
		ResponseEntity<?> retval;
		try {

			user = this.userService.findById(id);
			if (user != null) {
				retval = new ResponseEntity<>(this.convertToDto(user), HttpStatus.OK);
			} else {

				datas = new HashMap<>();
				datas.put("message", "user not found");
				datas.put("error", "");
				retval = new ResponseEntity<>(datas, HttpStatus.NOT_FOUND);

			}
		} catch (DataAccessException e) {

			datas = new HashMap<>();
			datas.put("message", "error to access to user");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return retval;

	}

	
	
	@GetMapping("/CurrentUser")
	public ResponseEntity<?> getCurrentUser() {

		HashMap<String, Object> datas;
		User user;
		ResponseEntity<?> retval;
		try {

			user = this.userService.getCurrentUser();
			if (user != null) {
				retval = new ResponseEntity<>(this.convertToDto(user), HttpStatus.OK);
			} else {

				datas = new HashMap<>();
				datas.put("message", "user not found");
				datas.put("error", "");
				retval = new ResponseEntity<>(datas, HttpStatus.NOT_FOUND);

			}
		} catch (DataAccessException e) {

			datas = new HashMap<>();
			datas.put("message", "error to access to user");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return retval;

	}

	
	
	
	@PostMapping("/User")
	public ResponseEntity<?> insert(@Validated @RequestBody UserDTO dto) {

		HashMap<String, Object> datas;
		User user;
		ResponseEntity<?> retval;
		retval = null;

		try {
			user = this.convertToEntity(dto);

			if (user.getRole().getName().equalsIgnoreCase("ROLE_ADMIN") == true) {

				retval = new ResponseEntity<>(this.convertToDto(this.userService.insert((Admin) user)),
						HttpStatus.CREATED);

			} else {

				retval = new ResponseEntity<>(this.convertToDto(this.userService.insert((Victim) user)),
						HttpStatus.CREATED);

			} 
		} catch (Exception e) {

			datas = new HashMap<>();
			datas.put("message", "error to insert the user");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);

		}

		return retval;

	}

	@PutMapping("/User/{id}")
	public ResponseEntity<?> update(@PathVariable("id") long id, @Validated @RequestBody UserDTO dto) {

		HashMap<String, Object> datas;
		User user;
		ResponseEntity<?> retval;
		retval = null;

		try {
			user = this.convertToEntity(dto);

			if (user.getRole().getName().equalsIgnoreCase("ROLE_ADMIN") == true) {

				//retval = new ResponseEntity<>(this.convertToDto(this.userService.update(id,(Admin) user)),
				//		HttpStatus.CREATED);

				
				user =this.userService.update(id,(Admin) user);

				
				
			} else  {

				//retval = new ResponseEntity<>(this.convertToDto(this.userService.update(id,(Victim) user)),
				//		HttpStatus.CREATED);
				
				user =this.userService.update(id,(Victim) user);

			} 

			if (user!=null) {
				
				retval = new ResponseEntity<>(this.convertToDto(user),HttpStatus.CREATED);
				
			}
			else {
				
				datas = new HashMap<>();
				datas.put("message", "user not found");
				datas.put("error", "");
				retval = new ResponseEntity<>(datas, HttpStatus.NOT_FOUND);
			}
			
		} catch (Exception e) {

			datas = new HashMap<>();
			datas.put("message", "error to update the user");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);

		}

		return retval;

	}

	@DeleteMapping("/User/{id}")
	public ResponseEntity<?> delete(@PathVariable("id") long id) {

		HashMap<String, Object> datas;
		ResponseEntity<?> retval;
		retval = new ResponseEntity<>(HttpStatus.NO_CONTENT);

		try {

			this.userService.deleteById(id);
		} catch (Exception e) {

			datas = new HashMap<>();
			datas.put("message", "error to delete the user");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);

		}
		return retval;

	}

	private UserDTO convertToDto(User entity) {
		UserDTO retval;
		retval = null;
		
		if (entity != null) {

			retval = modelMapper.map(entity, UserDTO.class);
			retval.setPassword("");
		}
		return retval;
	}

	private User convertToEntity(UserDTO dto) throws ParseException {
		User retval;
		retval = null;
		
		if (dto != null) {

			if (dto.getRole().getName().equalsIgnoreCase("ROLE_ADMIN") == true) {

				retval = modelMapper.map(dto, Admin.class);

			} else {

				retval = modelMapper.map(dto, Victim.class);

			} 
		}
		return retval;
	}

}
