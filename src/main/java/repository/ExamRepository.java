package repository;

import java.util.List;
import model.ExamModel;

public interface ExamRepository {

	boolean addExam(ExamModel model);

	List<ExamModel> getAllExams();
	
	boolean deleteExam(int id);
}