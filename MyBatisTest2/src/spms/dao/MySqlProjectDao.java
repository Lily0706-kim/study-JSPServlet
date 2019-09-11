package spms.dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import spms.annotation.Component;
import spms.vo.Project;

/*
 * Dao객체에서는 sql문을 직접 사용하지 않는다
 * MyBatis에서 제공하는 SqlSessionFactory를 사용한다
 * sql문을 호출할 수 있도록 id를 설정해준다
 * 그러면 해당 id와 맵핑된 sql문이 호출된다
 */

@Component("projectDao")
public class MySqlProjectDao implements ProjectDao {
  SqlSessionFactory sqlSessionFactory;

  public void setSqlSessionFactory(SqlSessionFactory sqlSessionFactory) {
	  this.sqlSessionFactory = sqlSessionFactory;
  }


  // catch문은 MyBatis 로그 설정을 통해 Error를 확인할 수 있기 때문에 사용하지 않는다
  public List<Project> selectList() throws Exception {
    SqlSession sqlSession = sqlSessionFactory.openSession();
    try {
    	// spms.dao.ProjectDao 는 SQL 맵퍼의 네임스페이스 이름이고 그 뒤에 오는 단어가 아이디(selectList)
    	return sqlSession.selectList("spms.dao.ProjectDao.selectList");
    }finally{
    	sqlSession.close();
    }
  }
  
  public int insert(Project project) throws Exception  {
    SqlSession sqlSession = sqlSessionFactory.openSession();
    
    try {
    	int count = sqlSession.insert("spms.dao.ProjectDao.insert", project);
    	sqlSession.commit();
    	return count;
    }finally {
    	sqlSession.close();
    }
  }
  
  public Project selectOne(int no) throws Exception { 
    SqlSession sqlSession = sqlSessionFactory.openSession();
    try {
    	return sqlSession.selectOne("spms.dao.ProjectDao.selectOne", no);
    }finally {
    	sqlSession.close();
    }
  }

  public int update(Project project) throws Exception { 
    SqlSession sqlSession = sqlSessionFactory.openSession();
    try {
    	int count = sqlSession.update("spms.dao.ProjectDao.update", project);
    	sqlSession.commit();
    	return count;
    }finally {
    	sqlSession.close();
    }
  }  

  public int delete(int no) throws Exception {  
	  SqlSession sqlSession = sqlSessionFactory.openSession();
	  try {
		  int count = sqlSession.delete("spms.dao.ProjectDao.delete", no);
		  sqlSession.commit();
		  return count;
	  }finally {
		  sqlSession.close();
	  }
  }
}
