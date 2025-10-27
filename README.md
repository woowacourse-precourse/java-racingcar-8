# java-racingcar-precourse

## 기능 요구 사항
- 주어진 횟수 동안 n대의 자동차는 전진 또는 멈출 수 있다.
- 각 자동차에 이름을 부여할 수 있다. (쉼표(,) 기준으로 구분, 5자 이하)
- 사용자는 몇 번의 이동을 할 것인지를 입력할 수 있어야 한다.
- 전진 조건: 0~9 사이의 무작위 값이 4 이상일 경우
- 우승자는 한 명 이상일 수 있다. (공동 우승 가능)
- 잘못된 값 입력 시 `IllegalArgumentException` 발생 후 종료

## 패키지 구조
```
racingcar/
├── Application.java              # 진입점
├── controller/
│   └── GameController.java       # 게임 흐름 제어
├── domain/
│   ├── Car.java                  # 자동차 (이름, 위치, 이동)
│   ├── Cars.java                 # 자동차 목록 관리
│   └── RacingGame.java           # 게임 규칙 및 라운드 진행
├── view/
│   ├── InputView.java            # 사용자 입력 처리
│   └── OutputView.java           # 결과 출력 처리
└── validator/
    └── InputValidator.java       # 입력값 검증
```

---

## ✅ 구현할 기능 목록

### 1️⃣ 도메인 (Domain)

#### **Car (자동차)**
- [ ] **Car 생성 및 이름 검증 기능 구현**
  - 생성자를 통해 이름과 위치(0) 초기화
  - validateName() 메서드로 이름이 null, 빈 문자열, 5자 초과 검증하여 IllegalArgumentException 발생
  - getName(), getPosition() 메서드 구현
  - 관련 테스트 코드 작성

- [ ] **Car 전진 기능 구현**
  - moveForward() 메서드로 위치를 1 증가
  - getPosition() 메서드로 현재 위치 반환
  - 관련 테스트 코드 작성

#### **Cars (자동차 목록)**
- [ ] **Cars 자동차 목록 관리 기능 구현**
  - List<String> 이름 목록으로 Cars 객체 생성
  - validateCarNames()로 2대 미만 시 예외 발생
  - createCarsListFromCarNameList()로 Cars 이름 리스트를 받아서 이름마다 Car 객체 생성
  - moveForwardCar(int index) 메서드로 특정 인덱스의 자동차 전진
  - getCars() 메서드로 불변 자동차 목록 반환
  - 관련 테스트 코드 작성

- [ ] **Cars 우승자 결정 기능 구현**
  - findWinners() 메서드로 최대 위치 자동차들 반환
  - 단독 우승 및 공동 우승 처리
  - 관련 테스트 코드 작성

#### **RacingGame (게임 규칙)**
- [ ] **RacingGame 게임 진행 로직 구현**
  - Cars 객체를 받는 생성자 구현
  - playRound() 메서드로 한 라운드 진행
    - 0~9 랜덤 값 생성 (Randoms.pickNumberInRange 사용) 
    - 랜덤 값이 4 이상이면 해당 자동차 전진
  - getCars() 메서드로 현재 Cars 반환
  - 관련 테스트 코드 작성 (assertRandomNumberInRangeTest 사용)

---

### 2️⃣ 검증 (Validator)

#### **InputValidator (입력 조기 검증)**
- [ ] **입력값 조기 검증 기능 구현**
  - validateCarNames(List<String>): 자동차 이름 목록 검증
    - null 검증
    - 빈 목록 검증
    - 최소 2대 이상 검증
    - 각 이름이 빈 문자열/공백인지 검증
    - 각 이름이 5자 이하인지 검증
  - validateAndParseRoundCount(String): 시도 횟수 검증 및 파싱
    - null/빈 문자열/공백 검증
    - 정수 숫자 형식 검증 (NumberFormatException → IllegalArgumentException 변환)
    - 범위 검증 (1 이상)
    - 검증 완료 후 int 반환
  - validateRoundCount(int): 시도 횟수 범위 검증
    - 1 이상인지 검증
  - 적절한 예외 메시지와 함께 IllegalArgumentException 발생
  - 관련 테스트 코드 작성

---

### 3️⃣ 입출력 (View)

#### **InputView (입력)**
- [ ] **사용자 입력 기능 구현**
  - readCarNames(): 자동차 이름 입력 후 쉼표로 분리하여 List<String> 반환
    - 프롬프트 출력 후 Console.readLine()으로 입력 받기
    - 쉼표(,)로 분리 후 각 이름 trim 처리
  - readRoundCount(): 시도 횟수 입력 후 String 반환
    - 프롬프트 출력 후 Console.readLine()으로 입력 받기
    - 검증 및 파싱은 InputValidator에 위임

#### **OutputView (출력)**
- [ ] **게임 결과 출력 기능 구현**
  - printResultHeader(): "실행 결과" 헤더 출력
  - printRoundResult(): 각 자동차의 이름과 위치(-)를 출력
  - printWinners(): 우승자를 쉼표로 구분하여 출력

---

### 4️⃣ 컨트롤러 (Controller)

#### **RacingGameController (흐름 제어)**
- [ ] **게임 전체 흐름 제어 기능 구현**
  - run() 메서드로 게임 시작부터 종료까지 전체 흐름 관리
  - 사용자 입력 받기 → 입력값 검증 → 게임 생성 → 라운드 진행 → 우승자 출력
  - 예외 발생 시 프로그램 종료

---

### 5️⃣ 진입점 (Application)

#### **Application (메인)**
- [ ] **프로그램 진입점 구현**
  - main() 메서드에서 RacingGameController 생성 및 실행

---

## 테스트 전략

### **TDD 개발 순서**
1. **Car** → 2. **Cars** → 3. **RacingGame** → 4. **InputValidator**

### **단위 테스트** (JUnit 5 + AssertJ)
- Car, Cars, RacingGame, InputValidator는 TDD로 개발
- 랜덤 테스트는 `assertRandomNumberInRangeTest` 사용

---

## 예외 처리 정리

### **검증 위치별 예외**

#### **InputValidator (조기 검증)**

| 상황 | 예외 타입 | 메시지 |
|------|----------|--------|
| 자동차 이름 목록이 null | IllegalArgumentException | "자동차 이름 목록이 null입니다." |
| 자동차 이름 목록이 비어있음 | IllegalArgumentException | "자동차 이름 목록이 비어있습니다." |
| 자동차가 2대 미만 | IllegalArgumentException | "자동차는 최소 2대 이상이어야 합니다." |
| 자동차 이름이 빈 문자열 | IllegalArgumentException | "자동차 이름은 비어있을 수 없습니다." |
| 자동차 이름이 공백만 있음 | IllegalArgumentException | "자동차 이름은 비어있을 수 없습니다." |
| 자동차 이름이 5자 초과 | IllegalArgumentException | "자동차 이름은 5자 이하여야 합니다." |
| 시도 횟수 입력이 null/빈 문자열/공백 | IllegalArgumentException | "시도 횟수를 입력해주세요." |
| 시도 횟수가 정수가 아님 | IllegalArgumentException | "시도 횟수는 정수 숫자여야 합니다." |
| 시도 횟수가 0 이하 | IllegalArgumentException | "시도 횟수는 1 이상이어야 합니다." |

#### **Car (도메인 자체 방어)**

| 상황 | 예외 타입 | 메시지 |
|------|----------|--------|
| 이름이 null | IllegalArgumentException | "자동차 이름은 비어있을 수 없습니다." |
| 이름이 빈 문자열 | IllegalArgumentException | "자동차 이름은 비어있을 수 없습니다." |
| 이름이 공백만 있음 | IllegalArgumentException | "자동차 이름은 비어있을 수 없습니다." |
| 이름이 5자 초과 | IllegalArgumentException | "자동차 이름은 5자 이하여야 합니다." |

#### **Cars (도메인 불변성 보장)**

| 상황 | 예외 타입 | 메시지 |
|------|----------|--------|
| 이름 목록이 null | IllegalArgumentException | "경주에는 최소 2대의 자동차가 필요합니다." |
| 자동차가 2대 미만 | IllegalArgumentException | "경주에는 최소 2대의 자동차가 필요합니다." |


| 상황                        | 예외 타입 | 메시지                    |
|---------------------------|----------|------------------------|
| 자동차 이름이 5자 초과             | IllegalArgumentException | "자동차 이름은 5자 이하여야 합니다." |
| 자동차 이름이 null이거나 빈 리스트, 공백 | IllegalArgumentException | "자동차 이름은 비어있을 수 없습니다." |
| 자동차 이름 목록이 비어있음           | IllegalArgumentException | "자동차 이름은 비어있을 수 없습니다." |
| 시도 횟수가 0 이하               | IllegalArgumentException | "시도 횟수는 1 이상이어야 합니다."  |
| 시도 횟수가 숫자가 아님             | IllegalArgumentException | "시도 횟수가 숫자가 아닙니다."       |
|                           |                          |                          |

---

## 💻 실행 예시

### 입력
```
경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)
pobi,woni,jun
시도할 횟수는 몇 회인가요?
5
```

### 출력
```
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

---

## 사용 라이브러리
- JDK 21
- JUnit 5
- AssertJ
- camp.nextstep.edu.missionutils
  - `Randoms.pickNumberInRange()` - 랜덤 값 생성
  - `Console.readLine()` - 사용자 입력

---

## 프로그래밍 요구 사항 체크리스트
- [ ] indent depth 3을 넘지 않기 (2까지만 허용)
- [ ] 3항 연산자 사용하지 않기
- [ ] 함수가 한 가지 일만 하도록 작게 만들기
- [ ] 함수 길이 15라인 이하 권장
- [ ] `else` 예약어 지양하기
- [ ] 모든 기능을 테스트 코드로 검증하기
- [ ] JUnit 5와 AssertJ 사용하기
- [ ] 의미 있는 변수명, 메서드명 사용하기
- [ ] build.gradle 파일 변경하지 않기
- [ ] System.exit() 호출하지 않기
