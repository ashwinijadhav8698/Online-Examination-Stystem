package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import examDB.DBConfig;
import model.StudentModel;

public class StudentRepositoryImpl implements StudentRepository {

	Connection con;
	PreparedStatement stmt;

	public StudentRepositoryImpl() {
		con = DBConfig.getConnection();
	}

	@Override
	public boolean isAddStudent(StudentModel model) {

		try {

			stmt = con.prepareStatement(
				"insert into students(student_name,email,password,course,mobile) values(?,?,?,?,?)"
			);

			stmt.setString(1, model.getStudentName());
			stmt.setString(2, model.getEmail());
			stmt.setString(3, model.getPassword());
			stmt.setString(4, model.getCourse());
			stmt.setString(5, model.getMobile());

			return stmt.executeUpdate() > 0;

		} catch (Exception ex) {
			System.out.println(ex);
			return false;
		}
	}

	@Override
	public boolean isLoginStudent(String email, String password) {

		try {

			stmt = con.prepareStatement(
				"select * from students where email=? and password=?"
			);

			stmt.setString(1, email);
			stmt.setString(2, password);

			ResultSet rs = stmt.executeQuery();

			return rs.next();

		} catch (Exception ex) {
			System.out.println(ex);
			return false;
		}
	}

	@Override
	public List<StudentModel> getAllStudents() {

		List<StudentModel> list = new ArrayList<>();

		try {

			stmt = con.prepareStatement("select * from students");

			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {

				StudentModel model = new StudentModel();

				model.setStudentId(rs.getInt("student_id"));
				model.setStudentName(rs.getString("student_name"));
				model.setEmail(rs.getString("email"));
				model.setCourse(rs.getString("course"));
				model.setMobile(rs.getString("mobile"));

				list.add(model);
			}

		} catch (Exception ex) {
			System.out.println(ex);
		}

		return list;
	}

	@Override
	public boolean isDeleteStudent(int id) {

		try {

			stmt = con.prepareStatement(
				"delete from students where student_id=?"
			);

			stmt.setInt(1, id);

			return stmt.executeUpdate() > 0;

		} catch (Exception ex) {
			System.out.println(ex);
			return false;
		}
	}

	@Override
	public StudentModel getStudentById(int id) {

		try {

			stmt = con.prepareStatement(
				"select * from students where student_id=?"
			);

			stmt.setInt(1, id);

			ResultSet rs = stmt.executeQuery();

			if (rs.next()) {

				StudentModel model = new StudentModel();

				model.setStudentId(rs.getInt("student_id"));
				model.setStudentName(rs.getString("student_name"));
				model.setEmail(rs.getString("email"));
				model.setPassword(rs.getString("password"));
				model.setCourse(rs.getString("course"));
				model.setMobile(rs.getString("mobile"));

				return model;
			}

		} catch (Exception ex) {
			System.out.println(ex);
		}

		return null;
	}

	@Override
	public boolean isUpdateStudent(StudentModel model) {

		try {

			stmt = con.prepareStatement(
				"update students set student_name=?,email=?,password=?,course=?,mobile=? where student_id=?"
			);

			stmt.setString(1, model.getStudentName());
			stmt.setString(2, model.getEmail());
			stmt.setString(3, model.getPassword());
			stmt.setString(4, model.getCourse());
			stmt.setString(5, model.getMobile());
			stmt.setInt(6, model.getStudentId());

			return stmt.executeUpdate() > 0;

		} catch (Exception ex) {
			System.out.println(ex);
			return false;
		}
	}
}