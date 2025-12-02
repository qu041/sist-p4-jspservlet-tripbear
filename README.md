# TripBear (Team2_Trip)

## 📖 프로젝트 소개
**TripBear**는 여행 트렌드, 뉴스, 축제/행사 정보, 그리고 사용자 리뷰를 제공하는 종합 여행 정보 웹 애플리케이션입니다. 사용자는 여행지 정보를 검색하고, 여행 친구를 찾거나, 여행 계획을 세울 수 있습니다.

## 🛠 기술 스택
- **Language**: Java 11+, HTML5, CSS3, JavaScript
- **Web**: JSP, Servlet, JSTL
- **Server**: Apache Tomcat 9.0
- **Database**: Oracle Database (추정)
- **IDE**: Eclipse IDE

## ✨ 주요 기능
이 프로젝트는 다음과 같은 주요 기능을 포함하고 있습니다:

*   **메인 페이지**:
    *   사용자, 게시물, 리뷰, 찾기 게시판 등의 실시간 통계 제공
    *   실시간 날씨 정보 제공 (`WeatherService`)
*   **회원 관리 (`user`, `member`)**:
    *   회원가입, 로그인, 마이페이지
*   **여행 정보 (`allplace`, `info`, `route`)**:
    *   관광지 및 맛집 정보 조회
    *   여행 경로 추천 및 계획
*   **커뮤니티 (`board`, `reviewboard`, `findboard`, `qna`, `notice`)**:
    *   공지사항, Q&A
    *   여행 후기 및 리뷰 작성
    *   여행 메이트 찾기
*   **예약 시스템 (`reservation`)**:
    *   여행 관련 예약 기능
*   **관리자 모드 (`admin`)**:
    *   사이트 통계 및 콘텐츠 관리
*   **기타**:
    *   AI 기반 추천 또는 분석 (`ai`)
    *   여행 트렌드 분석 (`trend`)

## 📂 프로젝트 구조
```
src/main/java
└── com.trip
    ├── admin        # 관리자 기능
    ├── ai           # AI 관련 기능
    ├── allplace     # 전체 장소 관리
    ├── board        # 일반 게시판
    ├── comment      # 댓글 기능
    ├── filter       # 필터 (인코딩, 인증 등)
    ├── info         # 여행 정보
    ├── main         # 메인 페이지 컨트롤러
    ├── member       # 회원 관리
    ├── notice       # 공지사항
    ├── qna          # Q&A 게시판
    ├── reservation  # 예약 시스템
    ├── reviewboard  # 리뷰 게시판
    ├── route        # 여행 경로
    └── user         # 사용자 관련

src/main/webapp
├── WEB-INF
│   ├── views        # JSP 뷰 파일
│   └── web.xml      # 배포 서술자
├── asset            # 정적 자원 (CSS, JS, Images)
└── uploads          # 업로드 파일 저장소
```

## 🚀 설치 및 실행 방법
1.  **프로젝트 클론**:
    ```bash
    git clone [repository-url]
    ```
2.  **Eclipse 가져오기**:
    *   `File` > `Import` > `Web` > `WAR file` 또는 `Existing Projects into Workspace`
3.  **서버 설정**:
    *   Apache Tomcat 서버를 설정하고 프로젝트를 추가합니다.
4.  **데이터베이스 설정**:
    *   `src/main/java` 내의 DAO 파일에서 DB 연결 정보를 확인하고 본인의 환경에 맞게 수정합니다.
5.  **실행**:
    *   서버를 시작하고 `http://localhost:8080/` (또는 설정된 컨텍스트 경로)로 접속합니다.

## 👨‍💻 팀원
*   **Team 2**

---
© 2025 TripBear Team. All Rights Reserved.
