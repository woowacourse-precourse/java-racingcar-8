# java-racingcar-precourse
자동차 경주 게임 미션 저장소입니다.

## 책임 분리 및 관리
본 프로젝트는 MVC(Model-View-Controller) 패턴과 유틸리티 패키지를 기반으로 객체의 책임을 분리하여 구현했습니다.
- **Controller**
    - `RacingController`: 사용자의 입력을 View로부터 받아 유효성을 검증(Validator 위임)하고, Domain 객체에 처리를 위임하며, 그 결과를 다시 View로 전달하는 전체 게임 흐름을 제어합니다. 도메인에서 발생할 수 있는 `IllegalArgumentException`은 유효성 검사 단계에서 처리됩니다.
- **Domain (Model)**
    - `Car`: 자동차의 이름(`driverName`)과 현재 위치(`position`)를 관리합니다. 이동(`moveForward`) 및 이동 시도(`attemptToMove`) 책임을 가집니다.
    - `Cars`: `List<Car>`를 관리하는 일급 컬렉션입니다. 모든 자동차를 이동시키거나(`moveAll`), 우승자를 찾는(`findWinnerNames`) 책임을 가집니다.
    - `MoveStrategy`: 자동차의 이동 전략을 정의하는 인터페이스입니다.
    - `Drive`: `MoveStrategy`의 구현체로, 랜덤 값이 4 이상일 경우 전진하는 전략을 수행합니다.
- **Util (유틸리티 및 검증)**
    - `CarDriverNameValidator`: 자동차 이름 입력 문자열의 유효성(null, 빈 문자열, 쉼표 포함 여부, 개별 이름 길이 5자 이하)을 검증하는 책임을 가집니다.
    - `TryCountValidator`: 시도 횟수 입력 문자열의 유효성(숫자 변환 가능 여부, 0보다 큰 양수 여부)을 검증하는 책임을 가집니다.
    - `RandomValueGenerator`: 0부터 9 사이의 랜덤 숫자를 생성하는 책임을 가집니다.
    - `Error`: 애플리케이션에서 사용되는 `IllegalArgumentException` 메시지를 관리하는 Enum입니다.
- **View**
    - `InputView`: `missionutils.Console.readLine()`을 사용하여 사용자 입력(자동차 이름, 시도 횟수)을 받는 책임을 가집니다.
    - `OutputView`: "경주할 자동차...", "시도할 횟수..."와 같은 안내 메시지, "실행 결과" 헤더, 라운드별 진행 상황(`이름 : ---`), "최종 우승자 : " 형식의 최종 결과, 또는 예외 메시지를 출력하는 책임을 가집니다.

## 기능 목록
### 1. 도메인 (게임 로직)
- **Car**:
    - 자동차는 이름과 현재 위치를 가진다.
    - `attemptToMove`: 주어진 `MoveStrategy`에 따라 이동을 시도한다.
    - `moveForward`: 위치를 1 증가시킨다.
    - 이름과 위치 정보를 반환하는 getter 메서드를 제공한다.
- **Cars**:
    - `Car` 객체 리스트를 일급 컬렉션으로 관리한다.
    - `moveAll`: 모든 `Car` 객체에 대해 이동을 시도한다.
    - `findWinnerNames`: 현재 `Car`들의 위치를 비교하여 가장 멀리 간 자동차(들)의 이름 리스트를 반환한다.
    - `getCars`: 관리 중인 `Car` 리스트를 불변(unmodifiable) 상태로 반환한다.
- **MoveStrategy/Drive**:
    - `RandomValueGenerator`를 사용하여 0~9 사이의 값을 생성한다.
    - 생성된 값이 4 이상이면 `Car`의 `moveForward`를 호출한다.

### 2. 유틸리티 (검증 및 보조 기능)
- **CarDriverNameValidator**:
    - 입력된 자동차 이름 문자열이 null이거나 비어있으면 예외를 발생시킨다.
    - 문자열을 쉼표(,) 기준으로 분리한다.
    - 분리된 이름 배열이 비어있으면 예외를 발생시킨다.
    - 각 이름에 대해 null, 공백, 길이 5자 초과 여부를 검사하여 예외를 발생시킨다.
    - 검증이 완료되면 분리된 이름 배열을 반환한다.
- **TryCountValidator**:
    - 입력된 시도 횟수 문자열이 숫자로 변환 불가능하면 예외를 발생시킨다.
    - 변환된 숫자가 0 이하이면 예외를 발생시킨다.
    - 검증이 완료되면 `int` 타입의 시도 횟수를 반환한다.
- **RandomValueGenerator**:
    - `Randoms.pickNumberInRange(0, 9)`를 호출하여 값을 반환한다.
- **Error**:
    - 각 예외 상황에 맞는 메시지를 정의하고, `IllegalArgumentException`을 발생시키는 메서드를 제공한다.

### 3. 뷰 (입출력)
- **InputView**:
    - "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)" 메시지를 출력하고 사용자 입력을 받는다.
    - "시도할 횟수는 몇 회인가요?" 메시지를 출력하고 사용자 입력을 받는다.
- **OutputView**:
    - "실행 결과" 헤더를 출력한다.
    - 라운드별 결과를 `이름 : ---` 형식으로 출력한다. 각 라운드 후 빈 줄을 출력한다.
    - 최종 우승자(들)를 "최종 우승자 : 이름1, 이름2" 형식으로 출력한다.

### 4. 컨트롤러 (흐름 제어)
- `Application.main()`에서 `RacingController`를 생성하고 `run()` 메서드를 호출하여 게임을 시작한다.
- `InputView`를 통해 자동차 이름과 시도 횟수를 입력받는다.
- `CarDriverNameValidator`와 `TryCountValidator`를 사용하여 입력값의 유효성을 검증한다.
- 검증된 이름으로 `Car` 객체 리스트를 생성하고, `Cars` 일급 컬렉션 객체를 생성한다.
- `OutputView`를 통해 "실행 결과" 헤더를 출력한다.
- 시도 횟수만큼 반복하며 다음을 수행한다:
    - `Cars.moveAll()`을 호출하여 모든 자동차를 이동시킨다 (이때 `Drive` 전략 사용).
    - `OutputView.printRoundResult()`를 호출하여 현재 라운드 결과를 출력한다.
- 반복 종료 후 `Cars.findWinnerNames()`를 호출하여 우승자 이름 리스트를 얻는다.
- `OutputView.printWinners()`를 호출하여 최종 우승자를 출력한다.

## 테스트 항목
- **CarDriverNameValidatorTest** (유틸리티 테스트)
    - 유효한 이름 입력 시 예외가 발생하지 않는지 테스트
    - 이름 길이 5자 초과 시 `IllegalArgumentException` 발생하는지 테스트
    - 이름 중간에 빈 값 또는 공백 포함 시 `IllegalArgumentException` 발생하는지 테스트
    - 입력이 빈 문자열일 때 `IllegalArgumentException` 발생하는지 테스트
    - 입력이 null일 때 `IllegalArgumentException` 발생하는지 테스트
- **TryCountValidatorTest** (유틸리티 테스트)
    - 유효한 숫자(1 이상) 입력 시 예외가 발생하지 않고 해당 숫자를 반환하는지 테스트
    - 숫자 외 문자 입력 시 `IllegalArgumentException` 발생하는지 테스트
    - 0 이하 숫자 입력 시 `IllegalArgumentException` 발생하는지 테스트
    - 입력이 null일 때 `IllegalArgumentException` 발생하는지 테스트
- **CarsTest** (도메인 테스트)
    - 단독 우승자 발생 시 해당 이름만 반환하는지 테스트
    - 공동 우승자 발생 시 모든 우승자 이름을 반환하는지 테스트
    - 모든 차가 전진하지 않았을 경우 모든 차 이름을 반환하는지 테스트
    - 자동차가 1대일 경우 해당 자동차 이름을 반환하는지 테스트
    - 자동차가 0대일 경우 빈 리스트를 반환하는지 테스트
- **ApplicationTest** (기능 테스트)
    - 제공된 테스트 라이브러리(`NsTest`)를 활용하여 전체 입출력 흐름을 테스트
    - `assertRandomNumberInRangeTest`를 사용하여 특정 랜덤 값에 따른 이동 및 우승자 출력이 정상적인지 테스트
    - `assertSimpleTest`와 `assertThatThrownBy`를 사용하여 잘못된 이름 입력 시 `IllegalArgumentException`이 발생하는지 테스트
