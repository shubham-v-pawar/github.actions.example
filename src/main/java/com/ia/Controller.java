package com.ia;



import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/welcome")
public class Controller {

	@GetMapping
	public ResponseEntity<String> welcome(){
		return ResponseEntity.ok("welcome to springboot apps.");
	}
	
}

//echo "# github.actions.example" >> README.md
//git init
//git add README.md
//git commit -m "first commit"
//git branch -M main
//git remote add origin https://github.com/shubham-v-pawar/github.actions.example.git
//git push -u origin main