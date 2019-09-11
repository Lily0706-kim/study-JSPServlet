package todo.dao;

import org.apache.ibatis.session.SqlSessionFactory;

import todo.annotation.Component;

@Component("ToDoListDao")
public class MySqlToDoListDao implements ToDoListDao{
	SqlSessionFactory sqlSessionFactory;
	
	public void setSqlSessionFactory(SqlSessionFactory sqlSessionFactory) {
		this.sqlSessionFactory = sqlSessionFactory;
	}
	
	
}
