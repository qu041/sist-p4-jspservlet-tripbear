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
 * 경로 게시물 좋아요 및 스크랩 상태를 확인하는 서블릿
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
@WebServlet("/routepost/status.do")
public class RoutePostStatus extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("application/json; charset=UTF-8");
        JSONObject obj = new JSONObject();

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            obj.put("liked", false);
            obj.put("scrapped", false);
            resp.getWriter().print(obj.toJSONString());
            return;
        }

        int postId = Integer.parseInt(req.getParameter("id"));
        UserDTO user = (UserDTO) session.getAttribute("user");
        int userId = (int) user.getUserId();

        RoutePostDAO dao = new RoutePostDAO();
        boolean liked = dao.checkLike(userId, postId);
        boolean scrapped = dao.checkScrap(userId, postId);
        dao.close();

        obj.put("liked", liked);
        obj.put("scrapped", scrapped);
        resp.getWriter().print(obj.toJSONString());
    }
}
