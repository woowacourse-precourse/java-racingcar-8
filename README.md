# 🚗 자동차 경주 게임

## 프로젝트 개요

* **목적**: 사용자가 입력한 자동차 이름으로 경주를 진행하고, 최종 우승자를 출력하는 콘솔 기반 게임
* **언어/환경**: Java 21
* **라이브러리**: `camp.nextstep.edu.missionutils` (Randoms, Console)
* **테스트**: JUnit 5, AssertJ

---

## 기능 요구사항

1. 자동차 이름 입력

   * 쉼표(,)로 구분
   * 이름 5자 이하
   * 잘못된 입력 시 `IllegalArgumentException` 발생

2. 시도 횟수 입력

   * 숫자만 허용
   * 잘못된 입력 시 `IllegalArgumentException` 발생

3. 자동차 이동

   * 랜덤 값(0~9) ≥ 4 → 전진
   * 이동 결과 매 라운드 출력 (`-`로 표시)

4. 우승자 출력

   * 최종 우승자 1명 또는 공동 우승자
   * 쉼표(,)로 구분

---

## 패키지 구조

```
racingcar
 ├── Application.java           // 실행 진입점
 ├── domain
 │    ├── Car.java
 │    └── RacingGame.java
 ├── view
 │    ├── InputView.java
 │    └── OutputView.java
 └── utils
      └── RandomUtil.java
```

---

## 사용 방법

1. 프로젝트 빌드 및 실행

```bash
./gradlew run
```

2. 콘솔 입력

```
경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)
pobi,woni,jun

시도할 횟수는 몇 회인가요?
5
```

3. 실행 결과 예시

```
실행 결과
pobi : -
woni : 
jun : -

pobi : --
woni : -
jun : --

pobi : ---
woni : --
jun : ---

pobi : ----
woni : ---
jun : ----

pobi : -----
woni : ----
jun : -----

최종 우승자 : pobi, jun
```

---

## 예외 처리

* 자동차 이름 5자 초과 → `IllegalArgumentException`
* 이름 공백/빈값 → `IllegalArgumentException`
* 시도 횟수 숫자 아님 → `IllegalArgumentException`

---

## 테스트

* **ApplicationTest**

  * 기능 테스트: 랜덤 값에 따라 자동차 이동 및 우승자 출력 검증
  * 예외 테스트: 잘못된 입력 시 IllegalArgumentException 발생 확인

* **테스트 실행**

```bash
./gradlew test
```

---

## 참고

* 랜덤 값은 `camp.nextstep.edu.missionutils.Randoms.pickNumberInRange(0, 9)` 사용
* 입력은 `camp.nextstep.edu.missionutils.Console.readLine()` 사용

