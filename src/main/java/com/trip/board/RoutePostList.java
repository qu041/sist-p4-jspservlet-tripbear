package com.trip.board;

import java.io.IOException;
import java.util.List;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.trip.board.model.RoutePostDAO;
import com.trip.board.model.RoutePostDTO;

/**
 * 여행 루트 게시글 목록을 조회하고 JSP로 전달하는 서블릿
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
@WebServlet("/routepost/list.do")
public class RoutePostList extends HttpServlet {

    private static final long serialVersionUID = 1L; // 직렬화 경고 제거

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            //  1. DAO 객체 생성
            RoutePostDAO dao = new RoutePostDAO();

            //  2. 게시글 목록 조회
            List<RoutePostDTO> list = dao.getList();

            //  3. JSP로 전달
            req.setAttribute("list", list);

            //  4. JSP 포워드
            RequestDispatcher dispatcher =
                    req.getRequestDispatcher("/WEB-INF/views/board/routepost/list.jsp");
            dispatcher.forward(req, resp);

            dao.close();

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "게시글 목록 조회 중 오류 발생");
        }
    }
}
