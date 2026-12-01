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

## 실행

JDK 21을 사용합니다. 저장소 루트에서 컴파일하고 실행합니다.

~~~powershell
$sources = (Get-ChildItem src -Recurse -Filter *.java).FullName
javac -encoding UTF-8 -d out $sources
java -cp out com.test.java.App
~~~

메뉴에서 `1`을 선택하면 새 경기, `2`를 선택하면 경기 기록, `3`을 선택하면 종료입니다. 결과를 처음 저장하면 `data/bowling.txt`가 생성됩니다.
