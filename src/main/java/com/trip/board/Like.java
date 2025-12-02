package com.trip.board;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.json.simple.JSONObject;

import com.trip.board.model.LikeDAO;
import com.trip.board.model.LikeDTO;

;


/**
 * 게시물 좋아요/좋아요 취소를 처리하는 서블릿
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
@WebServlet(value = "/board/like.do")
public class Like extends HttpServlet {

	/**
	 * 게시물 좋아요 또는 좋아요 취소 요청을 처리합니다.
	 * @param req HttpServletRequest 객체
	 * @param resp HttpServletResponse 객체
	 * @throws ServletException 서블릿 예외
	 * @throws IOException 입출력 예외
	 */
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		//AddComment.java
		
		HttpSession session = req.getSession();
		
		String bseq = req.getParameter("bseq");
		String seq = session.getAttribute("seq").toString();
		
		LikeDAO dao = new LikeDAO();
		
		LikeDTO dto = new LikeDTO();
		dto.setBseq(bseq);
		dto.setSeq(seq);
		
		if ( dao.likeCheck(seq, bseq) == 1 ) {
			dao.likeDel(seq, bseq);
		} else if ( dao.likeCheck(seq, bseq) == 0 ) {
			dao.likeAdd(seq, bseq);
		}
		
		
		
		
		
	}

}
