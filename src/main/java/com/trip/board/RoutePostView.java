package com.trip.board;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.trip.board.model.RoutePostDAO;
import com.trip.board.model.RoutePostDTO;

/**
 * 경로 게시물 상세보기를 처리하는 서블릿
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
@WebServlet("/routepost/view.do")
public class RoutePostView extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            // ✅ 1. 글번호 파라미터 받기
            String idParam = req.getParameter("id");
            if (idParam == null || idParam.isEmpty()) {
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "잘못된 접근입니다.");
                return;
            }

            int postId = Integer.parseInt(idParam);

            // ✅ 2. DAO 생성
            RoutePostDAO dao = new RoutePostDAO();

            // ✅ 3. 조회수 증가 (글이 실제 존재할 때만)
            dao.increaseViewCount(idParam);

            // ✅ 4. 상세 정보 가져오기 (작성자 + 이미지 포함)
            RoutePostDTO dto = dao.getDetail(idParam);

            if (dto != null) {
                req.setAttribute("dto", dto);

                // ✅ JSP 포워드
                RequestDispatcher dispatcher =
                        req.getRequestDispatcher("/WEB-INF/views/board/routepost/view.jsp");
                dispatcher.forward(req, resp);
            } else {
                // 글이 존재하지 않으면 404
                resp.sendError(HttpServletResponse.SC_NOT_FOUND, "게시글을 찾을 수 없습니다.");
            }

            dao.close();

        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "유효하지 않은 글 번호입니다.");
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "게시글 조회 중 오류 발생");
        }
    }
}
