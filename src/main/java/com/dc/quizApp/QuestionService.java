package com.dc.quizApp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class QuestionService {
	@Autowired
	QuestionRepository repo;
	public void addQuestion(List<Question> questions) {
		for(Question q: questions)
			repo.save(q);
	}
	public List<QuestionDTO> getAllQuestions(){
		List<Question> questions = repo.findAll(); 
		List<QuestionDTO> questionDTOs = new ArrayList<>();
		for(Question q: questions) {
			questionDTOs.add(new QuestionDTO(q));
		}
		Collections.shuffle(questionDTOs);
		questionDTOs = questionDTOs.subList(0, Math.min(5,  questionDTOs.size()));
		return questionDTOs;
	}
	public int calulateScore(List<Response> responses) {
		int score =0;
		for(Response r: responses) {
			Question q = repo.findById(r.getId()).orElse(null);
			if(q!=null && r.getResponse().equals(q.getCorrectAnswer()))score+=1;
		}
		return score;
	}
}
