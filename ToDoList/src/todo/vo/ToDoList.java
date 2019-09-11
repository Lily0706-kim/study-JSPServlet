package todo.vo;

import java.util.Date;

public class ToDoList {
	protected int no; //리스트번호
	protected String title; //리스트제목
	protected String content; //내용
	protected String state; //상태
	protected Date createdDate; //생성일
	protected String importance; //중요도
	public int getNo() {
		return no;
	}
	public ToDoList setNo(int no) {
		this.no = no;
		return this;
	}
	public String getTitle() {
		return title;
	}
	public ToDoList setTitle(String title) {
		this.title = title;
		return this;
	}
	public String getContent() {
		return content;
	}
	public ToDoList setContent(String content) {
		this.content = content;
		return this;
	}
	public String getState() {
		return state;
	}
	public ToDoList setState(String state) {
		this.state = state;
		return this;
	}
	public Date getCreatedDate() {
		return createdDate;
	}
	public ToDoList setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
		return this;
	}
	public String getImportance() {
		return importance;
	}
	public ToDoList setImportance(String importance) {
		this.importance = importance;
		return this;
	}
}
