package esmeralda.projects.mirukuzuno.mirukuzunobackend.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@Controller
public class HomeController {


	@GetMapping("/")
	public String index(@RequestParam("token") String token) {
		
		
		return "index.html";
		
		
		
	}
	
	
}
