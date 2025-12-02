package com.trip.info.trend;

import java.util.List;

import com.trip.allplace.model.PlaceDTO;
import com.trip.info.trend.model.TrendDAO;

/**
 * 트렌드 관련 비즈니스 로직을 처리하는 서비스 클래스
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
public class TrendService {

    private TrendDAO dao;

    public TrendService() {
        this.dao = new TrendDAO();
    }

    /**
     * 키워드가 포함된 트렌드 장소 목록을 가져옵니다.
     * @return PlaceDTO 목록
     */
    public List<PlaceDTO> getTrendList() {
        return dao.getTrendList();
    }
}