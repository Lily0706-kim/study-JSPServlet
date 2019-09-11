package spms.listeners;

import javax.naming.InitialContext;
import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.sql.DataSource;

import spms.controls.LogInController;
import spms.controls.LogOutController;
import spms.controls.MemberAddController;
import spms.controls.MemberDeleteController;
import spms.controls.MemberListController;
import spms.controls.MemberUpdateController;
import spms.dao.MySqlMemberDao;

//@WebListener
public class ContextLoaderListener implements ServletContextListener {
	
	// 웹 어플리케이션이 종료할 떄 마무리 작업
	@Override
	public void contextDestroyed(ServletContextEvent arg0) {
		System.out.println("contextDestroyed 호출 - 종료");
	}
	
	@Override
	public void contextInitialized(ServletContextEvent event) {
		System.out.println("contextDestroyed 호출 - 시작");
		try {
			ServletContext sc = event.getServletContext();
			
			InitialContext initialContext = new InitialContext();
			
			DataSource ds = (DataSource)initialContext.lookup("java:comp/env/jdbc/studydb");
			
			MySqlMemberDao memberDao = new MySqlMemberDao();
			memberDao.setDataSource(ds);
			
			// 우리가 사용하는 모든 pageController를 ServletContext에 저장한다
			// 자동화를 위한 과도기 코딩
			sc.setAttribute("/auth/login.do", new LogInController().setMemberDao(memberDao));
			sc.setAttribute("/auth/logout.do", new LogOutController());
			sc.setAttribute("/member/list.do", new MemberListController().setMemberDao(memberDao));
			sc.setAttribute("/member/add.do", new MemberAddController().setMemberDao(memberDao));
			sc.setAttribute("member/update.do", new MemberUpdateController().setMemberDao(memberDao));
			sc.setAttribute("/member/delete.do", new MemberDeleteController().setMemberDao(memberDao));
			
			// 더이상 memberDao를 ServletContext에 저장하지 않는다
			// 앞으로 DB교체나 자동화를 위한 포석이다
//			sc.setAttribute("memberDao", memberDao);
			 
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
