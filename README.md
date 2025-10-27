# java-racingcar-precourse
- 초간단 자동차 경주 게임을 구현

## 프로그래밍 요구 사항
- indent depth를 3이 넘지 않도록 구현
- 3항 연산자 쓰지 않기
- 함수(메서드)가 한 가지 일만 하도록 구현
- JUnit 5와 AssertJ를 이용하여 정리한 기능 목록이 정상적으로 작동하는지 확인

## 예외 처리 정책
- 사용자가 잘못된 값을 입력할 경우 IllegalArgumentException을 발생시킨 후 애플리케이션은 종료

## 라이브러리 요구 사항
- Random 값 추출은 camp.nextstep.edu.missionutils.Randoms의 pickNumberInRange()를 활용
- 사용자가 입력하는 값은 camp.nextstep.edu.missionutils.Console의 readLine()을 활용

## 구현할 기능 목록
### view
- [v] 경주할 자동차 이름을 입력으로 받는 기능
- [v] 이동을 시도할 횟수를 입력으로 받는 기능
- [v] 차수별 실행 결과를 자동차 이름과 같이 출력하는 기능
- [v] 우승자 안내 문구를 출력하는 기능 (여러 명일 경우 ',' 기준으로 구분)

### utility
- [v] 입력받은 경주할 자동차 이름을 검증하는 기능 (',' 기준으로 구분, 5자 이하, 공백 불가)
- [v] 입력받은 이동을 시도할 횟수를 검증하는 기능 (양수)

### domain
- [v] 주어진 횟수 동안 n대의 자동차가 전진 또는 멈추는 기능 (전진 조건은 [0, 9] 사이의 랜덤값이 4 이상)
- [v] 우승자를 판별하는 기능

### controller
- [v] 입력을 받아 게임을 실행하고 결과를 출력하는 기능

### test
- [v] 입력받은 경주할 자동차 이름을 검증하는 기능 테스트
- [v] 입력받은 이동을 시도할 횟수를 검증하는 기능 테스트
- [v] 주어진 횟수 동안 n대의 자동차가 전진 또는 멈추는 기능 테스트
- [v] 우승자를 판별하는 기능 테스트


## 폴더 구조
```
src/
├── main/
│   └── java/
│       └── racingcar/
│           ├── domain/
│           │   ├── Car.java
│           │   ├── Cars.java
│           │   ├── RacingGame.java
│           │   ├── MovementStrategy.java
│           │   └── RandomMovementStrategy.java
│           ├── view/
│           │   ├── InputView.java
│           │   └── OutputView.java
│           ├── controller/
│           │   └── RacingGameController.java
│           ├── utility/
│           │   └── InputValidator.java
│           ├── Application.java
│           └── Constant.java
└── test/
    └── java/
        └── racingcar/
            ├── domain/
            │   ├── CarTest.java
            │   ├── CarsTest.java
            │   └── RacingGameTest.java
            ├── utility/
            │   └── InputValidatorTest.java
            └── ApplicationTest.java
```