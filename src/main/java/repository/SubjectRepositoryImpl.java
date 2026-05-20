package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import examDB.DBConfig;
import model.SubjectModel;

public class SubjectRepositoryImpl implements SubjectRepository {

	Connection con = DBConfig.getConnection();
	PreparedStatement stmt;

	@Override
	public boolean addSubject(SubjectModel model) {

		try {

			stmt = con.prepareStatement(
				"insert into subject(subject_name) values(?)"
			);

			stmt.setString(1, model.getSubjectName());

			return stmt.executeUpdate() > 0;

		} catch (Exception e) {
			System.out.println(e);
			return false;
		}
	}

	@Override
	public List<SubjectModel> getAllSubjects() {

		List<SubjectModel> list = new ArrayList<>();

		try {

			stmt = con.prepareStatement("select * from subject");
			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {

				SubjectModel m = new SubjectModel();
				m.setSubjectId(rs.getInt("subject_id"));
				m.setSubjectName(rs.getString("subject_name"));

				list.add(m);
			}

		} catch (Exception e) {
			System.out.println(e);
		}

		return list;
	}

	@Override
	public boolean deleteSubject(int id) {

		try {

			stmt = con.prepareStatement(
				"delete from subject where subject_id=?"
			);

			stmt.setInt(1, id);

			return stmt.executeUpdate() > 0;

		} catch (Exception e) {
			System.out.println(e);
			return false;
		}
	}
}