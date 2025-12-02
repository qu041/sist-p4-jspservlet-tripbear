package com.trip.allplace.model;

import com.trip.BaseSearchCriteria;

import lombok.Getter;
import lombok.Setter;

/**
 * 장소 검색 조건을 담는 Criteria 클래스
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
@Getter
@Setter
public class PlaceSearchCriteria extends BaseSearchCriteria {
    
    /**
     * 관광지 검색에 사용될 테마
     */
    private String theme; 
    
  
}
