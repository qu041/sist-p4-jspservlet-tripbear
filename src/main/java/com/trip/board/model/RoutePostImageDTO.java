package com.trip.board.model;

import lombok.Data;

/**
 * 경로 게시물 이미지 정보를 담는 DTO 클래스
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
@Data
public class RoutePostImageDTO {

    private int routepostImageId;
    private int routepostId;
    private int routepostImageSeq;
    private String routepostImageUrl;

}
