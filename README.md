# 자동차 경주 (java-racingcar-precourse)

## 구현 기능 목록

1. 자동차 경주 게임 로직
    -[x] Car 객체는 이름과 현재 위치(거리)를 상태로 가진다.
    -[x] Engine은 0~9 사이의 무작위 값을 생성하여 4 이상일 경우 전진 조건을 충족한다.
    -[x] RacingGame은 여러 대의 Car 객체와 총 라운드 수를 상태로 가진다.
    -[x] playRound (또는 play)가 호출되면, 모든 자동차가 tryAccelerate를 시도하고 라운드가 1 차감된다.

2. 입력 기능 (View)
    -[x] "경주할 자동차 이름을 입력하세요." 문구를 출력하고 쉼표(,)로 구분된 이름을 입력받는다.
    -[x] "시도할 횟수는 몇 회인가요?" 문구를 출력하고 숫자를 입력받는다.
    -[x] InputView는 입력 로직을 전담한다.

3. 출력 기능 (View)
    -[x] "실행 결과" 문구를 출력한다.
    -[x] 각 라운드마다 자동차의 이름과 현재 거리를 대시(-)로 표현하여 출력한다. (예: pobi : --)
    -[x] 라운드별 출력 후 한 줄을 띄어 구분한다.
    -[x] "최종 우승자 : " 문구와 함께 우승자를 출력한다.
    -[x] OutputView는 출력 로직을 전담한다.

4. 유효성 검증 (Validator)
    -[x] 자동차 이름이 5자를 초과할 경우 IllegalArgumentException을 발생시킨다.
    -[x] 자동차 이름이 공백이거나 없을 경우 IllegalArgumentException을 발생시킨다.
    -[x] 시도할 횟수가 숫자가 아닐 경우 IllegalArgumentException을 발생시킨다.
    -[x] 시도할 횟수가 1 미만일 경우 IllegalArgumentException을 발생시킨다.

5. 우승자 판별 (Utility)
    -[x] Ranker는 모든 자동차의 최종 거리를 비교하여 순위를 매긴다.
    -[x] 가장 멀리 간 자동차를 우승자로 선정한다.
    -[x] 우승자가 여러 명일 경우 쉼표(,)로 구분하여 모두 출력한다.

## 클래스 다이어그램

```mermaid
classDiagram
    direction TD

    class Application {
        +main(String[])
    }

    class RacingGameController {
        -RacingGameService racingGameService
        +RacingGameController(RacingGameService)
        +run()
    }

    class InputView {
        <<utility>>
        +static List~String~ getParticipantsNames()
        +static Integer getRoundNumber()
    }

    class OutputView {
        <<utility>>
        +static printWinnerAnnouncement(List~String~)
        +static printCurrentDistance(List~Car~)
    }

    class NameValidator {
        <<utility>>
        +static validate(List~String~)
    }

    class RoundNumberValidator {
        <<utility>>
        +static validate(String)
    }

    class RacingGameService {
        +RacingGame setUpGame(int, List)
        +playRound(RacingGame)
        +List~CarRacingRecord~ updateRankings(RacingGame)
        +List~String~getWinners(List~CarRacingRecord~)
    }

    class RacingGame {
        -List~Car~ racingsCars
        -Integer round
        +addParticipants(Car)
        +play()
        +isRoundRemain()
    }

    class Ranker {
        <<utility>>
        +static List~CarRacingRecord~updatedCarRecord(List~Car~)
        +static List~String~getWinners(List~CarRacingRecord~)
    }

    class Car {
        -String driverName
        -Integer currentDistance
        -Engine engine
        +Car(String name)
        +tryAccelerate()
    }

    class Engine {
        #generateRandomNumber()
        +checkIgnitionConditionIsMeet()
    }

    class CarRacingRecord {
        <<record>>
        +String name
        +Integer ranking
    }

%% --- 관계 정의 ---
    Application ..> RacingGameController: creates
    Application ..> RacingGameService: creates
    RacingGameController o-- RacingGameService: has (DI)
    RacingGameController ..> InputView: uses
    RacingGameController ..> OutputView: uses
    RacingGameController ..> NameValidator: uses
    InputView ..> RoundNumberValidator: uses
    RacingGameService ..> RacingGame: creates
    RacingGameService ..> Car: creates
    RacingGameService ..> Ranker: uses
    RacingGame "1" *-- "N" Car: has
    Car "1" *-- "1" Engine: has
    Ranker ..> CarRacingRecord: creates
```