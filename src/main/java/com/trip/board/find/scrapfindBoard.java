package com.trip.board.find;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.trip.board.find.model.findboardDAO;

/**
 * 동행찾기 게시판 게시물 스크랩/스크랩 취소를 처리하는 서블릿
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
@WebServlet("/findboard/scrap.do")
public class scrapfindBoard extends HttpServlet {
    /**
     * 게시물 스크랩 또는 스크랩 취소 요청을 처리합니다.
     * @param req HttpServletRequest 객체
     * @param resp HttpServletResponse 객체
     * @throws ServletException 서블릿 예외
     * @throws IOException 입출력 예외
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        
        HttpSession session = req.getSession();
        Integer userId = (Integer) session.getAttribute("userId");
        int seq = Integer.parseInt(req.getParameter("seq"));

        // 비로그인 사용자는 로그인 페이지로 리다이렉트 (필요하다면)
        if (userId == null) {
            // resp.sendRedirect("/trip/user/login.do"); 
            // 현재는 그냥 view로 돌려보내 경고창을 띄우는 것이 더 사용자 경험이 좋을 수 있습니다.
             resp.sendRedirect("/trip/findboard/view.do?seq=" + seq + "&msg=login_required");
            return;
        }
        
        findboardDAO dao = new findboardDAO();
        
        // 1. 현재 스크랩 상태를 확인합니다.
        boolean isScrapped = dao.checkScrap(seq, userId);
        
        // 2. 상태에 따라 스크랩 추가 또는 제거를 처리합니다.
        if (isScrapped) {
            dao.removeScrap(seq, userId); // 스크랩 취소
        } else {
            dao.addScrap(seq, userId);    // 스크랩 추가
        }
        
        // 3. 게시글 상세 페이지로 리다이렉트하여 변경된 결과를 확인합니다.
        resp.sendRedirect("/trip/findboard/view.do?seq=" + seq);
    }
}