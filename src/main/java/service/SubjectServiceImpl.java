package service;

import java.util.List;
import model.SubjectModel;
import repository.SubjectRepositoryImpl;

public class SubjectServiceImpl implements SubjectService {

	SubjectRepositoryImpl repo = new SubjectRepositoryImpl();

	@Override
	public boolean addSubject(SubjectModel model) {
		return repo.addSubject(model);
	}

	@Override
	public List<SubjectModel> getAllSubjects() {
		return repo.getAllSubjects();
	}

	@Override
	public boolean deleteSubject(int id) {
		return repo.deleteSubject(id);
	}
}