package repository;

import java.util.List;

import model.QuestionModel;

public interface QuestionRepository {

	boolean addQuestion(QuestionModel model);

	List<QuestionModel> getAllQuestions();
	
	boolean deleteQuestion(int id);
}