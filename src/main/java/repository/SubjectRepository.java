package repository;

import java.util.List;
import model.SubjectModel;

public interface SubjectRepository {

	boolean addSubject(SubjectModel model);

	List<SubjectModel> getAllSubjects();

	boolean deleteSubject(int id);
}