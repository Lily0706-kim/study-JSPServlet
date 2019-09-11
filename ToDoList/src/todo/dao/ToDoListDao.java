package todo.dao;

import java.util.HashMap;
import java.util.List;

import todo.vo.ToDoList;

public interface ToDoListDao {
	List<ToDoList> selectList(HashMap<String, Object> paramMap) throws Exception;
	int insert(ToDoList list) throws Exception;
	ToDoList selectOne(int no) throws Exception;
	int pudate(ToDoList list) throws Exception;
	int delete(int no) throws Exception;
}
