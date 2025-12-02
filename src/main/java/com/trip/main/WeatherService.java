package com.trip.main;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.trip.main.model.WeatherDTO;

/**
 * 외부 API를 통해 날씨 데이터를 가져오는 서비스 클래스
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
public class WeatherService {

    // ❗️❗️ 중요: OpenWeatherMap 사이트에서 발급받은 API 키를 이곳에 입력하세요.
    private final String API_KEY = "13bb8c2a66fad2d40d64cb393bf58006";

    // 날씨 정보를 조회할 도시와 영문 도시 ID
    private static class City {
        String name;
        String id; // OpenWeatherMap에서 사용하는 도시 ID
        City(String name, String id) {
            this.name = name;
            this.id = id;
        }
    }

    // 주요 관광지 도시 ID 리스트
    private final List<City> cities = List.of(
        new City("서울", "1835848"),
        new City("부산", "1838524"),
        new City("강릉", "1843125"),
        new City("전주", "1845457"),
        new City("제주", "1846266")
    );

    /**
     * OpenWeatherMap API를 호출하여 주요 도시들의 현재 날씨 데이터를 조회합니다.
     * 각 도시의 날씨 정보를 {@link WeatherDTO} 객체로 변환하여 리스트 형태로 반환합니다.
     * API 키가 잘못되었거나 네트워크 오류 발생 시 예외를 발생시킬 수 있습니다.
     * @return 조회된 도시별 날씨 정보를 담은 {@code List<WeatherDTO>}
     * @throws Exception API 호출 또는 데이터 처리 중 오류 발생 시
     */
    public List<WeatherDTO> getWeatherData() throws Exception {
        List<WeatherDTO> weatherList = new ArrayList<>();

        for (City city : cities) {
            // 1. API 요청 URL 생성 (기상청 API와 URL 구조가 다름)
            String urlString = String.format(
                "https://api.openweathermap.org/data/2.5/weather?id=%s&appid=%s&units=metric&lang=kr",
                city.id, API_KEY
            );

            // 2. HTTP 요청 및 응답 수신
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Content-type", "application/json");

            // 401 인증 오류 발생 시 에러 스트림으로 읽어야 함
            BufferedReader rd;
            if (conn.getResponseCode() >= 200 && conn.getResponseCode() <= 300) {
                rd = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            } else {
                rd = new BufferedReader(new InputStreamReader(conn.getErrorStream()));
            }
            
            String jsonString = rd.readLine();
            rd.close();
            conn.disconnect();
            
            if (jsonString == null) continue; // 응답이 없는 경우 다음 도시로

            // 3. 수신한 JSON 데이터 파싱 (Gson 라이브러리 사용)
            JsonObject jsonResponse = JsonParser.parseString(jsonString).getAsJsonObject();
            
            // API 키가 잘못되면 "cod" 필드에 401이 옴
            if (jsonResponse.get("cod").getAsInt() != 200) {
                 System.out.println("날씨 API 오류: " + jsonResponse.get("message").getAsString());
                 continue; // 오류 발생 시 다음 도시로
            }

            // 4. 파싱한 데이터를 WeatherDTO에 저장
            WeatherDTO dto = new WeatherDTO();
            dto.setCity(city.name);

            // 온도 추출 (main -> temp)
            JsonObject main = jsonResponse.getAsJsonObject("main");
            double temp = main.get("temp").getAsDouble();
            dto.setTemperature(String.format("%.1f", temp)); // 소수점 첫째 자리까지 표시

            // 날씨 상태 추출 (weather 배열 -> 0번째 요소 -> main, id)
            JsonObject weather = jsonResponse.getAsJsonArray("weather").get(0).getAsJsonObject();
            String weatherCondition = weather.get("main").getAsString(); // ex) "Clear", "Clouds", "Rain"
            int weatherId = weather.get("id").getAsInt(); // 날씨 상태 코드 ex) 800, 501

            // OpenWeatherMap의 날씨 코드를 기존 DTO 구조에 맞게 변환
            // 강수(Rain, Snow, Drizzle 등) 상태인지, 아니면 하늘 상태(Clear, Clouds)인지 구분
            if (weatherId >= 200 && weatherId < 600) { // 비, 소나기, 번개 등
                 dto.setPrecipitationForm("1"); // "비"로 통일
                 dto.setSkyCondition(""); // 강수 상태일 때는 하늘 상태는 비워둠
            } else if (weatherId >= 600 && weatherId < 700) { // 눈
                 dto.setPrecipitationForm("3"); // "눈"으로 설정
                 dto.setSkyCondition("");
            } else { // 강수가 아닐 때
                dto.setPrecipitationForm("0"); // "없음"으로 설정
                if (weatherId == 800) { // 맑음
                    dto.setSkyCondition("1");
                } else if (weatherId > 800) { // 구름
                    dto.setSkyCondition("3"); // "구름많음"으로 통일
                }
            }
            weatherList.add(dto);
        }
        return weatherList;
    }
}