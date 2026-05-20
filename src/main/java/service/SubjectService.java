package service;

import java.util.List;
import model.SubjectModel;

public interface SubjectService {

	boolean addSubject(SubjectModel model);

	List<SubjectModel> getAllSubjects();

	boolean deleteSubject(int id);
}