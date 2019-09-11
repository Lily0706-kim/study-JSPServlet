package spms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import spms.annotation.Component;
import spms.vo.Project;

@Component("ProjectDao")
public class MySqlProjectDao implements ProjectDao {

	DataSource ds;

	public void setDataSource(DataSource ds) {
		this.ds = ds;
	}

	@Override
	public List<Project> selectList() throws Exception {
		Connection connection = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			connection = ds.getConnection();
			stmt = connection.createStatement();
			rs = stmt.executeQuery("SELECT PNO, PNAME, STA_DATE, END_DATE, STATE FROM projects ORDER BY pno DESC");

			ArrayList<Project> projects = new ArrayList<Project>();

			while(rs.next()) {
				projects.add(new Project().setNo(rs.getInt("pno"))
										  .setTitle(rs.getString("pname"))
										  .setStartDate(rs.getDate("sta_date"))
										  .setEndDate(rs.getDate("end_date"))
										  .setState(rs.getInt("state")));
			}

			return projects;

		}catch(Exception e) {
			throw e;
		}finally {
			try {
				if(rs != null) rs.close();
				if(stmt != null) stmt.close();
				if(connection != null) connection.close();
			}catch(Exception e) {

			}
		}
	}

	public int insert(Project project) throws Exception{
		Connection connection = null;
		PreparedStatement stmt = null;
		
		try {
			connection = ds.getConnection();
			stmt = connection.prepareStatement("INSERT INTO PROJECTS (pname, content, sta_date, end_date, state, cre_date, tags)" + 
											   " VALUES (?,?,?,?,0,Now(),?)");
			stmt.setString(1,  project.getTitle());
			stmt.setString(2, project.getContent());
			stmt.setDate(3, new java.sql.Date(project.getStartDate().getTime()));
			stmt.setDate(4, new java.sql.Date(project.getEndDate().getTime()));
			stmt.setString(5, project.getTags());
			
			return stmt.executeUpdate();
			
		}catch(Exception e) {
			throw e;
		}finally {
			try {
				if(stmt != null) stmt.close();
				if(connection != null) connection.close();
			}catch(Exception e) {
				
			}
		}
	}
	public Project selectOne(int no) throws Exception{
		Connection connection = null;
		Statement stmt = null;
		ResultSet rs = null;
		
		try {
			connection = ds.getConnection();
			stmt = connection.createStatement();
			rs = stmt.executeQuery("SELECT pno, pname, content, sta_date, end_date, state, cre_date, tags FROM projects WHERE pno = " + no);
			if(rs.next()) {
				return new Project().setNo(rs.getInt(1))
									.setTitle(rs.getString(2))
									.setContent(rs.getString(3))
									.setStartDate(rs.getDate(4))
									.setEndDate(rs.getDate(5))
									.setState(rs.getInt(6))
									.setCreatedDate(rs.getDate(7))
									.setTags(rs.getString(8));
			}else {
				throw new Exception("해당 번호의 프로젝트를 찾을 수 없습니다.");
			}
		}catch(Exception e){
			throw e;
		}finally {
			try {
				if(rs != null) rs.close();
				if(stmt != null) stmt.close();
				if(connection != null) connection.close();
			}catch(Exception e) {
				
			}
		}
	}
	public int update(Project project) throws Exception{
		Connection connection = null;
		PreparedStatement stmt = null;
		
		try {
			connection = ds.getConnection();
			stmt = connection.prepareStatement("UPDATE PROJECTS SET pname = ?, content = ?, sta_date = ?, end_date = ?, state = ?, tags = ? WHERE pno = ?");
			stmt.setString(1, project.getTitle());
			stmt.setString(2, project.getContent());
			stmt.setDate(3, new java.sql.Date(project.getStartDate().getTime()));
			stmt.setDate(4, new java.sql.Date(project.getEndDate().getTime()));
			stmt.setInt(5, project.getState());
			stmt.setString(6, project.getTags());
			stmt.setInt(7, project.getNo());
			
			return  stmt.executeUpdate();
		}catch(Exception e) {
			throw e;
		}finally {
			try {
				if(stmt != null) stmt.close();
				if(connection != null) connection.close();
			}catch(Exception e) {
				
			}
		}
	}
	public int delete(int no) throws Exception{
		Connection connection = null;
		Statement stmt = null;
		
		try {
			connection = ds.getConnection();
			stmt = connection.createStatement();
			return stmt.executeUpdate("DELETE FROM projects WHERE pno = " + no);
		}catch(Exception e) {
			throw e;
		}finally {
			try {
				if(stmt != null) stmt.close();
				if(connection != null) connection.close();
			}catch(Exception e) {
				
			}
		}
	}
}
