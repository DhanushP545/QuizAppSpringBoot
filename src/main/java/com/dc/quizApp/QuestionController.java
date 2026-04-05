package com.dc.quizApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;

@RestController
public class QuestionController {
	@Autowired
	private QuestionService service;
	@PostMapping("/addQuestion")
	public String addQuestion(@RequestBody List<Question> question) {
		service.addQuestion(question);
		return "Question added";
	}
	//@GetMapping("/getAllQuestions")
	@GetMapping("/quiz")
	public List<QuestionDTO> getAllQuestions(){
		return service.getAllQuestions();
	}
	
	@PostMapping("/submit")
	public int submitQuiz(@RequestBody List<Response> responses) {
		return service.calulateScore(responses);
	}
}
