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
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.dto.CoordinateDTO;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.dto.MobileDTO;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Coordinate;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Mobile;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.services.CoordinateService;

@RestController
@RequestMapping("Coordinate")
public class CoordinateController {

	
	@Autowired
	private CoordinateService coordinateservice;
	
	@Autowired
	private ModelMapper modelMapper;
	
	
	@GetMapping("Coordinate")
	public ResponseEntity<?> findAll() {
		
		HashMap<String, Object> datas;
		ResponseEntity<?> retval;
		try {
			retval = new ResponseEntity<>(
					this.coordinateservice.findAll().stream().map(this::convertToDto).collect(Collectors.toList()),
					HttpStatus.OK);
			// .stream().map(this::convertToDto).collect(Collectors.toList())

		} catch (DataAccessException e) {

			datas = new HashMap<>();
			datas.put("message", "error to access to coordinates");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return retval;

		
		
	}
	

	@GetMapping("Coordinate/{id}")
	public ResponseEntity<?> findById(@PathVariable("id") long id) {
		
		HashMap<String, Object> datas;
		Coordinate coordinate;
		ResponseEntity<?> retval;
		try {

		    coordinate = this.coordinateservice.findById(id);
			if (coordinate != null) {
				retval = new ResponseEntity<>(this.convertToDto(coordinate), HttpStatus.OK);
			} else {

				datas = new HashMap<>();
				datas.put("message", "coordinate not found");
				datas.put("error", "");
				retval = new ResponseEntity<>(datas, HttpStatus.NOT_FOUND);

			}
		} catch (DataAccessException e) {

			datas = new HashMap<>();
			datas.put("message", "error to access to coordinate");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return retval;

		
	}
	/*
	@GetMapping("CoordinateToday/{id_mobile}")
	public ResponseEntity<?> findByToday(@PathVariable("id_mobile") long id_mobile) {
		
		HashMap<String, Object> datas;
		ResponseEntity<?> retval;
		try {
			retval = new ResponseEntity<>(
					this.coordinateservice.findByToday(id_mobile).stream().map(this::convertToDto).collect(Collectors.toList()),
					HttpStatus.OK);
			// .stream().map(this::convertToDto).collect(Collectors.toList())

		} catch (DataAccessException e) {

			datas = new HashMap<>();
			datas.put("message", "error to access to coordinates");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return retval;

		
		
	}
	*/
	
	
	@PostMapping("/Coordinate")
	public ResponseEntity<?> insert(@Validated @RequestBody CoordinateDTO dto) {

		HashMap<String, Object> datas;
		Coordinate coordinate;
		ResponseEntity<?> retval;
		retval = null;

		try {
			coordinate = this.convertToEntity(dto);


				retval = new ResponseEntity<>(this.convertToDto(this.coordinateservice.insert(coordinate)),HttpStatus.CREATED);

		} catch (Exception e) {

			datas = new HashMap<>();
			datas.put("message", "error to insert the coordinate");
			datas.put("error", e);
			retval = new ResponseEntity<>(datas, HttpStatus.INTERNAL_SERVER_ERROR);

		}

		return retval;

	}
	
	
	private CoordinateDTO convertToDto(Coordinate entity) {
		CoordinateDTO retval;
		retval = null;
		
		if (entity != null) {

			retval = modelMapper.map(entity, CoordinateDTO.class);
		}
		return retval;
	}

	private Coordinate convertToEntity(CoordinateDTO dto) throws ParseException {
	    Coordinate retval;
		retval = null;
		
        retval = modelMapper.map(dto, Coordinate.class);

		return retval;
	}
	
	
	
	
}
