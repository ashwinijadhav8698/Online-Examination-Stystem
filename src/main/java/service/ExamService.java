package service;

import java.util.List;
import model.ExamModel;

public interface ExamService {

	boolean addExam(ExamModel model);

	List<ExamModel> getAllExams();
	
	boolean deleteExam(int id);
}