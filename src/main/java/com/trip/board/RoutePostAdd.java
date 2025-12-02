package com.trip.board;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import com.trip.board.model.RoutePostDAO;
import com.trip.board.model.RoutePostDTO;
import com.trip.member.model.UserDTO;



/**
 * 경로 게시물 추가를 처리하는 서블릿
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
@WebServlet("/routepost/add.do")
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024 * 1,   // 1MB
    maxFileSize = 1024 * 1024 * 10,        // 10MB
    maxRequestSize = 1024 * 1024 * 50      // 50MB
)
public class RoutePostAdd extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // ✅ GET: 글쓰기 폼 열기
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // 로그인 여부 확인
        UserDTO user = (UserDTO) req.getSession().getAttribute("user");

        if (user == null) {
            // 로그인 안 된 경우 → 로그인 페이지로 리다이렉트
            resp.sendRedirect(req.getContextPath() + "/user/login.do");
            return;
        }

        // JSP 페이지 포워드
        req.getRequestDispatcher("/WEB-INF/views/board/routepost/write.jsp").forward(req, resp);
    }

    // ✅ POST: 게시글 등록 처리
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        RoutePostDAO dao = new RoutePostDAO();

        try {
            // 1️⃣ 세션 유저 확인
            UserDTO user = (UserDTO) req.getSession().getAttribute("user");

            if (user == null) {
                // 로그인 안 된 상태에서 접근 → 차단
                resp.sendRedirect(req.getContextPath() + "/user/login.do");
                return;
            }

            int userId = (int)user.getUserId(); // ✅ 실제 로그인 유저 ID 사용

            // 2️⃣ 파라미터 수집
            String title = req.getParameter("title");
            String content = req.getParameter("content");
            String satisfaction = req.getParameter("satisfaction");

            double satisfactionValue = 0.0;
            try {
                satisfactionValue = Double.parseDouble(satisfaction);
            } catch (NumberFormatException e) {
                satisfactionValue = 0.0;
            }

            // 3️⃣ DTO 세팅
            RoutePostDTO dto = new RoutePostDTO();
            dto.setUserId(userId);
            dto.setRoutepostTitle(title);
            dto.setRoutepostContent(content);
            dto.setRoutepostSatisfaction(satisfactionValue);
            dto.setRoutepostStatus("A");
            dto.setRoutepostViewCount(0);
            dto.setRoutepostReportCount(0);

            // 4️⃣ DB 저장
            int result = dao.insert(dto);

            // 5️⃣ 파일 업로드
            if (result > 0) {
                // 실제 톰캣 실행경로 기준
                String uploadPath = getServletContext().getRealPath("/uploads/routepost");

                System.out.println("📂 업로드 경로: " + uploadPath);

                File dir = new File(uploadPath);
                if (!dir.exists()) dir.mkdirs();

                int seq = 1;
                for (Part part : req.getParts()) {
                    if ("images".equals(part.getName()) && part.getSize() > 0) {
                        String fileName = new File(part.getSubmittedFileName()).getName();
                        String savedName = UUID.randomUUID().toString() + "_" + fileName;

                        // 실제 파일 저장
                        part.write(uploadPath + File.separator + savedName);

                        // DB에 이미지 정보 등록
                        dao.insertImage(dto.getRoutepostId(), seq++, savedName);
                    }
                }

                // 6️⃣ 성공 시 → 목록으로 이동
                resp.sendRedirect(req.getContextPath() + "/routepost/list.do");

            } else {
                // 실패 시 → 글쓰기 폼으로 되돌리기
                req.setAttribute("error", "글 작성에 실패했습니다. 다시 시도해주세요.");
                req.getRequestDispatcher("/WEB-INF/views/board/routepost/write.jsp").forward(req, resp);
            }

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "서버 처리 중 오류 발생");
        } finally {
            dao.close();
        }
    }
}
