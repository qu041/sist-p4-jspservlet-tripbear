package com.trip.board.model;

import java.util.List;

import lombok.Data;

/**
 * 경로 게시물 정보를 담는 DTO 클래스
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
@Data
public class RoutePostDTO {
    
    private int routepostId;
    private int userId;
    private String routepostTitle;
    private String routepostContent;
    private double routepostSatisfaction;
    private String routepostStatus;
    private int routepostViewCount;
    private int routepostReportCount;
    private int LikeCount;
    private String nickname;           
    private String routepostRegdate;
    
    private List<RoutePostImageDTO> images;

    
    
   
}
