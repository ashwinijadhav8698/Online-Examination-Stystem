package service;

import java.util.List;

import model.ExamModel;
import repository.ExamRepository;
import repository.ExamRepositoryImpl;

public class ExamServiceImpl implements ExamService {

    ExamRepository repo = new ExamRepositoryImpl();

    @Override
    public boolean addExam(ExamModel model) {
        return repo.addExam(model);
    }
    
    @Override
    public List<ExamModel> getAllExams() {

    	return repo.getAllExams();
    }
    
    @Override
    public boolean deleteExam(int id) {

    	return repo.deleteExam(id);
    }
}