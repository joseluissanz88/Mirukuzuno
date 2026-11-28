package esmeralda.projects.mirukuzuno.mirukuzunobackend.services;

import java.util.ArrayList;
import java.util.HashMap;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.repositories.GuardRepository;

@Aspect
@Component
public class TransversalCode {

	
	@Autowired
	private GuardRepository guardRepository;
	
	@Around("execution(*  esmeralda.projects.mirukuzuno.mirukuzunobackend.controller.GuardRecordController.*(..)) && args(.., @RequestParam token) || execution(*  esmeralda.projects.mirukuzuno.mirukuzunobackend.controller.HomeController.*(..)) && args(.., @RequestParam token)")
	public Object checkToken(ProceedingJoinPoint joinPoint,@RequestParam String token) throws Throwable {

		Object retval;
		retval=new ResponseEntity<>(HttpStatus.FORBIDDEN);
		
		if (this.guardRepository.findByToken(token).orElse(null)!=null) {
			
			
			retval=joinPoint.proceed();
			
		}
		
		
		
		return retval;

	}

	
	@Around("execution(*  esmeralda.projects.mirukuzuno.mirukuzunobackend.controller.GuardRecordController.*(..)) && args(.., @RequestParam token, @PathVariable id)")
	public Object checkToken(ProceedingJoinPoint joinPoint,@RequestParam String token,@PathVariable("id") long id) throws Throwable {

		Object retval;
		retval=new ResponseEntity<>(HttpStatus.FORBIDDEN);
		
		if (this.guardRepository.findByToken(token).orElse(null)!=null) {
			
			
			retval=joinPoint.proceed();
			
		}
		
		
		
		return retval;

	}

	
	
	@Around("execution(*  esmeralda.projects.mirukuzuno.mirukuzunobackend.controller.GuardCoordinateController.*(..)) && args(..,@RequestParam token, @RequestParam day)")
	public Object checkToken(ProceedingJoinPoint joinPoint,@RequestParam String token,@RequestParam String day) throws Throwable {

		Object retval;
		retval=new ResponseEntity<>(HttpStatus.FORBIDDEN);
		
		if (this.guardRepository.findByToken(token).orElse(null)!=null) {
			
			
			retval=joinPoint.proceed();
			
		}
		
		
		
		return retval;

	}

	
}
