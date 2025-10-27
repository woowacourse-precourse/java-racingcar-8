# 전략 패턴(Strategy Pattern) 리팩토링 의사결정 과정

## 1. 리팩토링 배경

### 문제점
기존 `Car` 클래스는 이동 로직이 내부에 강하게 결합되어 있었습니다.

```java
public void tryMove() {
    int randomValue = Randoms.pickNumberInRange(RANDOM_MIN, RANDOM_MAX);
    if (randomValue >= MOVE_THRESHOLD) {
        move();
    }
}
```

이러한 구조는 다음과 같은 문제를 야기했습니다:
- **테스트 어려움**: 랜덤 로직 때문에 결과를 예측할 수 없어 테스트 작성이 어려움
- **확장성 부족**: 다른 이동 전략(예: 일정한 패턴, 사용자 입력 기반)을 추가하기 어려움
- **단일 책임 원칙(SRP) 위반**: `Car`가 자동차의 상태 관리와 이동 전략을 동시에 담당

---

## 2. 해결 방안: 전략 패턴 적용

### 전략 패턴이란?
전략 패턴은 알고리즘군을 정의하고 각각을 캡슐화하여 교환 가능하게 만드는 디자인 패턴입니다.

### 적용 구조

#### 2.1 MoveStrategy 인터페이스
```java
public interface MoveStrategy {
    boolean shouldMove();
}
```

**역할**: 이동 전략의 공통 인터페이스를 정의

#### 2.2 RandomMoveStrategy 구현
```java
public class RandomMoveStrategy implements MoveStrategy {
    private static final int RANDOM_MIN = 0;
    private static final int RANDOM_MAX = 9;
    private static final int MOVE_THRESHOLD = 4;

    @Override
    public boolean shouldMove() {
        int randomValue = Randoms.pickNumberInRange(RANDOM_MIN, RANDOM_MAX);
        return randomValue >= MOVE_THRESHOLD;
    }
}
```

**역할**: 실제 게임에서 사용되는 랜덤 이동 전략

#### 2.3 FixedMoveStrategy 구현 (테스트용)
```java
public class FixedMoveStrategy implements MoveStrategy {
    private final boolean shouldMove;

    public FixedMoveStrategy(boolean shouldMove) {
        this.shouldMove = shouldMove;
    }

    @Override
    public boolean shouldMove() {
        return shouldMove;
    }
}
```

**역할**: 테스트 시 이동 여부를 제어할 수 있는 전략

#### 2.4 Car 클래스 리팩토링
```java
public class Car {
    private final String name;
    private final MoveStrategy moveStrategy;  // 전략 주입
    private int position;

    public Car(String name, MoveStrategy moveStrategy) {
        validateName(name);
        this.name = name;
        this.moveStrategy = moveStrategy;
        this.position = 0;
    }

    public void tryMove() {
        if (moveStrategy.shouldMove()) {  // 전략에 위임
            move();
        }
    }
}
```

**변경점**:
- 이동 전략을 생성자로 주입받음
- 이동 판단을 `MoveStrategy`에 위임

---

## 3. 얻은 이점

### 3.1 테스트 용이성 향상
**Before**: 랜덤값 때문에 테스트 불가능
```java
@Test
void 자동차_이동() {
    Car car = new Car("pobi");
    car.tryMove();
    // 결과를 예측할 수 없음
}
```

**After**: 고정된 전략으로 테스트 가능
```java
@Test
void MoveStrategy로_항상_전진하는_자동차() {
    MoveStrategy moveStrategy = new FixedMoveStrategy(true);
    Car car = new Car("pobi", moveStrategy);

    car.tryMove();
    car.tryMove();
    car.tryMove();

    assertThat(car.getPosition()).isEqualTo(3);  // 예측 가능!
}
```

### 3.2 확장성 증가
새로운 이동 전략을 추가할 때 기존 코드 수정 없이 새로운 전략 클래스만 추가하면 됩니다.

**예시: 사용자 입력 기반 전략**
```java
public class UserInputMoveStrategy implements MoveStrategy {
    private final Scanner scanner;

    @Override
    public boolean shouldMove() {
        return scanner.nextBoolean();
    }
}
```

### 3.3 단일 책임 원칙(SRP) 준수
- `Car`: 자동차의 상태(이름, 위치) 관리
- `MoveStrategy`: 이동 여부 결정 로직
- 각 클래스가 하나의 책임만 가짐

### 3.4 개방-폐쇄 원칙(OCP) 준수
- 확장에는 열려있음 (새로운 전략 추가 가능)
- 수정에는 닫혀있음 (기존 코드 변경 불필요)

---

## 4. 트레이드오프

### 장점
- ✅ 테스트 가능성 대폭 향상
- ✅ 새로운 이동 전략 추가 용이
- ✅ 코드의 책임 분리
- ✅ 런타임에 전략 변경 가능

### 단점
- ⚠️ 클래스 수 증가 (인터페이스 + 구현체들)
- ⚠️ 간단한 로직에 대한 오버엔지니어링 가능성
- ⚠️ 초기 학습 곡선

### 의사결정
이 프로젝트에서는 **테스트 가능성과 확장성**이 코드 복잡도 증가보다 더 중요하다고 판단하여 전략 패턴을 적용했습니다.

---

## 5. 결론

전략 패턴 적용을 통해:
1. **테스트 커버리지**를 높일 수 있었습니다
2. **코드의 유연성**이 향상되었습니다
3. **객체지향 설계 원칙**을 준수하게 되었습니다

단순히 패턴을 적용하는 것을 넘어, **테스트 가능한 코드**와 **변화에 유연한 설계**를 가능하게 만들었습니다
