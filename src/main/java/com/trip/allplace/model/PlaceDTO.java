package com.trip.allplace.model;

import lombok.Data;

/**
 * 장소 정보를 담는 DTO 클래스
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
@Data // @Getter, @Setter, @ToString, @EqualsAndHashCode, @RequiredArgsConstructor를 모두 포함합니다.
public class PlaceDTO {

    // tblPlace 테이블의 컬럼과 일치하는 필드들
    /**
     * 장소 ID
     */
    private int place_id;
    /**
     * 장소 유형 ID
     */
    private int place_type_id;
    /**
     * 장소 위치 ID
     */
    private int place_Location_id;
    /**
     * 장소 이름
     */
    private String place_name;
    /**
     * 장소 주소
     */
    private String place_address;
    /**
     * 장소 위도
     */
    private double place_lat;
    /**
     * 장소 경도
     */
    private double place_lng;
    /**
     * 장소 메인 이미지 URL
     */
    private String place_main_image_url;
    /**
     * 장소 설명
     */
    private String place_description;
    
    // 트렌드 페이지에서 사용할 키워드(태그) 목록
    /**
     * 장소와 관련된 키워드 목록
     */
    private java.util.List<String> keywords;
    
}
