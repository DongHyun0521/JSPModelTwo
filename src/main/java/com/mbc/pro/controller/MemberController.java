// JSPModelTwo - com.mbc.pro.controller - MemberController.java
package com.mbc.pro.controller;

import java.io.IOException;

import com.mbc.pro.dao.MemberDao;
import com.mbc.pro.dto.MemberDto;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import net.sf.json.JSONObject;

@WebServlet("/member")
public class MemberController extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		doProc(req, resp);
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		doProc(req, resp);
	}
	
	protected void doProc(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		System.out.println("= MemberController: doProc =");
		
		String param = req.getParameter("param");
		MemberDao dao = MemberDao.getInstance(); 
		
		if (param.equals("login")) {
			resp.sendRedirect("login.jsp");
			
		} else if (param.equals("regi")) {
			resp.sendRedirect("regi.jsp");
			
		} else if (param.equals("idcheck")) {
			String id = req.getParameter("id");
			id = id.trim();
			
			int count = dao.idcheck(id);
			
			String str = "YES";
			if (count > 0) {
				str = "NO";
			}
			JSONObject obj = new JSONObject();
			obj.put("str", str);
			
			resp.setContentType("application/x-json; charset=UTF-8");
			resp.getWriter().print(obj);
			
		} else if (param.equals("regiAf")) {
			String id = req.getParameter("id");
			String pw = req.getParameter("pw");
			String name = req.getParameter("name");
			String email = req.getParameter("email");
			
			int count = dao.addMember(new MemberDto(id, pw, name, email, 0));
			
			String message = "MEMBER_YES";
			if (count == 0) {
				message = "MEMBER_NO";
			}
			req.setAttribute("message", message);
			
			//req.getRequestDispatcher("message.jsp").forward(req, resp);	// 함수 생성 안할 시 사용
			forward("message.jsp", req, resp);
			
		} else if (param.equals("loginAf")) {
			System.out.println("loginAf");
			String id = req.getParameter("id");
			String pw = req.getParameter("pw");
			
			MemberDto login = dao.login(id, pw);
			
			String loginMsg = "LOGIN_YES";
			if (login == null || login.getId().equals("")) {
				loginMsg = "LOGIN_NO";
			} else {
				//req.getSession().setMaxInactiveInterval(2 * 60 * 60);
				req.getSession().setAttribute("login", login);
			}
			req.setAttribute("loginMsg", loginMsg);
			
			forward("message.jsp", req, resp);
			
		} else if (param.equals("bbsList")) {
			resp.sendRedirect("./bbs?param=bbsList");
		}
	}

	public void forward(String url, HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		RequestDispatcher rd = req.getRequestDispatcher(url);
		rd.forward(req, resp);
	}
}
