# java-racingcar-8

## 기능 요구 사항

초간단 자동차 경주 게임을 구현한다.

### 게임 규칙
- 주어진 횟수 동안 n대의 자동차는 전진 또는 멈출 수 있다.
- 각 자동차에 이름을 부여할 수 있다. 전진하는 자동차를 출력할 때 자동차 이름을 같이 출력한다.
- 사용자는 몇 번의 이동을 할 것인지를 입력할 수 있어야 한다.
- 자동차 경주 게임을 완료한 후 누가 우승했는지를 알려준다. 우승자는 한 명 이상일 수 있다.

### 입력 조건
- 자동차 이름은 쉼표(`,`)를 기준으로 구분하며 이름은 **5자 이하**만 가능하다.
- 사용자가 잘못된 값을 입력할 경우 `IllegalArgumentException`을 발생시킨 후 애플리케이션은 종료되어야 한다.

### 이동 조건
- 전진하는 조건은 0에서 9 사이에서 무작위 값을 구한 후 무작위 값이 **4 이상**일 경우이다.

### 출력 조건
- 우승자가 여러 명일 경우 쉼표(`,`)를 이용하여 구분한다.

#### 커스텀 규칙
- 자동차 이름은 null이나 중복이 불가하다.
- 가능한 이동 횟수는 0 ~ 2,147,483,647 로 제한한다.

---

## 구현 기능 목록

### 입출력 기능
- [x] 자동차 이름 입력 기능
- [x] 시도 횟수 입력 기능
- [ ] 라운드별 자동차 위치 출력 기능
- [ ] 최종 우승자 출력 기능

### 데이터 전송 기능
- [ ] 자동차 상태 스냅샷 생성
- [ ] 라운드 결과 데이터 구성
- [ ] 우승자 결과 데이터 구성

### 자동차 관리 기능
- [x] 입력 문자열을 쉼표 기준으로 파싱
- [x] 자동차 이름 유효성 검증
- [ ] 자동차 이름 중복 검증
- [x] 자동차 위치 정보 관리
- [x] 자동차 객체 생성 및 관리
- [ ] 경주 참여 자동차들 관리

### 숫자 제공 기능
- [ ] 0~9 사이 랜덤 숫자 제공

### 자동차 움직임 기능
- [ ] 임계값 이상일 때 이동 판단
- [ ] 자동차 전진 기능
- [ ] 여러 자동차 일괄 이동 처리

### 라운드 진행 기능
- [ ] 시도 횟수 유효성 검증
- [ ] 지정된 횟수만큼 라운드 실행
- [ ] 경주 게임 전체 흐름 관리

### 우승자 결정 기능
- [ ] 최대 이동 거리 계산
- [ ] 최대 거리 기준 우승자 필터링
- [ ] 우승자 목록 반환

### 게임 제어 기능
- [ ] 게임 전체 흐름 제어
- [ ] 의존성 주입 및 객체 조립

### 테스트
- [ ] 자동차 이름 파싱 검증
- [x] 자동차 이름 유효성 검증
- [ ] 자동차 이름 중복 검증
- [ ] 시도 횟수 유효성 검증
- [ ] 이동 전략 판단 검증
- [ ] 우승자 판별 검증
- [ ] 전체 게임 시나리오 통합 테스트


---

## 설계

### 패키지 구조

```
racingcar
├── controller
│   └── RacingGameController
├── view
│   ├── InputView
│   └── OutputView
├── config
│   └── DIFactory
├── dto
│   ├── RoundResult
│   ├── CarStatus
│   └── WinnerResult
└── domain
    ├── car
    │   ├── Car
    │   ├── CarName
    │   ├── Position
    │   └── parser
    │       ├── Parser (interface)
    │       └── CarNameParser
    ├── racing
    │   ├── Racing
    │   ├── Race
    │   ├── AttemptCount
    │   ├── strategy
    │   │   ├── MoveStrategy (interface)
    │   │   └── ThresholdMoveStrategy
    │   ├── rule
    │   │   ├── RacingRule (interface)
    │   │   └── RoundRacingRule
    │   └── judge
    │       ├── WinnerJudge (interface)
    │       └── DistanceBasedWinnerJudge
    └── provider
        ├── NumberProvider (interface)
        └── RandomNumberProvider
```

### 클래스별 책임

#### Controller
- **RacingGameController**: 게임의 전체 흐름을 제어하고 View와 Domain 계층을 연결

#### View
- **InputView**: 사용자로부터 자동차 이름과 시도 횟수를 입력받음
- **OutputView**: 게임 진행 상황과 최종 우승자를 출력

#### Config
- **DIFactory**: 의존성 주입을 위한 객체 생성 및 조립

#### DTO
- **RoundResult**: 라운드별 전체 자동차 진행 상황을 담는 데이터 전송 객체
- **CarStatus**: 개별 자동차의 이름과 위치 정보를 담는 데이터 전송 객체
- **WinnerResult**: 우승자 목록 정보를 담는 데이터 전송 객체

#### Domain - Car
- **Car**: 자동차의 이름과 위치 정보를 관리
- **CarName**: 자동차 이름 저장 및 유효성 검증
- **Position**: 자동차의 위치 정보를 관리

#### Domain - Car - Parser
- **Parser (interface)**: 문자열 파싱을 정의하는 인터페이스
- **CarNameParser**: 쉼표로 구분된 자동차 이름 문자열을 파싱

#### Domain - Racing
- **Racing**: 경주 게임의 전체 라운드 진행을 담당
- **Race**: 경주에 참여하는 자동차들을 관리
- **AttemptCount**: 시도 횟수의 유효성을 검증

#### Domain - Racing - Strategy
- **MoveStrategy (interface)**: 자동차 이동 전략을 정의하는 인터페이스
- **ThresholdMoveStrategy**: 임계값 기반 이동 전략 구현

#### Domain - Racing - Rule
- **RacingRule (interface)**: 경주 진행 규칙을 정의하는 인터페이스
- **RoundRacingRule**: 라운드 기반 경주 규칙을 구현

#### Domain - Racing - Judge
- **WinnerJudge (interface)**: 우승자 판별 기준을 정의하는 인터페이스
- **DistanceBasedWinnerJudge**: 가장 멀리 이동한 자동차를 우승자로 판별

#### Domain - Provider
- **NumberProvider (interface)**: 이동 판단을 위한 숫자 제공 계약을 정의하는 인터페이스
- **RandomNumberProvider**: 랜덤 방식으로 숫자를 제공하는 구현체

---