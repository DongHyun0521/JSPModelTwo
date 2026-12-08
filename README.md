# JSP Model 2 (MVC) 게시판

[JSPModelOne](https://github.com/DongHyun0521/JSPModelOne)의 게시판을 **Model 2(MVC)** 구조로 바꾼 버전입니다.
요청은 서블릿 컨트롤러가 받아 DAO를 호출하고, JSP는 화면만 그립니다.

## Model 1에서 바뀐 점
- `BbsController`(`/bbs`), `MemberController` 서블릿이 `param` 값(`bbsList`, `bbsWrite`, `answer` 등)으로 요청을 나눠 처리합니다.
- 조회 결과는 `request`에 담아 JSP로 forward하고, 글 등록 같은 처리 뒤에는 목록으로 redirect합니다.
- 글쓰기·답글 등은 컨트롤러에서 로그인 여부를 먼저 확인합니다.
- Model 1의 처리 전용 `~Af.jsp` 파일들이 하던 일을 컨트롤러로 옮겼습니다.

## 주요 기능
- **회원**: 회원가입(아이디 중복 확인), 로그인
- **게시판**: 검색(제목·내용·작성자) + 10개 단위 페이징, 글 쓰기, 상세(조회수), 수정, 삭제
- **답글**: `ref` / `step` / `depth` 구조

## 기술 스택
Java, Servlet (Jakarta), JSP, JDBC, PostgreSQL, Eclipse + Tomcat

## 구조
```
src/main/java/com/mbc/pro/
├── controller/  BbsController, MemberController   # @WebServlet
├── dao/         BbsDao, MemberDao
├── dto/         BbsDto, MemberDto
└── db/          DBConnection, DBClose
src/main/webapp/  index, login, regi, message, bbsList, bbsWrite, bbsDetail, bbsUpdate, bbsDelete, answer .jsp
```

## 실행 방법
1. PostgreSQL에 `mydb`와 테이블을 만듭니다 (JSPModelOne의 `bbs.sql`, `member.sql`과 같음).
2. `db/DBConnection.java`의 접속 정보를 자기 환경에 맞게 바꿉니다.
3. Eclipse에서 Tomcat으로 실행합니다.

## 같은 게시판을 구조를 바꿔 가며 만든 실습 시리즈
| 단계 | 저장소 | 구조 |
|---|---|---|
| 1 | [JSPModelOne](https://github.com/DongHyun0521/JSPModelOne) | JSP가 요청 처리와 화면을 모두 담당 (Model 1) |
| 2 | [JSPModelTwo](https://github.com/DongHyun0521/JSPModelTwo) | 서블릿 컨트롤러 + JSP 화면 분리 (Model 2, MVC) |
| 3 | [SpringSample4](https://github.com/DongHyun0521/SpringSample4) | Spring MVC + MyBatis, Controller / Service / DAO 계층 분리 |
| 4 | [ProjectSample](https://github.com/DongHyun0521/ProjectSample) | 3단계에 공통 레이아웃과 회원 흐름을 더해 하나의 사이트로 정리 |

## 과정
MBC 아카데미 컴퓨터 교육센터 종로본점
[에스트래픽] 스마트 모빌리티 DX Academy (한국지능형교통체계협회)
2025.11.04 ~ 2026.05.07 (125일, 1000시간)
