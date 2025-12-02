package com.trip.info.trend.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.test.util.DBUtil;
import com.trip.allplace.model.PlaceDTO;

/**
 * 트렌드 관련 데이터베이스 작업을 처리하는 DAO 클래스
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
public class TrendDAO {

    public List<PlaceDTO> getTrendList() {
        List<PlaceDTO> list = new ArrayList<>();
        // ERD(42.png)를 기반으로, tblPlace, tblKeyword, tblKeywordLink 테이블을 조인합니다.
        // LISTAGG 함수를 사용해 각 장소에 연결된 키워드들을 쉼표(,)로 구분된 하나의 문자열로 합칩니다.
        String sql = "SELECT p.*, "
                   + " (SELECT LISTAGG(k.keyword, ',') WITHIN GROUP (ORDER BY k.keyword) "
                   + "  FROM tblKeywordLink kl JOIN tblKeyword k ON kl.keyword_id = k.keyword_id "
                   + "  WHERE kl.place_id = p.place_id) as keywords "
                   + "FROM tblPlace p "
                   + "WHERE p.place_id IN (SELECT DISTINCT place_id FROM tblKeywordLink)"; // 키워드가 있는 장소만 선택

        try (Connection conn = new DBUtil().open();
             PreparedStatement pstat = conn.prepareStatement(sql);
             ResultSet rs = pstat.executeQuery()) {

            while (rs.next()) {
                PlaceDTO dto = new PlaceDTO();
                
                dto.setPlace_id(rs.getInt("place_id"));
                dto.setPlace_type_id(rs.getInt("place_type_id"));
                dto.setPlace_Location_id(rs.getInt("place_Location_id"));
                dto.setPlace_name(rs.getString("place_name"));
                dto.setPlace_address(rs.getString("place_address"));
                dto.setPlace_lat(rs.getDouble("place_lat"));
                dto.setPlace_lng(rs.getDouble("place_lng"));
                dto.setPlace_main_image_url(rs.getString("place_main_image_url"));
                dto.setPlace_description(rs.getString("place_description"));

                // 집계된 keywords 문자열을 가져옵니다.
                String keywordStr = rs.getString("keywords");
                if (keywordStr != null && !keywordStr.isEmpty()) {
                    // 문자열을 쉼표(,) 기준으로 분리하여 List<String>으로 변환 후 DTO에 설정합니다.
                    dto.setKeywords(Arrays.asList(keywordStr.split(",")));
                } else {
                    // 키워드가 없는 경우, 빈 리스트를 설정합니다.
                    dto.setKeywords(new ArrayList<>());
                }
                
                list.add(dto);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}