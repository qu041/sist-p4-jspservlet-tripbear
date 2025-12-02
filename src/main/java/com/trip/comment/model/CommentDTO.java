package com.trip.comment.model;

import lombok.Data;

/**
 * 댓글 정보를 담는 DTO 클래스
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
@Data
public class CommentDTO {

    private int routepostCommentId;
    private int userId;
    private int routepostId;
    private String routepostContent;
    private String routepostRegdate;
    private int routepostCommentReportCount;
    private String commentStatus;
    private String nickname; // JOIN용

    
}
