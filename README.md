## 설계 방향 및 주의 사항

- 과도한 추상화, 메서드 분리, 클래스 분리는 하지 않는다.
- 단일 책임 원칙을 준수하지만, 필요이상의 분리는 클래스 쪼개기에 불가하다고 생각한다.
- 일반적인 PR의 경우 commit을 모두 정리하고 push하지만 변화의 과정을 보이기 위해 그대로 push한다.
    - file changed를 통해 리뷰를 하시면 더욱 편하게 할 수 있다.

## 설계적 판단 사항

- 생성자에서 private setter로 값을 검증하고 생성한다. 객체 생성시 부터 객체의 유효성을 보장해준다.
    - 예를 들어 `CarName` 생성 시 유효성을 검사한다.
- 숫자가 4이상 나오면 이동한다는 것은 차의 규칙인가 게임의 규칙인가?
    - 게임의 규칙이라고 판단한다.
    - 런타임에 차의 규칙이 바뀌는 것도 아니며 (전략 패턴 사용 X), 차의 고유한 특성도 아니다. (차 내부 X)
- 숫자가 랜덤한 상황은 어떻게 테스트 할 것인가?
    - RacingGame은 NumberGenerator 인터페이스에만 의존한다.
    - 어떤 generator를 쓸지는 외부에서 결정한다.
    - 이로써 테스트가 쉬워진다.
- "쉼표로 구분하기", "숫자로 변환하기"는 누구의 책임인가
    - 입력값 포맷에 따른 입력값 파싱은 컨트롤러의 역할이다.

## 기능적 판단 사항

- 매우 큰 숫자가 들어오면 어떻게 할 것인가?
    - 차 위치 내부적으로는 계산가능하게 두지만, 게임 규칙으로써 막는다.
    - 계산은 BigInteger로 진행한다.
- 자동차는 계속 상태가 변하기 때문에 현재 상태를 저장할 방법이 필요함.
    - CarSnapShot 클래스로 현재 상태를 보존

## 기능 구현 리스트

- [X] 자동차가 전진 또는 멈출 수 있다.
- [X] 각 자동차에 이름을 부여할 수 있다.
- [X] 자동차를 출력할 때 자동차 이름도 출력한다.
- [X] 자동차 이름은 쉼표를 기준으로 구분한다.
- [X] 자동차 이름은 5자 이하만 가능하다.
- [X] 사용자에게 몇 번 이동할 것인지 입력 받는다.
- [X] 0에서 9사이에서 무작위 값을 구한 후 4이상일 경우 전진한다.
- [X] 자동차 경주 게임을 완료한 후, 누가 우승했는지 출력한다.
- [X] 우승자는 한명 이상 일 수 있다.
- [X] 사용자가 잘못 입력한 경우 `IllegalArgumentExcpetion`을 발생시키고 종료한다.

## 패키지 구조

```
racingcar
├── Application.java
├── controller
│   ├── dto
│   │   └── GameResultDto.java
│   ├── InputParser.java
│   └── RacingCarController.java
├── model
│   ├── Car.java
│   ├── CarName.java
│   ├── CarPosition.java
│   ├── dto
│   │   ├── CarSnapshot.java
│   │   ├── GameSnapshot.java
│   │   └── RoundSnapshot.java
│   ├── NumberGenerator.java
│   ├── PlayCount.java
│   ├── RacingGame.java
│   └── RandomNumberGenerator.java
├── util
└── view
    ├── InputView.java
    └── OutputView.java
```
