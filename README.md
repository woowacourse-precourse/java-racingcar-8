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
- [x] 라운드별 자동차 위치 출력 기능
- [x] 최종 우승자 출력 기능

### 데이터 전송 기능
- [x] 자동차 상태 스냅샷 생성
- [x] 라운드 결과 데이터 구성
- [x] 우승자 결과 데이터 구성

### 자동차 관리 기능
- [x] 입력 문자열을 쉼표 기준으로 파싱
- [x] 자동차 이름 유효성 검증
- [x] 자동차 이름 중복 검증
- [x] 자동차 위치 정보 관리
- [x] 자동차 객체 생성 및 관리
- [x] 경주 참여 자동차들 관리

### 숫자 제공 기능
- [x] 0~9 사이 랜덤 숫자 제공

### 자동차 움직임 기능
- [x] 임계값 이상일 때 이동 판단
- [x] 자동차 전진 기능
- [x] 여러 자동차 일괄 이동 처리

### 라운드 진행 기능
- [x] 시도 횟수 유효성 검증
- [x] 지정된 횟수만큼 라운드 실행
- [x] 경주 게임 전체 흐름 관리

### 우승자 결정 기능
- [x] 최대 이동 거리 계산
- [x] 최대 거리 기준 우승자 필터링
- [x] 우승자 목록 반환

### 게임 제어 기능
- [x] 게임 전체 흐름 제어
- [x] 의존성 주입

### 테스트
- [x] 자동차 이름 파싱 검증
- [x] 자동차 이름 유효성 검증
- [x] 자동차 이름 중복 검증
- [x] 시도 횟수 유효성 검증
- [x] 이동 전략 판단 검증
- [x] 우승자 판별 검증
- [x] 전체 게임 시나리오 통합 테스트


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
    ├── race
    │   ├── Race
    │   ├── AttemptCount
    │   ├── strategy
    │   │   ├── MoveStrategy (interface)
    │   │   └── ThresholdMoveStrategy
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

#### Domain - Race
- **Race**: 경주에 참여하는 자동차들을 관리
- **AttemptCount**: 시도 횟수의 유효성을 검증

#### Domain - Race - Strategy
- **MoveStrategy (interface)**: 자동차 이동 전략을 정의하는 인터페이스
- **ThresholdMoveStrategy**: 임계값 기반 이동 전략 구현

#### Domain - Race - Judge
- **WinnerJudge (interface)**: 우승자 판별 기준을 정의하는 인터페이스
- **DistanceBasedWinnerJudge**: 가장 멀리 이동한 자동차를 우승자로 판별

#### Domain - Provider
- **NumberProvider (interface)**: 이동 판단을 위한 숫자 제공 계약을 정의하는 인터페이스
- **RandomNumberProvider**: 랜덤 방식으로 숫자를 제공하는 구현체

---

## 회고

### 개발 집중 포인트 (4가지)

1. **디자인 패턴 적극 활용**  
2. **DDD 원칙에 따른 도메인 역할 분리**  
3. **메서드 네이밍의 일관성과 의미 중심 설계**  
4. **Top-Down → Bottom-Up 개발 방식 전환 시도**

#### 디자인 패턴 적용
- **팩토리 메서드 패턴**  
  - `CarName`, `AttemptCount` 객체를 생성 시점에서 검증하도록 구성.  
- **전략 패턴 (Strategy Pattern)**  
  - `WinnerJudge`, `MoveStrategy`를 인터페이스화하여 추후 다양한 전략 추가 시 유연하게 확장 가능.  
- 등 여러 패턴 적용
- 단순히 따라 쓰는 것이 아닌, 패턴의 의도와 적용 시점을 직접 학습 및 활용.


#### 도메인 설계 & DDD 적용
- **Car 불변성 보장**  
  - `CarName`, `Position`을 일급 객체로 분리.  
  - `Position`은 재생성 방식을 통해 불변성을 유지.  
  - `Comparable` 구현으로 우승자 비교 기능 추가.  
- **Race 도메인 책임 분리**  
  - `WinnerJudge`, `MoveStrategy`, `NumberProvider` 등 외부 컴포넌트로 세분화하여 단일 책임 원칙 유지.  
- **DTO 계층 활용**  
  - Controller ↔ Domain 간 데이터 전달을 담당.  
  - 과도한 설계를 피하기 위해 Mapper는 생략하고 Domain 내부 변환 메서드로 대체.  
- **확장성 고려 vs 과설계 방지**  
  - RacingRule 등의 불필요한 확장은 삭제하여 복잡도 감소.

#### 메서드 네이밍 & 테스트 네이밍
- **의도 중심 네이밍**  
  - `getPosition()` → `position()`처럼 도메인 용어 중심의 표현 사용.  
- **캡슐화 강화**  
  - 외부에서 값 비교 대신 판단 로직을 도메인 내부로 위임.  
- **테스트 네이밍 규칙 통일**  
  - `should_기대결과_When_테스트상태` 패턴으로 가독성 및 일관성 확보.


#### Bottom-Up 개발 시도
- 기존 Top-Down 대신 **하위 단위부터 개발**.  
- 잦은 설계 변경이 있었지만 **단위 테스트 기반 안정성 확보**.  
- Top-Down: 전체 흐름 파악에 유리 / Bottom-Up: 구조적 탄탄함 확보.

#### 소감
- 주석보다 **메서드 명으로 코드 의도 표현**에 집중.  
- **객체지향 원칙**과 **책임 분리의 중요성**을 체감.  
- 설계에 투자한 시간이 많았지만, 그만큼 **깊은 고민과 성장**.  
- 다음 주차에는 이번 설계 경험을 바탕으로 **더욱 깊이 있는 코드 리뷰와 구조 개선**에 집중할 예정.


---

### 시퀀스 다이어그램

![PlantUML Diagram](./docs/sequence_diagram.png)


---