# 🚗 초간단 자동차 경주 게임

> 콘솔 환경에서 진행되는 간단한 자동차 경주 게임입니다.  
> 사용자로부터 자동차 이름과 시도 횟수를 입력받고, 랜덤 조건에 따라 자동차가 이동합니다.  
> 경주가 끝나면 최종 우승자를 출력합니다.

<br>

---

### 기능 요구 사항

- 주어진 횟수 동안 n대의 자동차가 전진 또는 멈출 수 있음.
- 자동차 이름 입력
    - 쉼표(,) 기준으로 구분
    - 최대 5자 이하
    - 최소 2대 이상, 이름 중복 불가
- 시도 횟수 입력
    - 1 이상의 정수
    - int 범위 내
- 전진 조건
    - 난수 0~9 중 4 이상일 경우 전진
- 경주 결과 출력
    - 차수별 자동차 이동 상태
    - 최종 우승자(복수 가능) 출력
- 잘못된 입력 시 `IllegalArgumentException` 발생 후 프로그램 종료

<br>

---

### 입출력 예시

```
경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)
pobi,woni,jun
시도할 횟수는 몇 회인가요?
5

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

<br>

---

### 주요 기능 목록

- 자동차 이름 입력 검증
    - 쉼표(,)로 구분된 이름을 파싱
    - 빈 문자열, 중복, 5자 초과, 2대 미만 입력 시 예외 발생

- 시도 횟수 입력 검증
    - 숫자 이외 입력 시 예외 발생
    - 1 미만 또는 int 범위 초과 시 예외 발생

- 이동 전략 구현
    - 이동 전략 인터페이스 정의
    - 랜덤 이동 전략 구현 (0~9 난수 중 4 이상일 때 전진)

- 자동차 객체 생성
    - 검증된 이름으로 Car 객체 리스트 생성
    - 각 자동차는 고유 이름과 이동 전략을 가짐

- 자동차 이동 및 상태 출력
    - 모든 자동차를 이동
    - 이동 결과를 출력

- 우승자 판별
    - 최장 거리 자동차(복수 가능) 식별
    - 최종 우승자 출력

<br>

---

### 패키지 구조

```
└── src
    ├── main
    │   └── java
    │       └── racingcar
    │           ├── Application.java
    │           ├── controller
    │           │   └── RacingController.java
    │           ├── domain
    │           │   ├── Car.java
    │           │   ├── dto
    │           │   │   ├── CarStatus.java
    │           │   │   └── RoundResult.java
    │           │   ├── RacingCars.java
    │           │   ├── RacingGame.java
    │           │   ├── Round.java
    │           │   └── strategy
    │           │       ├── MoveStrategy.java
    │           │       └── RandomMoveStrategy.java
    │           ├── factory
    │           │   └── CarFactory.java
    │           ├── util
    │           │   └── StringUtil.java
    │           ├── validation
    │           │   └── InputValidator.java
    │           └── view
    │               ├── ConsoleInputView.java
    │               ├── ConsoleOutputView.java
    │               ├── InputView.java
    │               └── OutputView.java
    └── test
        └── java
            └── racingcar
                ├── ApplicationTest.java
                ├── domain
                │   ├── CarTest.java
                │   ├── RacingCarsTest.java
                │   ├── RacingGameTest.java
                │   └── strategy
                │       ├── AlwaysMoveStrategy.java
                │       └── NeverMoveStrategy.java
                └── validation
                    └── InputValidatorTest.java
```

<br>

---

### 클래스 설명

**Application**

- 프로그램의 **진입점 (main 메서드)** 을 담당.
- `RacingController`를 실행하여 전체 게임 흐름을 시작한다.

**RacingController**

- 자동차 경주 게임의 전체 흐름을 제어하는 **컨트롤러 역할**.
- 사용자 입력을 받고(`InputView`), 비즈니스 로직(`RacingGame`)을 실행한 뒤, 결과를 출력(`OutputView`).
- MVC 패턴의 **Controller 계층**을 담당.

**Car**

- 한 대의 자동차를 표현하는 **도메인 객체**.
- 이름(`name`), 이동 거리(`distance`), 이동 전략(`MoveStrategy`)을 가진다.
- `move()` 메서드를 통해 전략에 따라 전진 여부 결정.
- `fartherCar()`, `isSamePositionAs()`로 위치 비교 가능.

**RacingCars**

- 여러 자동차(`Car`)를 관리하는 **일급 컬렉션**.
- 전체 자동차의 이동(`moveAll`)과 우승자 판단(`findWinners`) 담당.
- 자동차 개수 최소 2대 이상, 이름 중복 불가 등의 유효성 검증 포함.

**RacingGame**

- 전체 게임 진행을 관리하는 **핵심 도메인**.
- `playNextRound()`로 라운드를 실행하고, `findWinners()`로 최종 우승자 반환.
- `RacingCars`와 `Round`를 합성하여 게임 상태 관리.

**Round**

- 게임 라운드 수와 현재 진행 상태를 관리.
- `hasNext()`와 `next()`를 통해 라운드 진행 여부를 판단하고 증가시킴.

**CarStatus**

- 자동차의 상태(이름, 이동 거리)를 담는 **DTO**.
- View 계층으로 전달되어 출력용 데이터로 활용.

**RoundResult**

- 한 라운드 결과를 담는 **DTO**.
- 모든 자동차 상태(`CarStatus`) 리스트를 포함.

**MoveStrategy**

- 자동차의 이동 여부를 결정하는 **전략(Strategy) 인터페이스**.
- 유연한 전략 교체를 위해 사용 (예: 테스트 시 AlwaysMove, NeverMove 등).

**RandomMoveStrategy**

- 난수 기반 이동 전략.
- 0~9 난수 중 4 이상이면 이동하도록 구현.

**CarFactory**

- 자동차 이름 리스트를 받아 `Car` 객체 리스트를 생성하는 **팩토리 클래스**.
- 객체 생성을 책임지며, 생성 로직을 Controller로부터 분리한다.

**StringUtil**

- 문자열 관련 공통 유틸리티 메서드를 제공.
- 예: `hasText(String text)` → null 또는 공백 문자열 여부 판단.

**InputValidator**

- 사용자 입력값을 검증하는 **입력 유효성 검사기**.
- 자동차 이름 입력, 시도 횟수 입력 등을 검증하며, 예외 메시지를 통해 잘못된 입력을 알려준다.

**InputView**

- 사용자 입력을 담당하는 **입력 뷰 인터페이스**.

**OutputView**

- 결과 출력을 담당하는 **출력 뷰 인터페이스**.

**ConsoleInputView**

- 콘솔을 통해 입력을 받는 구현체.
- 자동차 이름과 시도 횟수를 사용자로부터 입력받는다.

**ConsoleOutputView**

- 콘솔에 경주 결과와 우승자를 출력하는 구현체.

---

**InputValidatorTest**

- 입력 검증 로직의 단위 테스트.
- 다양한 잘못된 입력 케이스(null, 음수, 소수, 공백 등)에 대한 예외 처리 검증.

**CarTest, RacingCarsTest, RacingGameTest**

- 도메인 로직의 단위 테스트를 포함.

**AlwaysMoveStrategy / NeverMoveStrategy**

- 테스트 전용 전략 객체.
- 자동차의 이동 여부를 제어하여 예측 가능한 테스트 수행이 가능.
