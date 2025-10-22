# 자동차 경주 게임

## 시도할 횟수가 0인 경우

> 시도할 횟수가 0인 경우, 모두 같은 위치에 있기에 모두 공동 우승으로 처리한다.

## 구현할 기능 목록

- [x] 자동차 이름 입력 받기
    - [x] 쉼표(,)를 기준으로 자동차 이름 분리
    - [x] 자동차 이름이 5자를 초과하는 경우 예외 발생
- [x] 시도할 횟수 입력 받기
    - [x] 0과 양의 정수가 아닌 경우 예외 발생
- [x] 각 차수별 실행 결과 출력
    - [x] 각 자동차는 0-9 사이의 무작위 값이 4 이상일 경우 전진
    - [x] 자동차의 현재 위치를 `-`로 표현
- [x] 최종 우승자 결정 및 출력
    - [x] 가장 많이 전진한 자동차가 우승
    - [x] 우승자가 여러 명일 경우 쉼표로 구분

## 순서도

```mermaid
graph TD
    A([시작]) --> B[/자동차 이름 입력/];
    B --> C{"이름 유효성 검사 (5자 이하)"};
    C -->|NO| D[IllegalArgumentException 발생];
    C -->|YES| E[/시도할 횟수 입력/];
    E --> F{숫자 유효성 검사};
    F -->|NO| D;
    F -->|YES| G[레이스 시작];
    G --> H{모든 횟수 소진?};
    H -->|NO| I[모든 자동차에 대해 전진/정지 결정];
    I --> J[현재 상태 출력];
    J --> G;
    H -->|YES| K[우승자 결정];
    K --> L[/우승자 출력/];
    D --> M([종료]);
    L --> M;
```

## 클래스 다이어그램

```mermaid
classDiagram
    class Application {
        +main(String[] args) void
    }
    class RacingController {
        +run() void
    }
    class Car {
        -String name
        -int position
        +Car(String name)
        +move() void
        +getName() String
        +getPosition() int
    }
    class RacingGame {
        -List~Car~ carList
        -GameRule gameRule
        +RacingGame(List~String~ carNames, GameRule gameRule)
        +moveAll() void
        +getCarList() List~Car~
        +findWinners() List~Car~
    }
    class GameRule {
        +canMove() boolean
        +validateCarName(String name) void
        +validateRounds(String roundsString) int
    }
    class InputView {
        +readCarNames() List~String~
        +readRounds() String
    }
    class OutputView {
        +printExecutionResult() void
        +printRoundResult(List~Car~ cars) void
        +printWinners(List~Car~ winners) void
    }

    Application --> RacingController
    RacingController ..> InputView
    RacingController ..> OutputView
    RacingController ..> RacingGame
    RacingController ..> GameRule

    RacingGame *-- Car
    RacingGame *-- GameRule
```
