# 볼링 점수 관리 프로그램

스트라이크·스페어와 10프레임의 보너스 투구 규칙을 반영한 Java 콘솔 프로그램입니다. 쌍용교육센터 1차 팀 프로젝트에서 경기·선수·프레임을 객체로 나누고 경기 결과를 파일에 저장했습니다.

## 구현 내용과 담당

- 새 경기에서 투구한 핀 수를 입력하면 프레임별 누적 점수와 최종 점수를 계산합니다.
- 경기 결과를 저장하고 전체 기록, 선수별 기록과 최고 점수를 조회합니다.
- 팀 프로젝트에서 [BowlingGame](src/com/test/java/model/BowlingGame.java), [Frame](src/com/test/java/model/Frame.java), [Player](src/com/test/java/model/Player.java)로 경기·프레임·선수 모델을 구현했습니다.

| 위치 | 역할 |
| --- | --- |
| [App.java](src/com/test/java/App.java) | 메인 메뉴와 앱 진입점 |
| [model/](src/com/test/java/model) | 경기 진행, 점수 계산과 프레임 상태 |
| [service/](src/com/test/java/service) · [view/](src/com/test/java/view) | 콘솔 입력 흐름과 점수판 |
| [GameFileRepository.java](src/com/test/java/repository/GameFileRepository.java) | 경기 기록 저장·조회 |

## 설계 자료와 시연

- 설계 문서 · [요구 분석서](doc/%EC%84%A4%EA%B3%84%EB%8F%84/%EC%9A%94%EA%B5%AC%20%EB%B6%84%EC%84%9D%EC%84%9C.pdf) · [메뉴 구조도](doc/%EC%84%A4%EA%B3%84%EB%8F%84/%EB%A9%94%EB%89%B4%20%EA%B5%AC%EC%A1%B0%EB%8F%84.pdf) · [클래스 다이어그램](doc/%EC%84%A4%EA%B3%84%EB%8F%84/%ED%81%B4%EB%9E%98%EC%8A%A4%20%EB%8B%A4%EC%9D%B4%EC%96%B4%EA%B7%B8%EB%9E%A8.pdf) · [데이터 구조 설계도](doc/%EC%84%A4%EA%B3%84%EB%8F%84/%EB%8D%B0%EC%9D%B4%ED%84%B0%20%EA%B5%AC%EC%A1%B0%20%EC%84%A4%EA%B3%84%EB%8F%84.pdf) · [테스트 케이스](doc/%EC%84%A4%EA%B3%84%EB%8F%84/%ED%85%8C%EC%8A%A4%ED%8A%B8%20%EC%BC%80%EC%9D%B4%EC%8A%A4.pdf)
- 시연 영상 · [퍼펙트게임과 10프레임 보너스 투구](doc/%EC%8B%9C%EC%97%B0%EC%98%81%EC%83%81/10%20%ED%94%84%EB%A0%88%EC%9E%84%20%EB%B3%B4%EB%84%88%EC%8A%A4%20%ED%88%AC%EA%B5%AC%20%EB%B0%8F%20%ED%8D%BC%ED%8E%99%ED%8A%B8%EA%B2%8C%EC%9E%84%20%EC%B6%9C%EB%A0%A5%ED%99%95%EC%9D%B8.mp4) · [경기 완주와 선수별 기록](doc/%EC%8B%9C%EC%97%B0%EC%98%81%EC%83%81/%EA%B2%BD%EA%B8%B0%20%EC%99%84%EC%A3%BC%20%EB%B0%8F%20%EC%84%A0%EC%88%98%20%EC%A0%95%EB%B3%B4%20%EC%B6%9C%EB%A0%A5.mp4) · [잘못된 입력과 저장 오류 처리](doc/%EC%8B%9C%EC%97%B0%EC%98%81%EC%83%81/%EC%98%88%EC%99%B8%EC%B2%98%EB%A6%AC.mp4) · [점수 규칙 테스트](doc/%EC%8B%9C%EC%97%B0%EC%98%81%EC%83%81/%EC%A0%90%EC%88%98%20%EA%B7%9C%EC%B9%99%20%ED%85%8C%EC%8A%A4%ED%8A%B8%20%EC%BC%80%EC%9D%B4%EC%8A%A4.mp4)

## 실행

JDK 21을 사용합니다. 저장소 루트에서 컴파일하고 실행합니다.

~~~powershell
$sources = (Get-ChildItem src -Recurse -Filter *.java).FullName
javac -encoding UTF-8 -d out $sources
java -cp out com.test.java.App
~~~

메뉴에서 `1`을 선택하면 새 경기, `2`를 선택하면 경기 기록, `3`을 선택하면 종료입니다. 결과를 처음 저장하면 `data/bowling.txt`가 생성됩니다.
