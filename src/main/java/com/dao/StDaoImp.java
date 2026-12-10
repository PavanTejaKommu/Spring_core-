package com.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import com.entity.Student;

@Component
public class StDaoImp implements StDao {
	
	RowMapper<Student> rm = new RowMapper<Student>() {
		
		@Override
		public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
			Student stt = new Student();
			stt.setId(rs.getInt(1));
			stt.setName(rs.getString(2));
			stt.setAge(rs.getInt(3));
			stt.setLocation(rs.getString(4));
			return stt;
		}
	};
	
	@Autowired
	JdbcTemplate template;

	@Override
	public int insert(Student st) {

		int rows = template.update("insert into jdbc values(?,?,?,?)", st.getId(), st.getName(), st.getAge(),st.getLocation());
		return rows;
	}

	@Override
	public int update(Student st) {
	return  template.update("update jdbc set name=? where id=?",st.getName(),st.getId());
	
	}

	@Override
	public int delete(Student st) {
		return template.update("delete from jdbc where id=?",st.getId());
	
	}

	@Override
	public Student getDataById(Student st) {
		//template.query("select * from jdbc where id=?", rm , st.getId());
	Student stt=	template.queryForObject("select * from jdbc where id=?", rm , st.getId());
		return stt;
	}

	@Override
	public List<Student> getAllStudents() {
	List<Student> ll =	template.query("select * from jdbc ", rm);
		return ll;
	}

}
