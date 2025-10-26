# java-racingcar-precourse with Inseo :P

# 자동차 경주 게임
_____

## 주차 목표

초간단 자동차 경주 게임을 구현하여 객체지향 설계 및 개발을 연습한다.

### 핵심 요구사항
- 주어진 횟수 동안 n대의 자동차는 전진 또는 멈출 수 있다.
- 각 자동차에 이름을 부여할 수 있다. 전진하는 자동차를 출력할 때 자동차 이름을 같이 출력한다.
- 자동차 이름은 쉼표(,)를 기준으로 구분하며 이름은 5자 이하만 가능하다.
- 사용자는 몇 번의 이동을 할 것인지를 입력할 수 있어야 한다.
- 전진하는 조건은 0에서 9 사이에서 무작위 값을 구한 후 무작위 값이 4 이상일 경우이다.
- 자동차 경주 게임을 완료한 후 누가 우승했는지를 알려준다. 우승자는 한 명 이상일 수 있다.
- 우승자가 여러 명일 경우 쉼표(,)를 이용하여 구분한다.
- 사용자가 잘못된 값을 입력할 경우 IllegalArgumentException을 발생시킨 후 애플리케이션은 종료되어야 한다.

_____

## 입출력 요구사항

### 입력
- **경주할 자동차 이름**: 쉼표(,) 기준으로 구분
  ```
  pobi,woni,jun
  ```
- **시도할 횟수**: 양의 정수
  ```
  5
  ```

### 출력
- **차수별 실행 결과**: 각 라운드마다 자동차의 이동 상태 출력
  ```
  pobi : --
  woni : ----
  jun : ---
  ```
- **최종 우승자**: 단독 우승 또는 공동 우승
  ```
  최종 우승자 : pobi
  최종 우승자 : pobi, jun
  ```

### 실행 결과 예시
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

_____

## 설계 개요

### 기획 의도
실제 세계에서 일어날 수 있는 자동차 경주 게임 형태를 객체로 모델링하는 데 중점을 두었습니다.
게임 진행자(RacingGame)가 여러 자동차(Car)를 관리하며, 라운드별 진행 상황과 승자를 추적하는 구조로 설계했습니다.

### 작업 계획 요약

#### 아키텍처
**MVC 패턴** 기반으로 설계하여 관심사를 분리하고 테스트 가능한 구조를 구성합니다.

- **Model (도메인)**:
    - `Car`: 자동차 개별 객체 (이름, 위치, 이동)
    - `RacingGame`: 게임 진행자 (라운드 관리, 게임 상태 관리, 우승자 결정)

- **View (입출력)**:
    - `InputView`: 사용자 입력 처리
    - `OutputView`: 결과 출력

- **Controller**:
    - `Application`: 전체 흐름 제어

- **Utility**:
    - `RandomNumberGenerator`: 난수 생성
    - `Validator`: 입력 검증
_____

## 작업 계획

### 1. MVC 패턴의 클래스 설계

#### 1.1 Model (도메인 클래스)

**Car** - 자동차 개별 객체
- 필드
    - `String name`: 자동차 이름
    - `int position`: 현재 위치
- 메서드
    - `Car createCar()`: 정적 팩토리 메서드로 자동차 생성
    - `String getName()`: 이름 반환
    - `int getPosition()`: 현재 위치 반환
    - `void move()`: 랜덤값을 받아 위치 업데이트

**RacingGame** - 게임 진행 및 라운드 관리
- 필드
    - `List<Car> cars`: 참가 자동차 목록
    - `int roundCount`: 총 시도 횟수
    - `int currentRound`: 현재 라운드
    - `int leadPosition`: 선두 위치
    - `List<Car> leads`: 선두 자동차들
  
- 메서드
    - `RacingGame createGame()`: 자동차들과 게임 생성
    - `void playRound()`: 한 라운드 실행
    - `List<Car> getCars()`: 자동차 목록 반환
    - `List<Car> getWinners()`: 우승 리스트 반환
    - `List<Car> getCarsAtLeadPosition()`: 선두 자동차 리스트 반환
    - `int getCurrentRound()`: 현재 라운드 반환
    - `int getLeadPosition()`: 선두 위치 반환
    - `void updateLeadPosition()`: 선두 위치 업데이트
    - `void updateLeads()`: 선두 자동차 업데이트  
    - `void updateCurrentRound()`: 현재 라운드 증가

#### 1.2 View (뷰 클래스)

**InputView** - 사용자 입력 처리
- 메서드
    - `List<String> readCarNames()`: 자동차 이름 입력
    - `int readRoundCount()`: 시도 횟수 입력

**OutputView** - 결과 출력
- 메서드
    - `void printRoundResult()`: 라운드별 결과 출력
    - `void printWinners()`: 최종 우승자 출력

#### 1.3 Controller

**Application** - 게임 전체 흐름 제어
- 메서드
    - `void run()`: 게임 실행

#### 1.4 유틸리티 클래스

**RandomNumberGenerator** - 난수 생성
- 메서드
    - `int generate()`: 난수 생성

**Validator** - 입력 검증
- 메서드
    - `void validateCarNames()`: 자동차 이름 검증
    - `void validateRoundCount()`: 양의 정수 검증

### 2. 클래스별 메서드 설계

#### 2.1 Car
```java
public static Car createCar(String name)
  - 이름으로 자동차 생성
  - position은 0으로 초기화

public String getName()
  - 자동차 이름 반환

public int getPosition()
  - 현재 위치 반환

public void move(int randomValue)
  - 외부에서 생성된 randomValue를 받아 이동 판단
  - randomValue가 4 이상이면 position++
  - 4 미만이면 정지
```

#### 2.2 RacingGame
```java
public static RacingGame createGame(List<String> names, int roundCount)
  - 레이싱 게임 생성

public List<Car> getCars()
  - 자동차 목록 반환

public void playRound()
  - 모든 자동차에 대해 랜덤값(0~9) 생성
  - 생성된 랜덤값을 각 자동차의 move(randomValue)에 전달
  - updateLeadPosition() 호출
  - updateLeads() 호출
  - updateCurrentRound() 호출

public List<Car> getWinners()
  - leadPosition과 같은 position을 가진 자동차들 반환

public List<Car> getLeads()
  - 현재 선두 자동차들 반환

public void updateLeads()
  - leadPosition과 같은 position을 가진 자동차들로 leads 갱신

public int getLeadPosition()
  - 선두 위치 반환

public void updateLeadPosition()
  - 모든 자동차 중 최대 position 찾아서 leadPosition 갱신

public int getCurrentRound()
  - 현재 라운드 번호 반환

public void updateCurrentRound()
  - currentRound++
```

#### 2.3 InputView
```java
public List<String> readCarNames()
  - "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)" 출력
  - 입력받은 문자열을 쉼표로 분리하여 리스트 반환

public int readRoundCount()
  - "시도할 횟수는 몇 회인가요?" 출력
  - 정수 입력받아 반환
```

#### 2.4 OutputView
```java
public void printRoundResult(List<Car> cars, int currentRound)
  - 각 자동차의 이름과 위치를 "-"로 표현하여 출력
  - 형식: "이름 : ---"

public void printWinners(List<Car> winners)
  - "최종 우승자 : " 출력
  - 우승자가 여러 명이면 쉼표로 구분하여 출력
```

#### 2.5 Validator
```java
public void validateCarNames(List<String> names)
  - 각 이름에 대해 not Empty 판별
  - 각 이름에 대해 이름 길이 제한 판별

public void validateRoundCount(int count)
  - 1 미만이면 IllegalArgumentException 발생
```


### 3. 테스트 코드 작성 계획

#### 3.1 Car 클래스 테스트
- [X] 자동차 생성 테스트
- [X] 이름 반환 테스트
- [X] 초기 위치 테스트
- [X] 4 이상일 때 전진 테스트
- [X] 4 미만일 때 정지 테스트
- [X] 여러 번 이동 후 위치 확인 테스트

#### 3.2 RacingGame 클래스 테스트
- [ ] 게임 생성 테스트
- [ ] 자동차 목록 반환 테스트
- [ ] 한 라운드 실행 테스트
- [ ] 선두 위치 업데이트 테스트
- [ ] 선두 자동차 업데이트 테스트 
- [ ] 현재 라운드 업데이트 테스트 
- [ ] 단독 우승자 선정 테스트
- [ ] 공동 우승자 선정 테스트

#### 3.3 Validator 클래스 테스트
- [ ] 빈 이름 예외 테스트
- [ ] 5자 초과 이름 예외 테스트
- [ ] 정상 이름 검증 테스트
- [ ] 시도 횟수 0 이하 예외 테스트
- [ ] 시도 횟수 음수 예외 테스트
- [ ] 정상 시도 횟수 검증 테스트

_____