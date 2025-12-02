package com.trip.board.find;

import com.trip.board.find.model.findboardDAO;
import com.trip.board.find.model.findboardDTO;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * 동행찾기 게시판 게시물 수정을 처리하는 서블릿
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
@WebServlet("/findboard/edit.do")
public class editfindBoard extends HttpServlet {

    /**
     * 게시물 수정 폼 페이지를 로드합니다.
     * @param req HttpServletRequest 객체
     * @param resp HttpServletResponse 객체
     * @throws ServletException 서블릿 예외
     * @throws IOException 입출력 예외
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        
        HttpSession session = req.getSession();
        Integer userId = (Integer) session.getAttribute("userId");
        
        // 비로그인 시 접근 불가
        if (userId == null) {
            resp.sendRedirect(req.getContextPath() + "/member/login.do");
            return;
        }

        int seq = Integer.parseInt(req.getParameter("seq"));
        
        findboardDAO dao = new findboardDAO();
        findboardDTO dto = dao.getPost(seq);
        
        // 본인이 작성한 글이 아닐 경우 수정 불가
        if (dto.getUser_id() != userId) {
            resp.setContentType("text/html; charset=UTF8");
            PrintWriter writer = resp.getWriter();
            writer.print("<script>alert('수정 권한이 없습니다.'); history.back();</script>");
            writer.close();
            return;
        }
        
        req.setAttribute("dto", dto);
        
        RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/findboard/edit.jsp");
        dispatcher.forward(req, resp);
    }

    /**
     * 폼에서 입력된 수정된 게시물 정보를 받아 DB에 저장합니다.
     * @param req HttpServletRequest 객체
     * @param resp HttpServletResponse 객체
     * @throws ServletException 서블릿 예외
     * @throws IOException 입출력 예외
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        int seq = Integer.parseInt(req.getParameter("seq"));
        String title = req.getParameter("title");
        String content = req.getParameter("content");

        findboardDTO dto = new findboardDTO();
        dto.setFind_board_id(seq);
        dto.setFind_board_title(title);
        dto.setFind_board_content(content);

        findboardDAO dao = new findboardDAO();
        dao.updatePost(dto);

        // 수정이 완료되면 해당 게시글 상세보기 페이지로 이동
        resp.sendRedirect(req.getContextPath() + "/findboard/view.do?seq=" + seq);
    }
}