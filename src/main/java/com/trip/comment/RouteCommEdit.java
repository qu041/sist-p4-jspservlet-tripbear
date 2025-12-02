package com.trip.comment;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.json.simple.JSONObject;

import com.trip.comment.model.CommentDAO;
import com.trip.member.model.UserDTO;


/**
 * 경로 게시물 댓글 수정을 처리하는 서블릿
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
@WebServlet("/comment/edit.do")
public class RouteCommEdit extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("application/json; charset=UTF-8");
        JSONObject result = new JSONObject();

        try {
            HttpSession session = req.getSession(false);
            UserDTO user = (UserDTO) session.getAttribute("user");

            // ✅ 로그인 안 된 경우 차단
            if (user == null) {
                result.put("success", false);
                result.put("message", "로그인 후 이용 가능합니다.");
                resp.getWriter().print(result.toJSONString());
                return;
            }

            int commentId = Integer.parseInt(req.getParameter("commentId"));
            String content = req.getParameter("content");

            CommentDAO dao = new CommentDAO();

            // ✅ 댓글 작성자 확인
            int ownerId = dao.getCommentOwnerId(commentId);
            int userId = (int) user.getUserId();

            if (ownerId != userId) {
                dao.close();
                result.put("success", false);
                result.put("message", "본인 댓글만 수정할 수 있습니다.");
                resp.getWriter().print(result.toJSONString());
                return;
            }

            // ✅ 본인 댓글일 경우 수정 수행
            int count = dao.editComment(commentId, content);
            dao.close();

            if (count > 0) {
                result.put("success", true);
                result.put("message", "댓글이 수정되었습니다.");
            } else {
                result.put("success", false);
                result.put("message", "댓글 수정 실패");
            }

        } catch (Exception e) {
            e.printStackTrace();
            result.put("success", false);
            result.put("message", "서버 오류 발생");
        }

        resp.getWriter().print(result.toJSONString());
    }
}
