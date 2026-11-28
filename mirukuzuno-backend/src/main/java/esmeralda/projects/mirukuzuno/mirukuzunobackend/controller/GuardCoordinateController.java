package esmeralda.projects.mirukuzuno.mirukuzunobackend.controller;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.dto.CoordinateDTO;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Coordinate;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.services.GuardCoordinateService;

@RestController
@RequestMapping("/GuardCoordinate")
public class GuardCoordinateController {

	
	@Autowired
	private GuardCoordinateService guardCoordinateService;
	
	
	@Autowired
	private ModelMapper modelMapper;
	
	@RequestMapping("/GuardCoordinateDay")
	public ResponseEntity<?> findByDay(@RequestParam("token") String token,@RequestParam("day") String day) {
		HashMap<String, Object> datas;
		SimpleDateFormat simpleDateFormat;
		ResponseEntity<?> retval;
		
		retval=null;
		
		try {
			
			simpleDateFormat=new SimpleDateFormat("y-M-d");
			
			retval = new ResponseEntity<>(
					this.guardCoordinateService.findByDay(token, simpleDateFormat.parse(day)).stream().map(this::convertToDto).collect(Collectors.toList()),
					HttpStatus.OK);
			// .stream().map(this::convertToDto).collect(Collectors.toList())

		} catch (Exception e) {

			datas = new HashMap<>();
			datas.put("message", "error to access to coordinates");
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
