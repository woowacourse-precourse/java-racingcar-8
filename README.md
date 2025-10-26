# java-racingcar-precourse

패키지 구조
```
src/main/java/racingcar/
├── Application.java          // (main 메소드, RacingGameController.run()만 호출)
│
├── controller/
│   └── RacingGameController.java   // 지휘자 역할
│
├── model/
│   ├── Car.java              // (도메인 객체 move() 로직)
│   └── RacingGame.java       // (핵심 모델: List<Car> 관리)
│
├── util/
│   ├── InputValidator.java   // (입력값 검증)
│   └── StringParser.java     // (문자열 파싱)
│
└── view/
    ├── InputView.java        // 입력담당
    └── OutputView.java       // 출력담당
```
## 클래스들 나누기

### 1. `RacingGameController` (컨트롤러 객체)

- `InputView`와 `OutputView`를 생성자를 통해 주입받는다.
- `execute()`: 사용자 입력부터 검증, 게임 실행, 최종 결과 출력까지 전체적인 흐름을 제어한다.

### 2. `RacingGame` (비즈니스 로직 담당)

- `List<Car>`를 멤버 변수로 소유하며 핵심 비즈니스 로직을 담당한다.
- `runOneTurn()`: 게임을 1회 실행한다. `List<Car>`의 모든 `Car` 객체에 대해 랜덤 값을 생성하고, `Car.move()`를 호출한다.
- `finalWinnerNameReturn()`: 경주가 끝난 후, 가장 많이 전진한 자동차를 찾아 우승자 이름 `List<String>`로 반환한다. (공동 우승 가능)

### 3. `Car` (도메인 객체)

- `String name` (자동차 이름)과 `int forwardCount` (전진 횟수)를 상태로 갖는 도메인 객체이다.
- `move(int number)`: 입력받은 숫자가 4 이상일 경우 `forwardCount`를 1 증가시킨다.

### 4. `InputView`

- 사용자의 콘솔 입력을 담당한다.
- `inputCarName()`: 자동차 이름 입력을 받는다.
- `inputTryCount()`: 시도할 횟수 입력을 받는다.

### 5. `OutputView`

- 게임 과정 및 결과의 콘솔 출력을 담당한다.
- `printRaceStatus()`: 각 턴의 실행 결과를 `이름 : ---` 형식으로 출력한다.
- `printFinalWinners()`: 최종 우승자 목록을 양식에 맞게 출력한다.

### 6. `StringParser`

- `parseCarNames()`: 입력받은 이름 문자열을 `,` 기준으로 나누어 `List<String>`으로 반환한다.

### 7. `InputValidator`

- `validateCarNames()`: 자동차 이름의 길이가 5자를 초과하거나 중복된 이름이 있을 경우 `IllegalArgumentException`을 발생시킨다.
- `convertToInt()`: 시도 횟수가 숫자가 아니거나 1 미만의 값일 경우 `IllegalArgumentException`을 발생시킨다.