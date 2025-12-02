package com.trip.allplace.model;

import lombok.Data;

/**
 * 관광지 상세 정보를 담는 DTO 클래스
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
@Data
public class TouristSpotDTO {
    /**
     * 장소 ID
     */
    private int place_id;
    /**
     * 입장료
     */
    private String admission_fee;
    /**
     * 개장 시간
     */
    private String opening_hours;
    /**
     * 연락처 정보
     */
    private String contact_info;
    /**
     * 관광지 개요 정보
     */
    private String spot_overinfo; // spot_overview -> spot_overinfo 로 컬럼명 반영
    /**
     * 주차 정보
     */
    private String parking_info;
    /**
     * 휴무일
     */
    private String rest_day;
}
