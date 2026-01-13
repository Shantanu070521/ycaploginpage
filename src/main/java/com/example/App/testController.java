package com.example.App;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class testController {
	
	@GetMapping("/run")
	public String run() {
		return "NewFile";
		
	}
	
	@PostMapping("/submit")
	public String submit(@RequestParam("name") String name,RedirectAttributes redirectAttributes ) {
		redirectAttributes.addFlashAttribute("name");
		return "redirect:/sucess";
	}
	
	@PostMapping("/sucess")
	public String sucess() {
		return "sucess";
		
	}
	
	@RestController
	public class TestController {

	    private final JdbcTemplate jdbcTemplate;

	    public TestController(JdbcTemplate jdbcTemplate) {
	        this.jdbcTemplate = jdbcTemplate;
	    }

	    @GetMapping("/test-db")
	    public String testDb() {
	        jdbcTemplate.execute("SELECT 1");
	        return "MySQL connected successfully!";
	    }
	}

}
