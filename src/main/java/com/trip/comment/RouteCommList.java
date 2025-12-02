package com.trip.comment;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.*;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import com.trip.comment.model.*;

/**
 * 경로 게시물 댓글 목록을 조회하는 서블릿
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
@WebServlet("/comment/list.do")
public class RouteCommList extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("application/json; charset=UTF-8");

        try {
            // ✅ 파라미터 검증
            String postParam = req.getParameter("postId");
            String pageParam = req.getParameter("page");

            if (postParam == null || postParam.isEmpty()) {
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "게시글 번호가 없습니다.");
                return;
            }

            int postId = Integer.parseInt(postParam);
            int page = (pageParam == null || pageParam.isEmpty()) ? 1 : Integer.parseInt(pageParam);
            int pageSize = 20;

            int begin = (page - 1) * pageSize + 1;
            int end = begin + pageSize - 1;

            CommentDAO dao = new CommentDAO();

            // ✅ 댓글 목록 + 총 개수
            List<CommentDTO> list = dao.getCommentPage(postId, begin, end);
            int totalCount = dao.getTotalCount(postId);
            dao.close();

            // ✅ JSON 생성
            JSONArray arr = new JSONArray();
            for (CommentDTO dto : list) {
                JSONObject obj = new JSONObject();
                obj.put("commentId", dto.getRoutepostCommentId());
                obj.put("userId", dto.getUserId());
                obj.put("nickname", dto.getNickname());
                obj.put("content", dto.getRoutepostContent());
                obj.put("regdate", dto.getRoutepostRegdate());
                arr.add(obj);
            }

            JSONObject result = new JSONObject();
            result.put("list", arr);
            result.put("totalCount", totalCount);

            // ✅ 출력
            resp.getWriter().print(result.toJSONString());

        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "유효하지 않은 요청입니다.");
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "댓글 조회 중 오류 발생");
        }
    }
}
