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
        +decideGoForwad()
        -getRandomValue() Integer
        -ignition()
    }

    class Car {
        -String name
        -Integer distance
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
        +updateRanking(List~Car~) List~CarRankingDTO~
        +getWinners(List~CarRankingDTO~) String
    }

    class CarRankingDTO {
        -String name
        -Integer rank
        -Integer distance
    }

    class Game {
        -List~Car~ racingCars
        -Integer circuit
        -findWinners() List~String~
        -notifyWinners() List~String~
        +requestCarName()
        +registerCar()
        +requestRacingResult()
        +play()
    }

    class InputView {
        <<utility>>
        +printInputDialogue()
        +requestCarName()
    }

    class OutputView {
        <<utility>>
        +displayMileage()
        +displayWinners()
    }

    Game "1" --o "*" Car: has
    Car "1" --* "1" Engine: has
    Game ..> WinnerAnnouncementNotifier: uses
    Game ..> Ranker: uses
    Engine ..> RandomValueMaker: uses

```

## TODO LIST

### View

- [X] 입력을 받는 InputView 객체 생성
    - 경주 참가자 명단 입력
    - 레이싱 경주 라운드 입력
- [ ] 출력 담당하는 OutputView 객체 생성
    - 현재 이동 거리 출력
    - 우승자 출력

### Model

- [X] RacingGame 객체 생성
    - 상태: 현재 참가자, 라운드 정보
    - 행동: 차에게 현재 위치 요청, 각 차량 정보 요청, 한 라운드마다 위치 정보 요청, 위치 정보 제공
- [X] Car 객체 생성
    - 상태: 이름, 현재 위치, 엔진
    - 행동: 엔진에게 점화 요청, 엔진이 점화되었으면 거리만큼 이동, 현재 위치 리턴
- [X] Engine 객체 생성
    - 상태: 점화 가능 여부(isIgnitible)
    - 행동: 랜덤한 수를 통해 엔진의 점화 여부를 결정

### Controller

- [X] RacingGameController 객체 생성
    - 상태: RacingGame, InputView, OutputView
    - 행동: 입력받은 라운드별로 각 자동차 레이싱 시작
- [X] Ranker 객체 생성
    - 행동: 모든 자동차의 순위를 결정
- [ ] Notifier 객체 생성
    - 행동: 우승자 정보를 OutputView에 제공

### Service

- [X] RacingGameService 객체 생성
    - 상태: RacingGame
    - 행동: 게임 실행 로직

```mermaid
%%{init: {'theme': 'base', 'themeVariables': { 'primaryColor': '#f3e5f5', 'primaryTextColor': '#333', 'lineColor': '#888', 'fontSize': '16px'}}}%%
graph TD
subgraph "외부 환경"
A[⌨️ 키보드]
C[🖥️ 콘솔 화면]
end

subgraph "Java 애플리케이션"
B(JVM / Your Code)
end

A -- " System.in " --> B
B -- " System.out (일반 출력) " --> C
B -- " System.err (에러 출력) " --> C

style B fill: #e1f5fe, stroke: #333,stroke-width: 2px
```

```mermaid
%%{init: {'theme': 'base', 'themeVariables': { 'primaryColor': '#e8f5e9', 'primaryTextColor': '#333', 'lineColor': '#888', 'fontSize': '16px'}}}%%
graph TD
    subgraph "테스트 코드 (JUnit)"
        direction LR
        FakeInput[<br>ByteArrayInputStream<br><i>미리 준비된 텍스트</i>]
        OutputCaptor[<br>ByteArrayOutputStream<br><i>출력 내용 캡처</i>]
        TestRunner(Test Logic<br>@BeforeEach<br>@AfterEach)
    end
    
    subgraph "Java 애플리케이션"
        direction LR
        AppCode(Your Application Code)
    end

    TestRunner -- "System.setIn()" --> FakeInput
    TestRunner -- "System.setOut()" --> OutputCaptor
    
    FakeInput -- "System.in" --> AppCode
    AppCode -- "System.out" --> OutputCaptor
    
    subgraph " "
      direction LR
      style KB fill:transparent,stroke:transparent
      style CON fill:transparent,stroke:transparent
      KB[⌨️]
      CON[🖥️]
    end
    
    KB -.-> AppCode
    AppCode -.-> CON

    linkStyle 6 stroke-dasharray: 5 5, stroke: #ccc, stroke-width:2px
    linkStyle 7 stroke-dasharray: 5 5, stroke: #ccc, stroke-width:2px
    style AppCode fill:#e1f5fe,stroke:#333,stroke-width:2px
    style TestRunner fill:#fff9c4,stroke:#333,stroke-width:2px
```