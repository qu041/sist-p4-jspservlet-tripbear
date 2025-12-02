package com.trip.notice;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * 공지사항 상세보기를 처리하는 서블릿
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
@WebServlet(value = "/notice/view.do")
public class View extends HttpServlet {

	/**
	 * GET 요청을 처리하여 특정 공지사항의 상세 내용을 조회합니다.
	 * 조회된 공지사항 데이터를 JSP 페이지로 전달하여 출력합니다.
	 * @param req 클라이언트의 HttpServletRequest 객체
	 * @param resp 클라이언트에게 응답을 보낼 HttpServletResponse 객체
	 * @throws ServletException 서블릿 관련 에러 발생 시
	 * @throws IOException 입출력 관련 에러 발생 시
	 */
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		//View.java

		RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/notice/view.jsp");
		dispatcher.forward(req, resp);
	}

}
