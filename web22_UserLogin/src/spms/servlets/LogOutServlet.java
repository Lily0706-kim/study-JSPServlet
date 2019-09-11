package spms.servlets;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/auth/logout")
public class LogOutServlet extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// HttpSession에 있는 member객체를 삭제한다(member 객체도 삭제됨)
		HttpSession session = request.getSession();
		// session의 공간에 있는 모든 것들이 삭제된다(세션객체 무효화)
		session.invalidate();
		
		// login창으로 이동한다
		response.sendRedirect("login");
	}
}
