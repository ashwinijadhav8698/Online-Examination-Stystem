package service;

import java.util.List;

import model.QuestionModel;

public interface QuestionService {

	boolean addQuestion(QuestionModel model);

	List<QuestionModel> getAllQuestions();
	
	boolean deleteQuestion(int id);
}