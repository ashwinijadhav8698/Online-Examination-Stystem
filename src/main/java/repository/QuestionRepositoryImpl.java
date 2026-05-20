package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import examDB.DBConfig;
import model.QuestionModel;

public class QuestionRepositoryImpl implements QuestionRepository {

	Connection con = DBConfig.getConnection();

	PreparedStatement stmt;

	@Override
	public boolean addQuestion(QuestionModel model) {

		try {

			stmt = con.prepareStatement(
				"insert into questions(exam_id,question_text,option1,option2,option3,option4,correct_answer) values(?,?,?,?,?,?,?)"
			);

			stmt.setInt(1, model.getExamId());

			stmt.setString(2, model.getQuestionText());

			stmt.setString(3, model.getOption1());

			stmt.setString(4, model.getOption2());

			stmt.setString(5, model.getOption3());

			stmt.setString(6, model.getOption4());

			stmt.setString(7, model.getCorrectAnswer());

			return stmt.executeUpdate() > 0;

		} catch (Exception e) {

			System.out.println(e);

			return false;
		}
	}

	@Override
	public List<QuestionModel> getAllQuestions() {

		List<QuestionModel> list = new ArrayList<>();

		try {

			stmt = con.prepareStatement("select * from questions");

			ResultSet rs = stmt.executeQuery();

			while(rs.next()) {

				QuestionModel model = new QuestionModel();

				model.setQuestionId(rs.getInt("question_id"));

				model.setExamId(rs.getInt("exam_id"));

				model.setQuestionText(rs.getString("question_text"));

				model.setOption1(rs.getString("option1"));

				model.setOption2(rs.getString("option2"));

				model.setOption3(rs.getString("option3"));

				model.setOption4(rs.getString("option4"));

				model.setCorrectAnswer(rs.getString("correct_answer"));

				list.add(model);
			}

		} catch(Exception e) {

			System.out.println(e);
		}

		return list;
	}
	
	@Override
	public boolean deleteQuestion(int id) {

		try {

			stmt = con.prepareStatement(
				"delete from questions where question_id=?"
			);

			stmt.setInt(1, id);

			return stmt.executeUpdate() > 0;

		} catch(Exception e) {

			System.out.println(e);

			return false;
		}
	}
}