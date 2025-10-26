# java-racingcar-precourse

## 📚 목표

초간단 자동차 경주 게임을 구현한다.

- 주어진 횟수 동안 n대의 자동차는 전진 또는 멈출 수 있다.
- 각 자동차에 이름을 부여할 수 있다. 전진하는 자동차를 출력할 때 자동차 이름을 같이 출력한다.
- 자동차 이름은 쉼표(,)를 기준으로 구분하며 이름은 5자 이하만 가능하다.
- 사용자는 몇 번의 이동을 할 것인지를 입력할 수 있어야 한다.
- 전진하는 조건은 0에서 9 사이에서 무작위 값을 구한 후 무작위 값이 4 이상일 경우이다.
- 자동차 경주 게임을 완료한 후 누가 우승했는지를 알려준다. 우승자는 한 명 이상일 수 있다.
    - 우승자가 여러 명일 경우 쉼표(,)를 이용하여 구분한다.
- 사용자가 잘못된 값을 입력할 경우`IllegalArgumentException`을 발생시킨 후 애플리케이션은 종료되어야 한다.
- `Randoms.pickNumberInRange(0, 9);` 사용해야함

---

| 구현 기능                                                     | 상태                                        |
|-----------------------------------------------------------|-------------------------------------------|
| **1. 사용자 입력 처리**                                          |                                           |
| - 자동차 이름 입력 화면 출력                                         | ☑                                         |
| - 시도 횟수 입력 화면 출력                                          | ☑                                         |
| - 이름 입력값 쉼표(,) 기준으로 분리 후 trim                             | ☑                                         |
| - 빈 이름 제거, 전부 빈 문자열일 경우 예외 발생 *(서비스에서 처리)*                | ☑                                         |
| - 시도 횟수 입력값이 숫자가 아니거나 0 이하일 경우 예외 발생                      | ☑                                         |
| **2. 이름 유효성 검사 (`CarName`)**                              |                                           |
| - 이름 길이 1~5자 검증                                           | ☑                                         |
| - 공백/빈 문자열 입력 시 `IllegalArgumentException` 발생             | ☑                                         |
| - 숫자/특수문자 허용(제한 없음)                                       | ☑                                         |
| **3. 참가자 관리 (`Participants`)**                            |                                           |
| - `List<Car>`을 일급 컬렉션으로 보유                                | ☑                                         |
| - 참가자 리스트가 비었을 경우 예외 발생                                   | ☑                                         |
| - `moveAll(policy)`로 전체 차량 이동                             | ☑                                         |
| - 우승자 판단: 최대 이동 거리 동률 모두 반환                               | ☑                                         |
| - 각 차량 상태 스냅샷(`List<CarStatus>`) 생성 가능                    | ☑                                         |
| **4. 자동차 동작 (`Car`)**                                     |                                           |
| - `CarName`과 이동 거리(`position`)로 구성                        | ☑                                         |
| - `run(MovePolicy)` 수행 시 `policy.movable(this)`가 true면 +1 | ☑ *(현재 `movable()`로 변경)*                  |
| - false면 정지                                               | ☑                                         |
| - 현재 상태를 `CarStatus(name, position)` 형태로 반환               | ☑                                         |
| **5. 이동 정책 (`MovePolicy`)**                               |                                           |
| - 인터페이스: `boolean movable(Car car)`                       | ☑ *(현재 `boolean movable()`로 변경)*          |
| - `RandomMovePolicy`: 0~9 난수 중 `>=4`면 이동                  | ☑                                         |
| - 테스트 시 더블(`AlwaysMoves`, `NeverMoves`)로 대체 가능            | ☑                                         |
| **6. 레이스 관리 (`Race`)**                                    |                                           |
| - `Participants`와 남은 라운드 수 보유                             | ☑                                         |
| - `Race.of(names, rounds)`로 초기화                           | ☑ *(시그니처 변경: `of(Participants, rounds)`)* |
| - `proceedOneRound(policy)`로 이동 후 라운드 차감                  | ☑                                         |
| - `hasNextRound()`로 진행 여부 판단                              | ☑                                         |
| - `getWinners()`로 우승자 이름 목록 반환                            | ☑                                         |
| - `getRaceStatus()`로 전체 스냅샷 반환                            | ☑                                         |
| **7. 서비스 계층 (`RacingService`)**                           |                                           |
| - `createRace(rawInput, rounds)` → 이름 파싱 + `Race` 생성      | ☑                                         |
| - `proceedOneRound(Race, policy)`로 1라운드 진행                | ☑                                         |
| - `hasNextRound(Race)`로 진행 가능 여부 확인                       | ☑                                         |
| - `getWinners(Race)`로 우승자 조회                              | ☑                                         |
| - `getCurrentRaceStatus(Race)`로 상태 조회                     | ☑                                         |
| **8. 입출력 처리 (`view`)**                                    |                                           |
| - `InputView`: 사용자 입력(이름/횟수) 수집                           | ☑                                         |
| - `OutputView`: 라운드별 결과/최종 우승자 출력                         | ☑                                         |
| - 여러 우승자는 쉼표로 구분 출력                                       | ☑                                         |
| **9. 유틸리티 (`util`)**                                      |                                           |
| - `NameParser`: 쉼표로 분리, trim, 빈 값 제거                      | ☑                                         |
| - `NumberParser`: 양의 정수 파싱 및 유효성 검증                       | ☑                                         |
| - `ValidatorUtil`: 문자열 null/빈 검증(선택)                      | ☑ *(도메인 객체 내부 검증으로 대체)*                   |
| **10. 예외 처리 (`exception`)**                               |                                           |
| - 잘못된 입력 시 `IllegalArgumentException` 발생                  | ☑                                         |
| - 이름 중복 입력 시 `IllegalArgumentException` 발생                | ☑                                         |
| - 예외 메시지 출력 후 프로그램 종료                                     | ☑                                         |
| - `ErrorMessage` 상수 클래스 사용                                | ☑                                         |
| **11. 출력 형식 검증**                                          |                                           |
| - 각 라운드마다 차 이름 + `-` 반복 출력                                | ☑                                         |
| - 한 라운드 출력 후 빈 줄 삽입                                       | ☑                                         |
| - 최종 우승자: `"최종 우승자 : pobi, jun"` 형식                       | ☑                                         |
| **12. 테스트 (TDD)**                                         |                                           |
| - `Car`, `CarName`, `Participants`, `Race` 단위 테스트         | ☑                                         |
| - `RacingService` 오케스트레이션 테스트                             | ☑                                         |
| - NumberParser 숫자 파싱/검증 테스트                               | ☑                                         |

