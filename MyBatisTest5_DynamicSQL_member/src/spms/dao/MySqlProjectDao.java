package spms.dao;

import java.util.HashMap;
import java.util.Hashtable;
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
  public List<Project> selectList(HashMap<String, Object> paramMap) throws Exception {
    SqlSession sqlSession = sqlSessionFactory.openSession();
    try {
    	// spms.dao.ProjectDao 는 SQL 맵퍼의 네임스페이스 이름이고 그 뒤에 오는 단어가 아이디(selectList)
    	return sqlSession.selectList("spms.dao.ProjectDao.selectList", paramMap);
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

  // project는 브라우저가 보낸 수정된 값
  // original은 DB에 존재하는 현재 정보
  // 2개를 비교해서 차이가 나는 것만  paramMap에 저장할 것이다
  public int update(Project project) throws Exception { 
    SqlSession sqlSession = sqlSessionFactory.openSession();
    try {
    	Project original = sqlSession.selectOne("spms.dao.ProjectDao.selectOne", project.getNo());
    	Hashtable<String, Object> paramMap = new Hashtable<String, Object>();
    	
    	if(!project.getTitle().equals(original.getTitle())) {
    		paramMap.put("title", project.getTitle());
    	}if(!project.getContent().equals(original.getContent())){
    		paramMap.put("content", project.getContent());
    	}if(project.getStartDate().compareTo(original.getStartDate())!=0){
    		paramMap.put("startDate", project.getStartDate());
    	}if(project.getEndDate().compareTo(original.getEndDate())!= 0) {
    		paramMap.put("endDate", project.getEndDate());
    	}if(project.getState() != original.getState()) {
    		paramMap.put("state", project.getState());
    	}if(!project.getTags().equals(original.getTags())) {
    		paramMap.put("tags", project.getTags());
    	}
    	
    	if(paramMap.size() > 0 ) {	// 바뀐 것이 있다면
    		paramMap.put("no", project.getNo());
    		int count = sqlSession.update("spms.dao.ProjectDao.update", paramMap);
        	sqlSession.commit();
        	return count;
    	}else {
    		return 0;
    	}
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
