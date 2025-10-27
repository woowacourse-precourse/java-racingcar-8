# java-racingcar-precourse

우아한테크코스(Woowa Tech Course) 웹 백엔드 8기 2주 차 프리코스 과제 : 자동차 경주
---

### 회고

정리된 문서 : [reaction_paper.md](docs/reaction_paper.md)

---

### 요구사항분석

요구사항 문서 : [mission.md](docs/mission.md)

- 과제 진행 요구사항
    - 이슈 없음
- 기능 요구 사항
    - 입력에 대한 오류 케이스를 추가
- 프로그래밍 요구 사항
    - 이슈 없음

---

### 기능 목록

| ID | 카테고리 | 기능 이름 한글      | 기능 이름 영어               |
|----|------|---------------|------------------------|
| 1  | 입력   | 경주할 자동차 이름 입력 | input names            |
| 2  | 처리   | 구분자로 이름 구별    | distinct each name     |
| 3  | 입력   | 시도할 차수 입력     | input turn             |
| 4  | 처리   | 경주 시작         | start race             |
| 5  | 처리   | 차수마다 진행       | advance each turn      |
| 6  | 처리   | 랜덤하게 자동차 이동   | randomly move car      |
| 7  | 출력   | 차수별 스코어 출력    | output score each turn |
| 8  | 출력   | 우승자 출력        | output winner          |

### 오류

- 자동차 수가 2대 미만인경우
- 빈 이름을 넣은 경우
- 중복된 이름인 경우
- 5자 초과의 이름인 경우
- 입력된 차수가 1미만 또는 숫자가 아닌경우

### 도메인 모델 분석

*값(Value)과 엔티티(Entity)도출*

**값(Value)**

| 이름    | 영어이름     | 설명                                |
|-------|----------|-----------------------------------|
| 이름    | name     | 문자열 값을 가진다. 5자 이하이고 빈 이름을 가질 수 없다 |
| 차수(回) | turn     | 0 이상의 정수의 값을 가진다                  |
| 거리    | distance | 0 이상의 정수의 값을 가진다                  |

**엔티티(Entity)**

| 이름 | 영어이름 | 설명                                         |
|----|------|--------------------------------------------|
| 차  | car  | 이름을 식별자로 가진다. 이동횟수 상태값을 가진다. 움직이거나 멈출 수 있다 |

*협력 객체 도출*

| 이름     | 영어이름        | 설명                                                   |
|--------|-------------|------------------------------------------------------|
| 운전자    | driver      | 운전 가능한 것을 운전한다.                                      |
| 자동차 공장 | car factory | 이름과 운전자를 가지고 차를 만든다.                                 |
| 차량들    | cars        | 0 개 이상의 이상의 차를 가진다. 차를 움직이는 등의 배치 조작을 전달 한다.         |
| 경주     | race        | 차량들을 가지며 경주에 필요한 기능을 제공 한다. 필요한 차량은 2대 이상, 차수는 1이상이다 |

### 인수테스트 케이스

| ID | 제목            | 재현될 상황                            | 예상되는 결과                          |
|----|---------------|-----------------------------------|----------------------------------|
| 1  | 정상진행 1        | 3 대의 자동차가 5회의 차수 끝에 1대가 우승하는 시나리오 |                                  |
| 2  | 정상진행 2        | 5 대의 자동차가 3회의 차수 끝에 2대가 우승하는 시나리오 |                                  |
| 3  | 자동차가 2대 미만인경우 | 1대의 차량을 입력                        | IllegalArgumentException 발생 후 종료 |
| 4  | 중복된 이름        | 5개의 이름 중 2개를 중복으로 입력              | IllegalArgumentException 발생 후 종료 |
| 5  | 5자 초과의 이름     | 5개의 이름 중 1개를 6자로 입력               | IllegalArgumentException 발생 후 종료 |
| 6  | 부적절한 차수입력     | "0" , "A" , "1.1" 입력              | IllegalArgumentException 발생 후 종료 |
| 7  | 빈문자열 이름       | "이름에 빈문자열을 입력"                    | IllegalArgumentException 발생 후 종료 |

---

### 주안점

- 관심사 분리 : 입출력 기술을 담당하는 어댑터와 비지니스 로직을 관리하는 헥사곤을 분리
- 의존성 역전, 주입
- 불변성 : 값 클래스, 일급 콜렉션 등에 적용
- SOLID

---

### 클래스 다이어그램 (hexagon)

```mermaid
classDiagram
    direction TB
    class RaceBroadcaster {
        publishStart()
        relayScores(Race race)
        announceWinner(Race race)
    }

    class Vehicle~T~ {
        T move()
        T strop()
    }

    class Driver {
        Vehicle drive(Vehicle)
    }

    class Name {
        String value
    }

    class RaceInitialization {
        Turn turn
        Names names
    }

    class RacingGame {
        start()
    }

    class Race {
        - Cars cars
        - Names names
        Race advance()
        boolean isAdvanceable()
        Cars getWinners()
    }

    class RaceInitializationProvider {
        RaceInitialization get()
    }

    class CarFactory {
        Car product(Name name)
    }

    class RacingCarFactory {
        - DriverSupplier supplier
    }

    class Distance {
        long value
        Distance increase()
    }

    class Cars {
        - List~Car~ cars
        Cars add(Car)
        Cars getMaxDisatnce()
    }

    class Names {
        - List~Name~ names
        Names add(Name)
    }

    class turn {
        long left
        Turn deduct()
    }

    class Car {
        - Name name
        - Distance distance
        - Driver driver
        Car driver()
        Car move()
        car Stop()
    }

    class DriverSupplier {
        Driver get()
    }

    class RacingGameService {
        - CarFactory
        - RaceInitializationProvider
        - RaceBroadcaster
    }

    <<interface>> RaceBroadcaster
    <<interface>> Vehicle
    <<interface>> Driver
    <<interface>> RacingGame
    <<interface>> RaceInitializationProvider
    <<interface>> CarFactory
    <<interface>> DriverSupplier

    Vehicle <|.. Car
    Driver --o Car
    Name --o Car
    Distance --o Car
    Car "n" --o Cars
    Cars --o Race
    turn --o Race
    Name "n" --o Names
    Vehicle <.. Driver
    Names --o RaceInitialization
    turn --o RaceInitialization
    RacingGameService ..> RaceInitializationProvider
    Race <.. RacingGameService
    RacingGameService ..> RaceBroadcaster
    RaceInitialization <.. RaceInitializationProvider
    CarFactory <|.. RacingCarFactory
    RacingGameService ..> CarFactory
    RacingCarFactory ..> DriverSupplier
    RacingGameService ..|> RacingGame


```