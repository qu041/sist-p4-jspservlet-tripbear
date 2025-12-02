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
 * 동행찾기 게시판 게시물 추천/추천 취소를 처리하는 서블릿
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
@WebServlet("/findboard/like.do")
public class likefindBoard extends HttpServlet {

    /**
     * 게시물 추천 또는 추천 취소 요청을 처리합니다.
     * @param req HttpServletRequest 객체
     * @param resp HttpServletResponse 객체
     * @throws ServletException 서블릿 예외
     * @throws IOException 입출력 예외
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        HttpSession session = req.getSession();
        Integer userId = (Integer) session.getAttribute("userId");

        // 비로그인 시 로그인 페이지로
        if (userId == null) {
            resp.sendRedirect(req.getContextPath() + "/member/login.do");
            return;
        }

        int seq = Integer.parseInt(req.getParameter("seq"));

        findboardDAO dao = new findboardDAO();

        // 이미 추천했는지 확인
        if (dao.checkLike(seq, userId)) {
            // 추천했다면 > 추천 취소
            dao.removeLike(seq, userId);
        } else {
            // 추천 안 했다면 > 추천하기
            dao.addLike(seq, userId);
        }
        
        // 처리 후 다시 상세보기 페이지로 이동
        resp.sendRedirect(req.getContextPath() + "/findboard/view.do?seq=" + seq);
    }
}