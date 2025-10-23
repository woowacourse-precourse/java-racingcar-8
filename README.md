# java-racingcar-precourse
---

# 도메인 모델링, Domain

## 요구사항 분석 및 이해
- 자동차 경주 프로그램은 무작위 숫자를 이용해 자동차를 많이 전진 시킨 사람이 승리하는 게임이다
- `자동차`는 `n대` 까지 설정할 수 있다
    - *`자동차` 0 대는 허용하지 않는다*
- `자동차`에는 `이름`을 부여할 수 있다
    - 자동차 이름을 입력 받을 때 , 로 구분하여 입력 받는다
    - 자동차 이름은 5자 이하만 가능하다
    - *`자동차` 이름은 중복을 허용하지 않는다*
    - *자동차 이름은 공백을 허용하지 않는다, `trim()`*
        - 자동차 이름 `a    `, `a  ` 중복 취급
    - *공백인 `자동차` 이름은 허용하지 않는다*
- `라운드` 수 를 정할 수 있다
    - *`라운드` 는 숫자 입력(문자열) 만 허용한다. `한번`, `두번` 금지*
    - *0 `라운드` 는 허용하지 않는다*
    - *음수 `라운드` 는 허용하지 않는다*
- `자동차` 는 `무작위 값` 에 의해 `전진` 하거나 `정지` 해 있을 수 있다
    - `무작위 값` 은 0에서 9까지의 정수 중 하나이다
- `자동차` 는 `무작위 값` 이 `4 이상` 일 경우 `전진` 한다
- `라운드` 가 모두 종료되고 `최종 우승자`를 출력 한다
    - `동점` 의 경우 `공동 우승` 으로 취급한다
- 사용자가 잘못된 값을 입력할 경우 `IllegalArgumentException` 을 발생시킨 후 종료한다


## 핵심 개념 식별
- `RacingGame` : 레이싱 게임 로직의 전체 상태 관리
- `RacingCars` : 자동차들을 관리하는 객체
    - `RacingCar` : 각각의 자동차들
- `NumberGenerator` : 숫자 생성기 인터페이스
    - `RandomNumberGenerator` : 무작위 숫자 생성 규칙에 대한 구현


## 관계와 상호작용 정의, 연결 고리 찾기

## 속성 및 행위 구체화
### `RacingGame`
- 책임
    - 도메인 로직을 진행시키는 책임
- 속성
  `NumberGenerator`
- 행위
    - `1 라운드를 진행하기`
    - `현재 상태(각 라운드 결과)를 반환하기`
    - `우승자를 반환하기`
### `RacingCars`
- 책임
    - `RacingCar` 들을 관리하고 협력하는 책임
- 속성
    - `List<RacingCar>`
- 행위
    - `무작위 숫자를 생성해 모든 자동차를 움직이기`
    - `우승자 목록 반환하기`
### `RacingCar`
- 책임
    - 게임을 진행할 자동차 구현
- 속성
    - `name`, `score`
- 행위
    - `int를 받아 규칙에 따라 점수값을 +1 하기`
    - `자신의 스코어 반환하기`
### `NumberGenerator, interface`
- 책임
    - 숫자를 생성해 반환하기
- 행위
    - `숫자 생성하기`
#### `RandomNumberGenerator, impli`
- 책임
    - 무작위 숫자를 생성해 반환하기
- 속성
- 행위
    - `0 이상 9 이하의 정수값 무작위 생성 후 반환`



# 애플리케이션 계층, Application
## `GameMaster`
- 책임
    - 표현 계층과 도메인 계층을 중개한다
- 속성
- 행위
    - `InputView, OutputView 와 협력하여 IO를 진행한다`
    - `InputParser 와 협력해 사용자 입력을 가공한다`

## `InputParser`
- 책임
    - 표현 계층을 통해 받은 사용자 입력을 애플리케이션 계층에 맞게 가공한다
- 속성
- 행위
    - `사용자가 입력한 이름 값을 , 를 구분자로 분리한다`
    - `사용자가 입력한 값이 정상적인 값인지 검증한다`
        - `자동차 이름이 공백인지 체크한다`
        - `자동차 이름에 빈공간이 있으면 지운다`


# 표현 계층, Presentation

## `InputView`
- 책임
    - 사용자로부터 입력 받는다
- 속성
- 행위

## `OutputView`
- 책임
    - 데이터를 화면에 출력한다
- 속성
- 행위


# 절차적 정리
1. `Application` 프로그램 진입점
2. GameMaster 가 InputView 에 자동차 이름을  입력 받도록 요청
    1. InputView 는 사용자에게 입력을 요청하는 메시지를 출력
    2. InputView 는 사용자의 입력을 받아 반환
3. GameMaster 가 InputValidator 가 자동차 이름을 검증, 가공 하도록 요청
    1. InputValidator 가 자동차 이름을 ',' 를 구분자로 분리
    2. InputValidator 가 자동차 이름에 빈 공간이 없도록 수정 후 반환
4. GameMaster 가 InputView 에 라운드 수를 입력 받도록 요청
    1. InputView 는 사용자에게 입력을 요청하는 메시지를 출력
    2. InputView 는 사용자의 입력을 받아 반환
5. GameMaster 가 InputValidator 가 라운드 수를 검증하도록 요청
    1.  InputValidator 가 문자열이 숫자가 맞는지 검증
    2. InputValidator 가 숫자가 0이거나 음수가 아닌지 검증

6. GameMaster 가 RacingGame 을 생성 (자동차 이름, 라운드 수, 숫자 생성기)
    1. RacingGame 은 RacingCar 와 RacingCars 를 생성
    2. RacingCar 가 이름 값을 검증, 생성 혹은 예외 처리
7. GameMaster 가 OutputView 에게 안내 메세지 출력 요청
8. GameMaster 가 RacingGame 에 라운드 요청
    1. RacingGame 은 RacingCars 에게 한 라운드(모든 자동차를 한번 씩 move 호출) 진행을 요청
    2. RacingCars 는 NumberGenerator 로 무작위 숫자를 생성해 RacingCar 에 전달해 움직임
    3.



# 입출력 요구사항
- `InputHandler` : 어떻게 입력 받을 것인가? 콘솔 리드라인? 파일 리드? httprequest?


# 프로그래밍 요구사항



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