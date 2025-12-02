package com.trip.info.trend; // '여행 트렌드' 기능 패키지

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.trip.allplace.model.PlaceDTO;

/**
 * '여행 트렌드' 갤러리 페이지 요청을 처리하는 컨트롤러입니다.
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
@WebServlet("/info/trend/trend.do") // 새로운 URL 패턴으로 변경
public class TrendController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private TrendService trendService = new TrendService();

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		processRequest(req, resp);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		processRequest(req, resp);
	}
	
	protected void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		// [STEP 1] 로그인 상태 확인
		HttpSession session = req.getSession(false);
        boolean isLoggedIn = (session != null && session.getAttribute("auth") != null);
        req.setAttribute("isLoggedIn", isLoggedIn);

		// [STEP 2] 비즈니스 로직 처리 (Service 위임)
		List<PlaceDTO> trendList = trendService.getTrendList();
		
		// [STEP 3] 결과 데이터를 View에 전달하기 위해 request attribute에 저장
		req.setAttribute("trendList", trendList);
		
		// [STEP 4] 결과를 보여줄 View(JSP)로 포워딩
		String viewPath = "/WEB-INF/views/trend/gallery.jsp"; // 새로운 JSP 파일 경로로 변경
		RequestDispatcher dispatcher = req.getRequestDispatcher(viewPath);
		dispatcher.forward(req, resp);
	}

}
