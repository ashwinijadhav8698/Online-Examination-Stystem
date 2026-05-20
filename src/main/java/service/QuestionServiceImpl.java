package service;

import java.util.List;

import model.QuestionModel;
import repository.QuestionRepository;
import repository.QuestionRepositoryImpl;

public class QuestionServiceImpl implements QuestionService {

	QuestionRepository repo = new QuestionRepositoryImpl();

	@Override
	public boolean addQuestion(QuestionModel model) {

		return repo.addQuestion(model);
	}

	@Override
	public List<QuestionModel> getAllQuestions() {

		return repo.getAllQuestions();
	}
	
	@Override
	public boolean deleteQuestion(int id) {

		return repo.deleteQuestion(id);
	}
}