# java-racingcar-precourse

## CheckList
> **기능 요구사항**

- **Model**
  - [x] docs: README.md에 기능 목록 정리 (현재 작업)
  - [x] feat: Car 도메인 모델 구현
    - [x] 자동차는 이름을 가진다.
    - [x] 자동차는 위치(position)를 가진다.
  - [x] feat: Car 전진 로직 구현
  - [x] feat: Cars 일급 컬렉션 구현
    - [x] runRound() 라운드를 실행한다.
    - [x] findWinners() 우승자를 판별한다.
- **View**
  - [x] feat: 경주할 자동차 이름 입력받는 기능 구현
  - [x] feat: 시도할 횟수 입력받는 기능 구현
  - [x] feat: 결과 출력 기능 구현
- **Controller**
  - [x] feat: GameController 구현
    - [x] 자동차 이름과 시도 횟수를 입력받는다.
    - [x] 입력값을 기반으로 Race 모델을 생성하고, 게임을 실행시킨다.
    - [x] 실행 결과 및 최종 우승자를 출력하도록 위임한다.
  - [x] feat: Application
    - [x] controller를 생성하고 게임을 시작(run)한다.
- **예외처리**
  - [x] feat: [Validation] 자동차 이름 예외 처리
  - [x] 이름이 5자를 초과하는 경우 IllegalArgumentException 발생
  - [x] 입력값이 숫자가 아니거나 1 미만의 숫자인 경우 IllegalArgumentException 발생

> **코드 체크리스트**
- **클린코드**
    - 한 메서드에 오직 한 단계의 들여쓰기만을 허용했는가?
    - else 예약어를 쓰지 않았는가?
    - 모든 원시값과 문자열을 포장했는가?
    - 콜렉션에 대해 일급 콜렉션을 적용했는가?
    - 3개 이상의 인스턴스 변수를 가진 클래스를 구현하지 않았는가?
    - getter/setter 없이 구현했는가? (`DTO`는 허용)
    - 메소드 인자 수를 제한 했는가? (3개 이하
    - 코드 한 줄에 점(.)을 하나만 허용했는가?
    - 메소드가 한가지 일만 담당하도록 구현했는가?
    - 클래스를 작게 유지하기 위해 노력했는가?
- **공통 피드백**
    - 오류를 찾을 때 출력 함수 대신 디버거를 사용한다
    - 이름을 통해 의도를 드러낸다
    - 클래스, 메서드 또는 변수의 이름을 축약하지 않는다
    - Java에서 제공하는 API를 적극 활용한다
    - 배열 대신 컬렉션을 사용한다
- **피어리뷰**
    - 사용한 Console API는 `close` 메소드로 정리한다.
    - 정적 팩터리 메서드 방법으로 네이밍을 활용해 의도를 명확히한다.
    - 타입명을 클래스나 매서드 명에 넣지 않는다.
    - 매직리터럴을 사용한다.
    - 부정조건문은 지양한다.
    - validation의 경우 `istype->bool`, `validationSomething->throw` 로 사용한다.
    - MVC 모델을 적용한다.

