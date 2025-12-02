package com.trip.board.find;

import com.trip.board.find.model.findboardDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * 동행찾기 게시판 댓글 삭제를 처리하는 서블릿
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
@WebServlet("/findboard/deletecomment.do")
public class deleteComment extends HttpServlet {

    /**
     * 댓글 삭제 요청을 처리합니다.
     * @param req HttpServletRequest 객체
     * @param resp HttpServletResponse 객체
     * @throws ServletException 서블릿 예외
     * @throws IOException 입출력 예외
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        Integer sessionUserId = (Integer) session.getAttribute("userId");

        // 1. 파라미터 받기
        int commentId = Integer.parseInt(req.getParameter("commentId"));
        int boardSeq = Integer.parseInt(req.getParameter("boardSeq"));

        findboardDAO dao = new findboardDAO();

        // 2. 권한 확인
        int commentAuthorId = dao.getCommentAuthor(commentId);

        if (sessionUserId == null || sessionUserId != commentAuthorId) {
            // 권한이 없으면 그냥 원래 글로 돌려보냄
            resp.sendRedirect(req.getContextPath() + "/findboard/view.do?seq=" + boardSeq);
            return;
        }

        // 3. DAO를 통해 DB에서 삭제
        dao.deleteComment(commentId);

        // 4. 원래 게시글로 리다이렉트
        resp.sendRedirect(req.getContextPath() + "/findboard/view.do?seq=" + boardSeq);
    }
}