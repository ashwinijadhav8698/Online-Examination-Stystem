package repository;

import java.util.List;

import model.StudentModel;

public interface StudentRepository {

	public boolean isAddStudent(StudentModel model);

	public boolean isLoginStudent(String email, String password);

	public List<StudentModel> getAllStudents();

	public boolean isDeleteStudent(int id);
	
	public boolean isUpdateStudent(StudentModel model);

	public StudentModel getStudentById(int id);
}