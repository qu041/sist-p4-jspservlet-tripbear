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
 * 경로 게시물 댓글 추가를 처리하는 서블릿
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
@WebServlet("/comment/add.do")
public class RouteCommAdd extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("application/json; charset=UTF-8");
        JSONObject result = new JSONObject();

        try {
            HttpSession session = req.getSession(false);
            UserDTO user = (UserDTO) session.getAttribute("user");

            // 로그인 안 된 경우 차단
            if (user == null) {
                result.put("success", false);
                result.put("message", "로그인 후 이용 가능합니다.");
                resp.getWriter().print(result.toJSONString());
                return;
            }

            int userId = (int) user.getUserId();
            int postId = Integer.parseInt(req.getParameter("postId"));
            String content = req.getParameter("content");

            CommentDAO dao = new CommentDAO();
            int count = dao.addComment(userId, postId, content);
            dao.close();

            if (count > 0) {
                result.put("success", true);
                result.put("message", "댓글이 등록되었습니다.");
            } else {
                result.put("success", false);
                result.put("message", "댓글 등록 실패");
            }

        } catch (Exception e) {
            e.printStackTrace();
            result.put("success", false);
            result.put("message", "서버 오류 발생");
        }

        resp.getWriter().print(result.toJSONString());
    }
}
