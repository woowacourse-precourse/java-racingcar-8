# 기능구현

## 구조 분리

- MVC(Model-View-Controller) 패턴 사용
- `controller`, `domain`, `view` 파일 생성

## 구현할 기능 목록

1. **입력 기능 (View)**

- [x] 완료 여부
- "경주할 자동차 이름을 입력하세요..." 문구 출력
- 쉼표(,)로 구분된 자동차 이름 입력받기
- "시도할 횟수는 몇 회인가요?" 문구 출력
- 시도할 횟수(숫자) 입력받기

  1-1. **예외처리**
    - 자동차 이름이 5자를 초과할 경우 `IllegalArgumentException` 발생
    - 시도할 횟수가 숫자가 아닐 경우 `IllegalArgumentException` 발생
    - 그 외 사용자의 잘못된 입력값에 대해 `IllegalArgumentException` 발생 후 애플리케이션 종료

2. **핵심 로직 (Domain)**

- [x] 완료 여부
- 입력받은 이름으로 Car 객체 목록 생성
- [Car는 이름(name)과 위치(position)를 가짐
- 0에서 9 사이의 무작위 값 생성
- 무작위 값이 4 이상일 경우 자동차 전진(position 1 증가)
- 무작위 값이 3 이하일 경우 자동차 멈춤
- 모든 경주가 끝난 후, 가장 많이 전진한 자동차(들)을 우승자로 선정
- 공동 우승자 처리 기능

3. **출력 기능 (View)**

- [x] 완료 여부
- "실행 결과" 문구 출력
- 각 라운드(차수)별 실행 결과 출력 (예: pobi : --)
- 최종 우승자(들) 출력 (예: 최종 우승자 : pobi 또는 최종 우승자 : pobi, jun)

4. **전체 흐름 제어 (Controller)**

- [x] 완료 여부
- `Application`의 `main` 메서드에서 `GameController`를 실행
- 입력 -> (라운드 반복) -> 최종 결과 출력의 흐름을 제어

5. **의도적 리팩토링**

- [x] 완료 여부
- "원시값 포장" 및 "getter/setter 미사용" 규칙을 적용하여 도메인 로직을 캡슐화했습니다.
- 이 과정에서 다음과 같은 클래스/패키지가 추가되거나 변경되었습니다.

## **의도적 리팩토링으로 인한 파일 및 기능**

1. **추가된 클래스 역할**

* **`racingcar.domain.Name`** [cite: Name.java]
    * String 타입의 자동차 이름을 포장(Wrapping)하는 일급 컬렉션입니다.
    * 생성자에서 이름의 유효성 검사(5자 이하, 공백 여부)를 직접 책임집니다.
    * equals와 hashCode를 오버라이드하여 Set을 이용한 중복 검사가 가능하도록 합니다.

* **`racingcar.domain.Position`** [cite: Position.java]
    * `int` 타입의 자동차 위치를 포장하는 일급 컬렉션입니다.
    * `move()`: 1만큼 증가한 *새로운* `Position` 객체를 반환하여 불변성을 지킵니다.
    * `getGreater(Position other)`: `getter` 대신, 두 위치를 비교하여 더 큰 위치 객체를 반환하는 행위를 제공합니다.
    * `isSameAs(Position other)`: 두 위치가 같은지 비교하는 행위를 제공합니다.

* **`racingcar.dto.CarDto`** [cite: CarDto.java]
    * `domain` 계층의 `Car` 객체를 `view` 계층으로 안전하게 전달하기 위한 DTO(Data Transfer Object)입니다.
    * `getter`를 노출하는 대신, `record`를 사용하여 불변의 데이터 묶음을 전달합니다.

5-2. 변경된 클래스

* Car.java [cite: Car.java]: String name, int position 대신 Name name, Position position을 갖도록 변경되었습니다. getter가 제거되고,
  Position 객체에 일을 위임(Tell, Don't Ask)합니다.
* Cars.java [cite: Cars.java]: List<Car>를 관리하며 List<CarDto>를 반환하는 getCarSnapshots() 메서드를 제공합니다.
* OutputView.java [cite: OutputView.java]: List<Car> 대신 List<CarDto>를 받아 화면을 출력합니다.
