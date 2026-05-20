package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import examDB.DBConfig;
import model.ExamModel;

public class ExamRepositoryImpl implements ExamRepository {

	Connection con = DBConfig.getConnection();

	PreparedStatement stmt;

	@Override
	public boolean addExam(ExamModel model) {

		try {

			stmt = con.prepareStatement(
				"INSERT INTO exam(exam_name, subject_id, total_questions, total_marks, exam_duration) VALUES (?,?,?,?,?)"
			);

			stmt.setString(1, model.getExamName());

			stmt.setInt(2, model.getSubjectId());

			stmt.setInt(3, model.getTotalQuestions());

			stmt.setInt(4, 100);

			stmt.setInt(5, model.getDuration());

			return stmt.executeUpdate() > 0;

		} catch (Exception e) {

			e.printStackTrace();

			return false;
		}
	}

	@Override
	public List<ExamModel> getAllExams() {

		List<ExamModel> list = new ArrayList<>();

		try {

			stmt = con.prepareStatement("select * from exam");

			ResultSet rs = stmt.executeQuery();

			while(rs.next()) {

				ExamModel model = new ExamModel();

				model.setExamId(rs.getInt("exam_id"));

				model.setExamName(rs.getString("exam_name"));

				model.setSubjectId(rs.getInt("subject_id"));

				model.setTotalQuestions(rs.getInt("total_questions"));

				model.setDuration(rs.getInt("exam_duration"));

				list.add(model);
			}

		} catch(Exception e) {

			System.out.println(e);
		}

		return list;
	}
	
	@Override
	public boolean deleteExam(int id) {

		try {

			Connection con = DBConfig.getConnection();

			PreparedStatement ps1 = con.prepareStatement(
					"delete from student_exam where exam_id=?");

			ps1.setInt(1, id);

			ps1.executeUpdate();

			PreparedStatement ps2 = con.prepareStatement(
					"delete from result where exam_id=?");

			ps2.setInt(1, id);

			ps2.executeUpdate();

			PreparedStatement ps3 = con.prepareStatement(
					"delete from exam where exam_id=?");

			ps3.setInt(1, id);

			int value = ps3.executeUpdate();

			if (value > 0) {

				return true;
			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return false;
	}
}