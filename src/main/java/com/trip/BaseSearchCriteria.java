package com.trip;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 기본 검색 조건을 담는 추상 클래스
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
@Getter
@Setter
@ToString
public class BaseSearchCriteria {

	/**
	 * 검색어
	 */
	private String keyword; // 검색어
    /**
     * 현재 페이지 번호 (기본값 1)
     */
    private int page = 1;      // 현재 페이지 번호 (기본값 1)
    /**
     * 정렬 기준
     */
    private String sort;    // 정렬 기준
	
}
