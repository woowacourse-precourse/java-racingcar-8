# 🏎️자동차 경주

## ⚙️실행 흐름

---

1. 경주 할 자동차 이름 입력(쉼표로 구분)
2. 시도할 횟수 입력
3. 경주 알고리즘 시행
4. 자동차 별 실행 결과 출력
5. 단독/공동 우승자 안내

## 🧩 기능 목록

---

- [x]  경주할 자동차 이름 입력 받기
- [x]  시도할 횟수 입력 받기
- [x]  입력 예외 처리
- [X]  자동차 전진 여부 결정 (횟수 만큼 반복)
    - [x]  자동차 명과 횟수 저장
    - [X]  자동차 별 무작위 값 받아 4 이상이면 전진(반복)
- [x]  자동차 별 실행 결과 출력
- [X]  단독/공동 우승자  안내

## ⚙️ 주요 메소드 정리
- `inputCarsName` : 자동차 입력 로직 실행(입력 후 유효성 검증 및 저장)
- `inputTimes` : 횟수 입력 로직 실행(입력 후 유효성 검증 및 저장)
- `race` : 경주 실행 로직
- `printRacingMiddleResult` : 한 턴 마다 결과 출력 메소드
- `printRacingFinalResult` : 최종 결과 출력 메소드
- 
---

## ⚠️예외 처리

---

> 사용자가 잘못된 값을 입력할 경우 `IllegalArgumentException`을 발생시킨 후 애플리케이션은 종료되어야 함
>
- 자동차를 입력하지 않았을 때
- ~~쉼표가 연속해서 입력 되었을 때~~ -> 공백 입력처리로 통일
- 자동차 이름이 공백일때
- 자동차 이름이 중복될때
- 각 자동차의 이름이 5자 이하가 아닐때
- 횟수 입력 시 양수인 정수가 아닌 문자, 음수, 0이 들어갔을 때
- 횟수를 입력하지 않았을 때

## 📁디렉토리 구조

---

```
 racingcar
├── controller
│   ├── InputVariable.java
│   └── RacingGame.java
│
├── repository
│   └── RacingInfo.java
│
├── service
│   ├── InputCarNamesVerification.java
│   ├── InputTimesVerification.java
│   └── RaceStarting.java
│
├── view
│   └── RacingResult.java
│
└── Application.java
```