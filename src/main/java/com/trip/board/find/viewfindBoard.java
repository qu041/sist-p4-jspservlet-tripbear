package com.trip.board.find;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.trip.board.find.model.findboardDAO;
import com.trip.board.find.model.findboardDTO;
import com.trip.board.find.model.findcommentDTO;

/**
 * 동행찾기 게시판 게시물 상세보기를 처리하는 서블릿
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
@WebServlet("/findboard/view.do")
public class viewfindBoard extends HttpServlet {
	/**
	 * 게시물 상세 정보를 조회하고, 조회수를 증가시키며, 추천/스크랩 여부 및 댓글 목록을 가져와 JSP 페이지로 전달합니다.
	 * @param req HttpServletRequest 객체
	 * @param resp HttpServletResponse 객체
	 * @throws ServletException 서블릿 예외
	 * @throws IOException 입출력 예외
	 */
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	    
	    HttpSession session = req.getSession();
	    Integer userId = (Integer) session.getAttribute("userId");
	    
	    String id = req.getParameter("id"); // 관리자 페이지에서 오는 값
	    String seqParam = req.getParameter("seq"); // 일반 게시판에서 오는 값

	    int postId = 0; // 최종 게시글 번호를 저장할 변수

	    if (id != null && !id.isEmpty()) {
	        postId = Integer.parseInt(id);
	    } else if (seqParam != null && !seqParam.isEmpty()) {
	        postId = Integer.parseInt(seqParam);
	    } else {
	        resp.sendRedirect(req.getContextPath() + "/error.do");
	        return; 
	    }

	    findboardDAO dao = new findboardDAO();

	    // 조회수 증가
	    dao.updateViewCount(postId);

	    // 게시글 정보 가져오기
	    findboardDTO dto = dao.getPost(postId);

	    // 추천 정보 조회 및 DTO에 설정
	    dto.setLikeCount(dao.getLikeCount(postId));
	    if (userId != null) {
	        dto.setLiked(dao.checkLike(postId, userId));
	    }

	    // 스크랩 정보 조회 및 DTO에 설정
	    dto.setScrapCount(dao.getScrapCount(postId));
	    if (userId != null) {
	        dto.setScrapped(dao.checkScrap(postId, userId));
	    }
	    
	    // 댓글 목록 가져오기
	    List<findcommentDTO> commentList = dao.getCommentList(postId);
	    
	    req.setAttribute("dto", dto);
	    req.setAttribute("commentList", commentList);
	    
	    RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/findboard/view.jsp");
	    dispatcher.forward(req, resp);
	}
}