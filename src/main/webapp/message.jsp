<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%	// JSPModelTwo - message.jsp
	String message = (String)request.getAttribute("message");

	if (message != null && message.equals("") == false){
		if (message.equals("MEMBER_YES")) {
			%><script type="text/javascript">
			alert("- 회원가입 성공 -");
			location.href = "./member?param=login";
			</script><%
		} else {
			%><script type="text/javascript">
			alert("- 회원가입 실패 -");
			location.href = "./member?param=regi";
			</script><%
		}
	}
	
	String loginMsg = (String)request.getAttribute("loginMsg");

	if (loginMsg != null && loginMsg.equals("") == false){
		if (loginMsg.equals("LOGIN_YES")) {
			%><script type="text/javascript">
			alert("- 로그인 성공 -");
			location.href = "./bbs?param=bbsList";
			</script><%
		} else {
			%><script type="text/javascript">
			alert("- 로그인 실패 -");
			location.href = "./member?param=login";
			</script><%
		}
	}
%>