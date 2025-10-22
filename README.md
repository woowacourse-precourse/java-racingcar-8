# 자동차 경주

## 1. 구현 의도 및 설계 방향

1. 메서드가 하나의 일만 하도록 단일 책임 원칙(SRP) 준수

- 하나의 메서드가 하나의 역할만 수행하도록 설계 (`depth`가 3을 넘지 않도록 주의)
- 각 클래스가 명확한 책임을 가지도록 역할 분리
    - `Game`: 게임 진행 및 관리
    - `Car`: 자동차 상태 및 이동 로직
    - `MovementPolicy`: 자동차 이동 정책 추상화

2. 테스트를 용이하게 하기 위한 설계

- 정책 인터페이스 도입: `MovementPolicy` 인터페이스를 통해 자동차의 이동 정책을 추상화하여, 테스트 시 고정된 움직임을 제공하는 `FixedMovementPolicy` 구현체 사용 가능
- 의존성 주입(DI): `RacingGame` 클래스는 `MovementPolicy`를 생성자 주입 방식으로 받아, 유연한 정책 변경 및 테스트 용이성 확보
- 테스트 커버리지 확보: 각 클래스 및 메서드에 대한 단위 테스트 작성으로 기능 검증 및 안정성 확보

3. 방어적 프로그래밍

- 각 도메인 객체의 생성자에서 필수 값 검증을 수행하여, 잘못된 상태로 객체가 생성되는 것을 방지
- 예외 상황에 대한 명확한 예외 메시지 제공
- 정적 메서드 및 필드를 제공하는 클래스의 경우 private 생성자를 통해 인스턴스화 방지 (ex : `InputValidator`, `ExceptionMessage`)

---

## 2. 코딩 컨벤션

- 클래스 및 메서드 명명: 직관적이고 명확한 이름 사용 (예: `Game`, `Car`, `MovementPolicy`)
- 접근 제어자: 불필요한 공개를 피하기 위해 적절한 접근 제어자 사용 (`private`, `protected`, `public`)
- 상수 사용: 매직 넘버 대신 의미 있는 상수로 대체 (예: `MAX_NAME_LENGTH`, `MOVE_THRESHOLD`)
- 주석 작성: 불필요한 주석은 지양
- 코드 포맷팅: 일관된 들여쓰기 및 공백 사용
    - 각 메서드와 클래스 사이에 한 줄 공백 추가
    - 파일 하단에 공백 한 칸 유지
- 의미 없는 공백 라인 제거
- 불필요한 import 제거
- 예외 처리: 명확한 예외 메시지 제공 및 적절한 예외 타입 사용

## 3. 구현 요구사항 체크리스트

### 1️⃣ 입력 처리

- [x] `"경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)"` 문구 출력
- [x] 사용자로부터 자동차 이름 입력 받기
- [x] `"시도할 회수는 몇 회인가요?"` 문구 출력
- [x] 사용자로부터 시도할 횟수 입력 받기

---

### 2️⃣ 입력 검증

- [x] 사용자에게 받은 문자열을 `,` 기준으로 분리
- [x] 사용자에게 받은 입력값이 `null` 또는 빈 문자열인 경우 `IllegalArgumentException` 발생
- [x] 자동차 이름 리스트 내 `null` 값 존재 시 `IllegalArgumentException` 발생
- [x] 사용자의 이름이 5자 초과 시 `IllegalArgumentException` 발생
- [x] 시도 횟수가 숫자가 아닌 경우 `IllegalArgumentException` 발생
- [x] 시도 횟수가 1 미만인 경우 `IllegalArgumentException` 발생

---

### 3️⃣ 게임 진행

- [x] 0과 9 사이의 랜덤 숫자 생성
- [x] 각 자동차는 랜덤 숫자가 4 이상일 경우에만 전진
- [x] 각 자동차의 이동 상태를 출력
- [x] 모든 시도 종료 후 최종 우승자 발표

--- 

### 4️⃣ 출력

- [x] `"실행 결과"` 문구 출력
- [x] 자동차 이름 별 이동 거리 출력

--- 

## 4. 프로젝트 구조

```
└── src
    ├── main
    │   └── java
    │       └── racingcar
    │           ├── Application.java
    │           ├── app
    │           │   └── RacingProcessor.java
    │           ├── domain
    │           │   ├── Car.java
    │           │   └── Game.java
    │           ├── exception
    │           │   └── ExceptionMessage.java
    │           ├── io
    │           │   ├── ConsoleIO.java
    │           │   ├── input
    │           │   │   ├── InputParser.java
    │           │   │   └── InputValidator.java
    │           │   └── output
    │           │       └── OutputPresenter.java
    │           └── policy
    │               ├── MovePolicy.java
    │               ├── NumberGenerator.java
    │               └── impl
    │                   ├── DefaultMovePolicy.java
    │                   └── RandomNumberGenerator.java
    └── test
        └── java
            └── racingcar
                ├── ApplicationTest.java
                ├── app
                │   └── RacingProcessorTest.java
                ├── domain
                │   ├── CarTest.java
                │   └── GameTest.java
                ├── io
                │   ├── FakeConsoleIO.java
                │   ├── input
                │   │   ├── InputParserTest.java
                │   │   └── InputValidatorTest.java
                │   └── output
                │       └── OutputPresenterTest.java
                └── policy
                    ├── fake
                    │   ├── FixNumberGenerator.java
                    │   └── SequenceNumberGenerator.java
                    └── impl
                        ├── DefaultMovePolicyTest.java
                        └── RandomNumberGeneratorTest.java


```