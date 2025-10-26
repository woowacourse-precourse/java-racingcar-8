# 자동차 경주 게임

콘솔 기반 자동차 경주 게임 - **전략 패턴**과 **팩토리 패턴**을 적용한 테스트 가능한 구조

---

## 📦 패키지 구조

```
racingcar/
├── controller/      # 게임 흐름 제어
├── domain/          # 도메인 모델 (Car, RacingGame, CarFactory)
├── strategy/        # 이동 전략 (전략 패턴)
├── validator/       # 입력 검증
└── view/            # 입출력 처리
```

---

## 🎯 요구사항 요약

### 기능 요구사항
- n대의 자동차가 주어진 횟수만큼 전진 또는 정지
- 자동차 이름: 쉼표 구분, 5자 이하
- 전진 조건: 0~9 난수가 4 이상
- 우승자 판정 및 출력 (복수 가능)
- 잘못된 입력 시 IllegalArgumentException

### 프로그래밍 요구사항
- indent depth 2 이하
- 3항 연산자 미사용
- 단일 책임 함수
- JUnit 5 + AssertJ 테스트

---

## 🎨 적용된 디자인 패턴

### 1. 전략 패턴 (Strategy Pattern)

**목적**: 난수 생성 로직을 추상화하여 테스트 가능하게 만들기

**구조**:
- `MoveStrategy` 인터페이스: 이동 전략 정의
- `RandomMoveStrategy`: 실제 난수 생성 (프로덕션용)
- `FixedMoveStrategy`: 고정값 반환 (테스트용)

**장점**:
- 테스트에서 예측 가능한 동작 보장
- 새로운 이동 전략 추가 용이 (AI, 수동 등)
- 의존성 역전을 통한 유연한 설계

---

### 2. 팩토리 패턴 (Factory Pattern)

**목적**: 자동차 생성 로직 캡슐화

**구조**: `CarFactory.createCars()` 정적 메서드

**장점**:
- 생성 로직 집중화
- 생성 방식 변경 시 한 곳만 수정
- 단일 책임 원칙 준수

---

### 3. MVC 패턴

**구조**:
- **Model** (`domain`): 비즈니스 로직
- **View** (`view`): 입출력 처리
- **Controller** (`controller`): 흐름 제어

---

### 4. 단일 책임 원칙 (SRP)

| 클래스 | 책임 |
|--------|------|
| `Car` | 자동차 상태 관리 |
| `CarFactory` | 자동차 생성 |
| `CarNameValidator` | 이름 검증 |
| `RacingCountValidator` | 횟수 검증 |
| `RacingGame` | 게임 진행 |
| `InputView` | 입력 처리 |
| `OutputView` | 출력 처리 |
| `RacingGameController` | 흐름 조율 |

---

## 🧪 테스트 전략

### 전략 패턴을 활용한 결정적 테스트

난수가 개입되는 로직도 전략 패턴으로 예측 가능하게 테스트 가능

### 작성된 테스트

- **Domain**: `CarTest`, `CarFactoryTest`, `RacingGameTest`
- **Validator**: `CarNameValidatorTest`, `RacingCountValidatorTest`
- **Strategy**: `MoveStrategyTest`, `RandomMoveStrategyTest`
- **View**: `OutputViewTest`
- **Controller**: `RacingGameControllerTest`

---

## ✅ 체크리스트

- [ ] 전략 패턴 적용
- [ ] 팩토리 패턴 적용
- [ ] MVC 패턴 적용
- [ ] 패키지 구조 개선
- [ ] 모든 클래스별 테스트 작성
- [ ] 모든 테스트 통과
- [ ] 빌드 성공

