package com.trip.comment.model;

import java.sql.*;
import java.util.*;
import com.test.util.DBUtil;

/**
 * 댓글 관련 데이터베이스 작업을 처리하는 DAO 클래스
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
public class CommentDAO {

    private Connection conn;
    private PreparedStatement pstat;
    private ResultSet rs;

    public CommentDAO() {
        try {
            DBUtil util = new DBUtil();
            conn = util.open();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* ✅ 댓글 등록 */
    public int addComment(int userId, int postId, String content) {
        try {
            String sql = """
                INSERT INTO tblRoutePostComment
                (routepost_comment_id, user_id, routepost_id, routepost_content, routepost_regdate, routepost_comment_report_count, comment_status)
                VALUES (seqRoutePostComment.NEXTVAL, ?, ?, ?, SYSDATE, 0, 'Y')
            """;

            pstat = conn.prepareStatement(sql);
            pstat.setInt(1, userId);
            pstat.setInt(2, postId);
            pstat.setString(3, content);
            return pstat.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    /* ✅ 댓글 목록 (서버 페이지네이션 + 닉네임 포함) */
    public List<CommentDTO> getCommentPage(int postId, int begin, int end) {
        List<CommentDTO> list = new ArrayList<>();

        try {
            String sql = """
                SELECT * FROM (
                    SELECT c.routepost_comment_id,
                           c.user_id,
                           c.routepost_id,
                           c.routepost_content,
                           TO_CHAR(c.routepost_regdate, 'YYYY-MM-DD HH24:MI') AS routepost_regdate,
                           c.routepost_comment_report_count,
                           c.comment_status,
                           u.nickname,
                           ROW_NUMBER() OVER (ORDER BY c.routepost_comment_id DESC) AS rnum
                    FROM tblRoutePostComment c
                    INNER JOIN tblUser u ON c.user_id = u.user_id
                    WHERE c.routepost_id = ? AND c.comment_status = 'Y'
                )
                WHERE rnum BETWEEN ? AND ?
            """;

            pstat = conn.prepareStatement(sql);
            pstat.setInt(1, postId);
            pstat.setInt(2, begin);
            pstat.setInt(3, end);
            rs = pstat.executeQuery();

            while (rs.next()) {
                CommentDTO dto = new CommentDTO();
                dto.setRoutepostCommentId(rs.getInt("routepost_comment_id"));
                dto.setUserId(rs.getInt("user_id"));
                dto.setRoutepostId(rs.getInt("routepost_id"));
                dto.setRoutepostContent(rs.getString("routepost_content"));
                dto.setRoutepostRegdate(rs.getString("routepost_regdate"));
                dto.setRoutepostCommentReportCount(rs.getInt("routepost_comment_report_count"));
                dto.setCommentStatus(rs.getString("comment_status"));
                dto.setNickname(rs.getString("nickname"));
                list.add(dto);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    /* ✅ 댓글 총 개수 */
    public int getTotalCount(int postId) {
        try {
            String sql = "SELECT COUNT(*) AS cnt FROM tblRoutePostComment WHERE routepost_id = ? AND comment_status = 'Y'";
            pstat = conn.prepareStatement(sql);
            pstat.setInt(1, postId);
            rs = pstat.executeQuery();

            if (rs.next()) {
                return rs.getInt("cnt");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    /* ✅ 댓글 삭제 (논리삭제 방식) */
    public int deleteComment(int commentId, int userId) {
        try {
            String sql = """
                UPDATE tblRoutePostComment
                SET comment_status = 'N'
                WHERE routepost_comment_id = ? AND user_id = ?
            """;
            pstat = conn.prepareStatement(sql);
            pstat.setInt(1, commentId);
            pstat.setInt(2, userId);
            return pstat.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    /* ✅ 댓글 수정 */
    public int editComment(int commentId, String content) {
        try {
            String sql = """
                UPDATE tblRoutePostComment
                SET routepost_content = ?, routepost_regdate = SYSDATE
                WHERE routepost_comment_id = ?
            """;
            pstat = conn.prepareStatement(sql);
            pstat.setString(1, content);
            pstat.setInt(2, commentId);
            return pstat.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    /* ✅ 자원 정리 */
    public void close() {
        try {
            if (rs != null) rs.close();
            if (pstat != null) pstat.close();
            if (conn != null) conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
 // 댓글 작성자 ID 조회
    public int getCommentOwnerId(int commentId) {
        int ownerId = -1;
        try {
            String sql = "SELECT user_id FROM tblRoutePostComment WHERE routepost_comment_id = ?";
            pstat = conn.prepareStatement(sql);
            pstat.setInt(1, commentId);
            rs = pstat.executeQuery();
            if (rs.next()) {
                ownerId = rs.getInt("user_id");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ownerId;
    }
    
    public int deleteComment(int commentId) {
        int result = 0;
        try {
            String sql = "DELETE FROM tblRoutePostComment WHERE routepost_comment_id = ?";
            pstat = conn.prepareStatement(sql);
            pstat.setInt(1, commentId);
            result = pstat.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }


}
