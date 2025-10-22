# java-racingcar-precourse

## 클래스들 나누기

## 클래스들 나누기

- **입력 객체 (**`InputSplitter`**) :**
    - 사용자가 입력한 자동차 이름을 쉼표(`,`) 로 분리하여 `List<String>` 형태로 저장한다.
    - split 을 활용해 , 로 분리하고 공백을 제거를 해야한다.
- 검증객체 (`InputValidator`**):**
    - 문자열의 길이가 5 이상이거나 비어있으면 예외 발생
    - 이름이 중복됐으면 예외 발생
- **자동차 객체 (`Car`):**
    - `String name` (자동차 이름)과 `int forwardCount` (전진 횟수)를 멤버 변수로 갖는다.
    - `run(int number)` 메서드를 갖는다.  **값이 4 이상일 경우** `forwardCount`를 1 증가시킨다.
    - `getName` `getForwardCount` : getter 메서드
- **출력물 포메터 객체 (**`ResultFormatter`**):**
    - **실행 결과 반환:** 각 자동차의 현재 상태를 `자동차이름 : ---` 형식으로 반환한다. (하이픈 의 개수는 `forwardCount`와 일치)
    - **최종 우승자 선정:** 모든 경주가 끝난 후, `forwardCount`가 가장 높은 자동차를 찾아 "최종 우승자"로 반환한다. (공동 우승 가능)

## **실행 흐름**

1. **입력 (**InputSplitter**):**
    - 사용자로부터 경주할 자동차 이름 목록을 입력받는다.
    - 입력받은 문자열을 `List<String>`으로 변환한다.
    - 사용자로부터 시도할 횟수 `n`을 입력받는다. (예: `5`) → 이건 클래스에 담지 않고 그냥 변수로 사용할 예정
2. **검증(**InputValidator**):**
    - 입력 객체에서 받은 이름들을 검증한다
3. **객체 생성 ():**
    - 입력받은 `List<String>`을 바탕으로 `List<Car>`를 생성한다.
    - 생성된 `List<Car>`를 `ResultFormatter`(출력 객체)에 전달한다.
4. **경주 시작 (Loop):**
    - 입력받은 횟수 `n`만큼 다음 과정을 반복한다. (`while (n-- > 0)`)
    - 실행 객체에서 랜덤값을 생성한다
    - `List<Car>`에 포함된 모든 `Car` 객체의 `run(int number)` 메서드를 각각 호출한다.
    - `ResultFormatter`의 '현재 상태 출력' 기능을 호출하여 각 라운드의 실행 결과를 반환한다.
5. **최종 결과 (Main):**
    - 반복문이 모두 종료된 후 `ResultFormatter`에서 받은 최종 우승자를 출력한다.

## **객체별 책임 (Responsibilities)**

### **1.** `InputSplitter`**(입력 객체)**

- **책임:** 사용자의 입력을 받아 파싱한다.
- **기능:**
    - `readCarNames()`: 자동차 이름 목록을 문자열로 입력받아 `List<String>`으로 반환한다.

### **2.** `InputValidator`**(검증 객체)**

- **책임:** 파싱한 문자열을 검증한다. 유효하지 않다면 예외를 발생시킨다.
- **기능:**
    - `validateDuplicates`: 입력값에 중복이 있는지 확인한다. (private 메서드)
    - `validateLength`: 이름 길이가 5 이상이거나 비어있으면 예외를 발생시킨다 (private 메서드)
    - `validateCarNames` : 위에 두 메서드들을 한번에 확인한다.
    - `convertToInt` : 사용자의 시도 횟수를 검증한다. 숫자가 아니거나, 1보다 작으면 예외발생

### **3. `Car` (자동차 객체)**

- **책임:** 자동차의 이름과 현재 전진 횟수(상태)를 관리하며, 스스로 전진할지 여부를 결정한다.
- **상태 (State):**
    - `String name` : 불변으로 작업한다.
    - `int forwardCount`
- **기능 (Behavior):**
    - `run(int number)`: 파라미터가  **4 이상**이면 `forwardCount`를 1 증가시킨다.
    - `getter`  : getter 메서드 (name, count)

### **4.** `ResultFormatter`**(출력물 포메터 객체)**

- **책임:** 자동차 경주의 현재 상태와 최종 결과를 형식에 맞게 리턴한다.
- **기능 (Behavior):**
    - `printCurrentState(Car)`: 자동차 객체를 받아서 이름과  `forwardCount`  만큼 ‘-’ 를 출력한다.
    - `finalWinnerNameReturn(List<Car>)`: `maxCountCar` 를 통해 제일 높은 값의 이름들을 각각 담아서 List<String> 을 return한다.
    - `maxCountCar` : 자동차 `forwardCount` 의 가장 큰 값을 리턴한다.
    - `getFinalWinner` : 최종 우승자를 return한다. 2명 이상일 경우 , 로 구분한다.