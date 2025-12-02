package com.trip.board;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.json.simple.JSONObject;

import com.trip.board.model.RoutePostDAO;
import com.trip.member.model.UserDTO;
/**
 * 경로 게시물 스크랩 기능을 처리하는 서블릿
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
@WebServlet("/routepost/scrap.do")
public class RoutePostScrap extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("application/json; charset=UTF-8");
        JSONObject obj = new JSONObject();

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            obj.put("success", false);
            obj.put("message", "로그인이 필요합니다 ⚠️");
            resp.getWriter().print(obj.toJSONString());
            return;
        }

        int postId = Integer.parseInt(req.getParameter("id"));
        UserDTO user = (UserDTO) session.getAttribute("user");
        int userId = (int) user.getUserId();

        RoutePostDAO dao = new RoutePostDAO();
        boolean scrapped = dao.toggleScrap(userId, postId);
        dao.close();

        obj.put("success", true);
        obj.put("scrapped", scrapped);
        obj.put("message", scrapped ? "스크랩했습니다 📌" : "스크랩을 취소했습니다 ❌");

        resp.getWriter().print(obj.toJSONString());
    }
}
