<%@page import="com.mbc.pro.dto.MemberDto"%>
<%@page import="com.mbc.pro.dto.BbsDto"%>
<%@page import="com.mbc.pro.dao.BbsDao"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
	BbsDto dto = (BbsDto)request.getAttribute("dto");
	if (dto == null) {
	    response.sendRedirect("./bbs?param=bbsList");
	    return;
	}
%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>JSPModelOne - bbsDetail.jsp</title>
	<style type="text/css">
		table, th, td {
			border: 2px solid black;
			border-collapse: collapse;
		}
	</style>
</head>
<body>
	<%if (dto.getDel() == 1) {
		%><script type="text/javascript">
			alert("= 삭제된 글입니다 =");
			location.href = "./bbs?param=bbsList";
		</script><%
	} else {%>
	<div align="center">
		<h2>= 글 상세 =</h2>
		<table>
		<col width="200px"/><col width="400px"/> 
			<tr>
				<th>작성자</th><td><%=dto.getId()%></td>
			</tr>
			<tr>
				<th>작성일</th><td><%=dto.getWdate()%></td>
			</tr>
			<tr>
				<th>조회수</th><td><%=dto.getReadcount()%></td>
			</tr>
			<tr>
				<th>제목</th><td><%=dto.getTitle()%></td>
			</tr>
			<tr>
				<th>내용</th>
				<th><textarea rows="15" cols="90" readonly="readonly"><%=dto.getContent()%></textarea></th>
			</tr>
		</table>
		
		<button type="button" onclick="answer(<%=dto.getSeq()%>)">답글</button>
		
		<button type="button" onclick="location.href='./bbs?param=bbsList'">글 목록</button>
		<%
			MemberDto mem = (MemberDto)session.getAttribute("login");
			
			if (mem.getId().equals(dto.getId())) {%>
			<button type="button" onclick="bbsUpdate(<%=dto.getSeq()%>)">글 수정</button>
			<button type="button" onclick="bbsDelete(<%=dto.getSeq()%>)">글 삭제</button>
		<%}%>
	</div>
	<%}%>
	
	<script type="text/javascript">
		function bbsUpdate(seq) {
			location.href = "./bbs?param=bbsUpdate&seq=" + seq;
		}
		function bbsDelete(seq) {
			location.href = "./bbs?param=bbsDelete&seq=" + seq;
		}
		function answer(seq) {
		    location.href = "./bbs?param=answer&seq=" + seq;
		}
	</script>
</body>
</html>