package todo.controls;

import java.util.Map;

import todo.bind.DataBinding;
import todo.dao.ToDoListDao;
import todo.vo.ToDoList;

public class TodoAddController implements Controller, DataBinding{
	ToDoListDao tdDao;
	
	public Object[] getDataBinders() {
		return new Object[] {"todolist", todo.vo.ToDoList.class};
	}
	
	public String execute(Map<String, Object> model)throws Exception{
		ToDoList list = (ToDoList)model.get("todolist");
		if(list.getTitle() == null) {
			return "/todolist/ToDoForm.jsp";
		}else {
			ToDoListDao.insert(list);
			return "redirect:list.do";
		}
	}
}
