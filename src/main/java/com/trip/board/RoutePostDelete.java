package com.trip.board;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.trip.board.model.RoutePostDAO;
import com.trip.member.model.UserDTO;


/**
 * 경로 게시물 삭제를 처리하는 서블릿
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
@WebServlet("/routepost/delete.do")
public class RoutePostDelete extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html; charset=UTF-8");

        HttpSession session = req.getSession(false);

        try {
            // ✅ 로그인 세션 확인
            if (session == null || session.getAttribute("user") == null) {
                resp.getWriter().println("<script>alert('로그인 후 이용 가능합니다.');history.back();</script>");
                return;
            }

            UserDTO user = (UserDTO) session.getAttribute("user");
            int userId = (int) user.getUserId();

            // ✅ 게시글 ID 가져오기
            String idParam = req.getParameter("id");
            if (idParam == null || idParam.isEmpty()) {
                resp.getWriter().println("<script>alert('잘못된 요청입니다.');history.back();</script>");
                return;
            }

            int postId = Integer.parseInt(idParam);

            RoutePostDAO dao = new RoutePostDAO();
            int ownerId = dao.getPostOwnerId(postId);

            // ✅ 작성자 본인만 삭제 허용
            if (ownerId != userId) {
                dao.close();
                resp.getWriter().println("<script>alert('본인 게시글만 삭제할 수 있습니다.');history.back();</script>");
                return;
            }

            // ✅ 게시글 삭제
            int count = dao.delete(postId);
            dao.close();

            if (count > 0) {
                // ✅ 삭제 성공 → 목록으로 이동
                resp.getWriter().println("<script>alert('게시글이 삭제되었습니다.'); location.href='"
                        + req.getContextPath() + "/routepost/list.do';</script>");
            } else {
                resp.getWriter().println("<script>alert('게시글 삭제에 실패했습니다.');history.back();</script>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            resp.getWriter().println("<script>alert('서버 오류 발생');history.back();</script>");
        }
    }
}
