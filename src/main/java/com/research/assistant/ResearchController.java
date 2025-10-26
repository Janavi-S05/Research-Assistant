package com.research.assistant;

import org.springframework.beans.factory.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/research")
@CrossOrigin(origins="*")
@AllArgsConstructor
public class ResearchController {
	
	private final ResearchService researchService;
	
	@PostMapping("/process")
	public ResponseEntity<String> processContent(@RequestBody Research research){
		String result = researchService.processContent(research);
		return ResponseEntity.ok(result);
	}
}
