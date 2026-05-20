package service;

import java.util.List;

import model.StudentModel;
import repository.StudentRepositoryImpl;

public class StudentServiceImpl implements StudentService {

	StudentRepositoryImpl repo = new StudentRepositoryImpl();

	@Override
	public boolean isAddStudent(StudentModel model) {

		return repo.isAddStudent(model);
	}

	@Override
	public boolean isLoginStudent(String email, String password) {

		return repo.isLoginStudent(email, password);
	}

	@Override
	public List<StudentModel> getAllStudents() {

		return repo.getAllStudents();
	}

	@Override
	public boolean isDeleteStudent(int id) {

		return repo.isDeleteStudent(id);
	}

	@Override
	public boolean isUpdateStudent(StudentModel model) {

		return repo.isUpdateStudent(model);
	}

	@Override
	public StudentModel getStudentById(int id) {

		return repo.getStudentById(id);
	}
}