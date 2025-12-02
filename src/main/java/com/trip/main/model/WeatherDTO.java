package com.trip.main.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 날씨 정보를 담는 DTO 클래스
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
@Getter
@Setter
@ToString
public class WeatherDTO {
    private String city; // 도시명
    private String temperature; // 기온
    private String skyCondition; // 하늘상태 코드 (맑음(1), 구름많음(3), 흐림(4))
    private String precipitationForm; // 강수형태 코드 (없음(0), 비(1), 비/눈(2), 눈(3), 소나기(4))
}