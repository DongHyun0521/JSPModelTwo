// JSPModelTwo - com.mbc.pro.controller - BbsController.java
package com.mbc.pro.controller;

import java.io.IOException;
import java.util.List;

import com.mbc.pro.dao.BbsDao;
import com.mbc.pro.dto.BbsDto;
import com.mbc.pro.dto.MemberDto;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/bbs")
public class BbsController extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		doProc(req, resp);
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		doProc(req, resp);
	}
	
	public void doProc(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		System.out.println("= BbsController doProc =");
		
		String param = req.getParameter("param");
		BbsDao dao = BbsDao.getInstance();
		
		// =============================================================================================
		
		if (param.equals("bbsList")) {
			// 카테고리 & 검색어
			String category = req.getParameter("category");
			String keyword = req.getParameter("keyword");
			if(category == null){
				category = "";
			}
			if(keyword == null){
				keyword = "";
			}
			
			// 페이지 넘버
			String sPageNumber = req.getParameter("pageNumber");
			int pageNumber = 0;
			if (sPageNumber != null && sPageNumber.equals("") == false){
				pageNumber = Integer.parseInt(sPageNumber);
			}
			
			// bbs list
			List<BbsDto> list = dao.getBbsSearchPagingList(category, keyword, pageNumber);
			
			// 글의 총수
			int count = dao.getAllBbs(category, keyword);
			
			// 페이지를 계산
			int pageBbs = count / 10;
			if((count % 10) > 0){
				pageBbs = pageBbs + 1;
			}
			
			// 짐싸!
			req.setAttribute("list", list);
			req.setAttribute("pageBbs", pageBbs);
			req.setAttribute("pageNumber", pageNumber);
			req.setAttribute("category", category);
			req.setAttribute("keyword", keyword);
			
			// 잘가
			forward("bbsList.jsp", req, resp);
			return;
		}
		
		// =============================================================================================
		
		else if (param.equals("bbsDetail")) {
			int seq = Integer.parseInt(req.getParameter("seq"));
			
			BbsDto dto = new BbsDto();
			dto.setSeq(seq);
			dto = dao.bbsDetail(dto);
			
			if (dto.getDel() == 0) {
				dao.addReadcount(dto);
				dto = dao.bbsDetail(dto);
			}
			
			req.setAttribute("dto", dto);
			forward("bbsDetail.jsp", req, resp);
			return;
		}
		
		// =============================================================================================
		
		else if (param.equals("bbsWrite")) {
			MemberDto login = logined(req, resp);
			if (login == null) return;
			
			forward("bbsWrite.jsp", req, resp);
			return;
		}
			
		// =============================================================================================
		
		else if (param.equals("bbsWriteAf")) {
			MemberDto login = logined(req, resp);
			if (login == null) return;
			
			String title = req.getParameter("title");
			String content = req.getParameter("content");
			
			int count = dao.bbsWrite(new BbsDto(login.getId(), title, content));
			
			if (count > 0) {
				resp.sendRedirect("./bbs?param=bbsList");
			} else {
				resp.sendRedirect("./bbs?param=bbsWrite");
			}
			return;
		}
		
		// =============================================================================================
		
		else if (param.equals("bbsDelete")) {
			MemberDto login = logined(req, resp);
			if (login == null) return;
			
			req.setAttribute("seq", Integer.parseInt(req.getParameter("seq")));
			forward("bbsDelete.jsp", req, resp);
			return;
		}
		
		// =============================================================================================
		
		else if (param.equals("bbsDeleteAf")) {
			MemberDto login = logined(req, resp);
			if (login == null) return;
			
			int seq = Integer.parseInt(req.getParameter("seq"));

			int count = dao.bbsDelete(new BbsDto(seq, login.getId()));

			if (count > 0) {
				resp.sendRedirect("./bbs?param=bbsList");
			} else {
				resp.sendRedirect("./bbs?param=bbsDetail&seq=" + seq);
			}
			return;
		}
		
		// =============================================================================================
		
		else if (param.equals("bbsUpdate")) {
			MemberDto login = logined(req, resp);
			if (login == null) return;
			
			int seq = Integer.parseInt(req.getParameter("seq"));
			
			BbsDto dto = new BbsDto();
			dto.setSeq(seq);
			dto = dao.bbsDetail(dto);

			if (dto == null) {
				resp.sendRedirect("./bbs?param=bbsList");
				return;
			}
			
			req.setAttribute("dto", dto);
			forward("bbsUpdate.jsp", req, resp);
			return;
		}
		
		// =============================================================================================
		
		else if (param.equals("bbsUpdateAf")) {
			MemberDto login = logined(req, resp);
			if (login == null) return;
			
			int seq = Integer.parseInt(req.getParameter("seq"));
			String title = req.getParameter("title");
			String content = req.getParameter("content");
			
			int count = dao.bbsUpdate(new BbsDto(seq, login.getId(), title, content));

			if (count > 0) {
				resp.sendRedirect("./bbs?param=bbsDetail&seq=" + seq);
			} else {
				resp.sendRedirect("./bbs?param=bbsUpdate&seq=" + seq);
			}
			return;
		}
		
		// =============================================================================================
		
		else if (param.equals("answer")) {
			MemberDto login = logined(req, resp);
			if (login == null) return;
			
			int seq = Integer.parseInt(req.getParameter("seq"));
			
			BbsDto dto = new BbsDto();
			dto.setSeq(seq);
			dto = dao.bbsDetail(dto);
			
			if (dto == null) {
				resp.sendRedirect("./bbs?param=bbsList");
				return;
			}
			
			req.setAttribute("dto", dto);
			forward("answer.jsp", req, resp);
			return;
		}
		
		// =============================================================================================
		
		else if (param.equals("answerAf")) {
			MemberDto login = logined(req, resp);
			if (login == null) return;
			
			int seq = Integer.parseInt(req.getParameter("seq"));
			String id = req.getParameter("id");
			String title = req.getParameter("title");
			String content = req.getParameter("content");
			
			int count = dao.answer(seq, new BbsDto(id, title, content));
			
			if (count > 0) {
				resp.sendRedirect("./bbs?param=bbsList");
			} else {
				resp.sendRedirect("./bbs?param=bbsDetail&seq=" + seq);
			}
			return;
		}
	}
		
	// =================================================================================================
	
	public void forward(String url, HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		RequestDispatcher rd = req.getRequestDispatcher(url);
		rd.forward(req, resp);
	}
	
	private MemberDto logined(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	    MemberDto login = (MemberDto) req.getSession().getAttribute("login");
	    if (login == null) {
	        resp.sendRedirect("./member?param=login");
	        return null;
	    }
	    return login;
	}

}
