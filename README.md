# java-racingcar-precourse

## 기능 요구 사항 분석

### 객체 목록

```mermaid

graph TB
    Game --> Cars
    Cars --> Movement

```

### 행동 목록

게임의 행동

1. 게임을 시작한다.
2. 우승자들을 결정한다.
3. 우승자들을 알린다.

자동차의 행동

1. 움직임을 요청한다.
2. 위치를 반환받은 움직임에 따라 변경한다.

움직임의 행동

1. 움직임 요청이 들어오면 랜덤한 수를 생성한다.
2. 생성한 수에 따라서 움직일을 반환한다.

### 클래스 다이어그램

```mermaid
classDiagram
    class RandomValueMaker {
        <<utility>>
        +makeRandomValue() Integer
    }

    class Engine {
        +decideStartingIgnition()
        -getRandomValue() Integer
        -ignition()
    }

    class Car {
        -String name
        -Integer position
        -Engine engine
        +getName() String
        +getCurrentPosition() Integer
        +activateEngine()
    }

    class WinnerAnnouncementNotifier {
        <<utility>>
        +announce(String) List<String>
    }

    class Ranker {
        <<utility>>
        +updateRanking(List) List<Car>
        +getWinners(List) String
    }

    class Game {
        -List<Car> racingCars
        -findWinners() List<String>
        -notifyWinners() List<String>
        +play()
    }

    Game "1" --o "*" Car: has
    Car "1" *-- "1" Engine: has
    Game ..> WinnerAnnouncementNotifier: uses
    Game ..> Ranker: uses
    Engine ..> RandomValueMaker: uses
```

움직임의 경우 **Engine**이라는 클래스에 그 역할을 위임하였습니다.

## 구현

구현은 TDD를 통하여 유틸리티 클래스부터 우선적으로 생성하였습니다.

- [] 램덤값 생성기 테스트 코드 작성
    - [] Integer 난수 생성 테스트
    - [] Integer 범위 0~9 테스트