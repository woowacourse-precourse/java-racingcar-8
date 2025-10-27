# 초간단 자동차 경주

## 실행 환경

* Java 21
* Gradle 기본 설정 유지
* `camp.nextstep.edu.missionutils`의 `Randoms`, `Console` 사용


## 입출력 예시

입력

```
경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)
pobi,woni,jun
시도할 횟수는 몇 회인가요?
5
```

출력(예시)

```
실행 결과
pobi : -
woni :
jun : -

...

최종 우승자 : pobi, jun
```

## 기능 목록

* 이름 파싱: 콤마 구분, trim 적용
* 이름 유효성: 각 이름 1~5자, 빈 문자열 금지
* 시도 횟수: 양의 정수만 허용
* 이동 규칙: `Randoms.pickNumberInRange(0, 9) >= 4`면 전진
* 라운드 실행 및 차수별 결과 출력
* 우승자 계산(동점 가능), 쉼표로 구분
* 잘못된 입력 시 `IllegalArgumentException` 발생

## 구조

```
racingcar
 ├─ Application.java
 ├─ controller/RacingGame.java
 ├─ domain/
 │   ├─ Name.java
 │   ├─ Car.java
 │   ├─ MoveStrategy.java
 │   ├─ RandomMoveStrategy.java
 │   └─ Race.java
 └─ view/
     ├─ InputView.java
     └─ OutputView.java
```

## 테스트

* 단위: `NameTest`, `CarTest`, `RaceTest`, `InputParsingTest`, `OutputViewTest`
* 통합: `ApplicationTest` 

## 제출 체크리스트

* [o] `./gradlew clean test` 성공
* [o] 출력 형식 일치(문구/빈 줄 포함)
* [o] 입력은 이름/횟수만 2회
* [o] 잘못된 입력 시 예외 발생 및 전파
* [o] 들여쓰기 깊이 ≤ 2, 삼항 연산자 미사용
* [o] 외부 라이브러리 미사용, 패키지/파일명 유지
