package com.trip.board.find;

import com.trip.board.find.model.findboardDAO;
import com.trip.board.find.model.findboardDTO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * 동행찾기 게시판 게시물 삭제를 처리하는 서블릿
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
@WebServlet("/findboard/delete.do")
public class deletefindBoard extends HttpServlet {

    /**
     * 게시물 삭제 요청을 처리합니다.
     * @param req HttpServletRequest 객체
     * @param resp HttpServletResponse 객체
     * @throws ServletException 서블릿 예외
     * @throws IOException 입출력 예외
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        HttpSession session = req.getSession();
        Integer userId = (Integer) session.getAttribute("userId");

        // 1. 비로그인 시 접근 불가
        if (userId == null) {
            resp.sendRedirect(req.getContextPath() + "/member/login.do");
            return;
        }

        int seq = Integer.parseInt(req.getParameter("seq"));

        findboardDAO dao = new findboardDAO();
        findboardDTO dto = dao.getPost(seq); // 글쓴이 정보를 확인하기 위해 게시글 정보 가져오기

        // 2. 본인이 작성한 글이 아닐 경우 삭제 불가
        if (dto.getUser_id() != userId) {
            resp.setContentType("text/html; charset=UTF-8");
            PrintWriter writer = resp.getWriter();
            writer.print("<script>alert('삭제 권한이 없습니다.'); history.back();</script>");
            writer.close();
            return;
        }
        
        // 3. 권한이 있으면 삭제 처리
        dao.deletePost(seq);

        // 4. 목록 페이지로 이동
        resp.sendRedirect(req.getContextPath() + "/findboard/list.do");
    }
}