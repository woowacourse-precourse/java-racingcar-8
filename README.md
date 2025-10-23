# java-racingcar-precourse
---

# Presentation Layer
- `InputView` : 사용자 입력에 관한 책임
- `OutputView(Implement, oneRoundFinishListener)` : 이벤트 리스너 구현 및 라운드 별 결과, 최종 결과 출력 책임

# Application Layer
- `GameMaster` : Presentation Layer 와 Domain Layer 간의 조율, 각 구성 요소를 생성
- `CarNameParser` : 자동차 이름 입력을 도메인에 맞는 형식으로 변환
- `RoundParser` : 라운드 수 입력이 도메인에 적합한지 기초적인 검증 및 변환

# Domain Layer
- `RacingGame` : 핵심 게임 로직을 실행 관리
- `RacingCars` : `Car` 객체들을 다루는 객체, 일급 컬렉션
- `RacingCar` : 자동차를 구현한 객체. 자동차 이름과 점수를 가짐

- `Interface, NumberGenerator`
    - `RandomNumberGenerator`
- `Interface, oneRoundFinishListener` : `OutputView` 가 구현
- `oneRoundFinishEvent` : 이벤트를 담을 객체
- `CarStatusDto` : 현재 자동차 상태 정보를 담는 DTO


# 절차적 정리
1. `Application` 에서 `main 메서드` 시작
2. `Application` 이 `GameMaster` 에게 `run() 메서드` 요청
3. `GameMaster` 는 `InputView` 에게 자동차 이름을 입력받도록 요청
    1. `InputView` 는 사용자에게 입력을 요청하는 메시지를 출력
    2. `InputView` 는 사용자의 입력을 받아 반환
4. `GameMaster` 가 `CarNameParser` 에게 자동차 이름 가공을 요청
    1. `CarNameParser` 가 자동차 이름에 공백이 없도록 수정
    2. `CarNameParser` 가 자동차 이름을 `,` 를 구분자로 사용해 분리 후 반환
5. `GameMaster` 가 `InputView` 에게 라운드 수를 입력받도록 요청
    1. `InputView` 는 사용자에게 입력을 요청하는 메시지를 출력
    2. `InputView` 는 사용자의 입력을 받아 반환
6. `GameMaster` 가 `RoundParser` 에게 라운드 수 검증 및 가공 요청
    1. `RoundParser` 가 라운드 수 에 관한 입력이 숫자가 맞는지 검증
    2. `RoundParser` 가 라운드 수가 0 이나 음수가 아닌지 검증
7. `GameMaster` 가 `RacingGame` 을 생성
    1. `RacingGame` 이 `RacingCars`, `RacingCar` 를 생성하면서 이름 규칙 검증
    2. `RacingGame` 이 진행해야할 라운드 수를 가짐
    3. `RacingGame` 이 `NumberGenerator(RandomNumberGenerator)` 를 가짐
8. `GameMaster` 가 `RacingGame` 에 `oneRoundFinishListener(OutputView)` 를 등록
9. `GameMaster` 가 `RacingGame` 에게 게임 시작을 요청
    1. `RacingGame` 은 라운드 수 만큼 게임 로직을 수행
        1. `RacingCars` 은 전달받은 `NumberGenerator` 를 통해 모든 `RacingCar` 를 움직이는 작업을 수행
        2. `RacingCar` 는 규칙에 따라 움직이거나 움직이지 않음
        3. 모든 차가 한번 씩 움직일 기회를 가지고나면 `OneRoundFinishEvent` 를 생성
        4. `이벤트 리스너(oneRoundFinishListener)` 에게 발행
            1. `이벤트 리스너(oneRoundFinishListener)` 는 한 라운드의 결과를 출력
    2. `RacingGame` 은 모든 라운드를 마치고 `CarStatusDto` 를 반환
10. `GameMaster` 는 `CarStatusDto` 를 `OutputView` 에 전달해 최종 결과를 출력