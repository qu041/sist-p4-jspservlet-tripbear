package com.trip.board.comment;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

import com.trip.board.model.BoardDAO;
import com.trip.board.model.CommentDTO;


/**
 * 게시물에 더 많은 댓글을 로드하는 서블릿
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
@WebServlet(value = "/board/morecomment.do")
public class MoreComment extends HttpServlet {

	/**
	 * 게시물에 대한 추가 댓글 목록을 조회하여 JSON 형태로 반환합니다.
	 * @param req HttpServletRequest 객체
	 * @param resp HttpServletResponse 객체
	 * @throws ServletException 서블릿 예외
	 * @throws IOException 입출력 예외
	 */
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

//		try {
//			Thread.sleep(3000);
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}
		//MoreComment.java
		
		String bseq = req.getParameter("bseq");
		String begin = req.getParameter("begin"); //end = begin + 5
		
		Map<String,String> map = new HashMap<String,String>();
		map.put("bseq", bseq);
		map.put("begin", begin);
		
		BoardDAO dao = new BoardDAO();
		
		List<CommentDTO> clist = dao.moreComment(map);

		JSONArray arr = new JSONArray();
		
		for (CommentDTO dto : clist) {
			//DTO 1개 > JSONObject 1개
			JSONObject obj = new JSONObject();
			
			obj.put("seq", dto.getSeq());
			obj.put("content", dto.getContent());
			obj.put("id", dto.getId());
			obj.put("name", dto.getName());
			obj.put("regdate",dto.getRegdate());
			
			arr.add(obj);
		}
		resp.setContentType("application/json");
		
		resp.getWriter().print(arr.toString());
		resp.getWriter().close();
	}

}
