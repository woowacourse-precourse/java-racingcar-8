# java-racingcar-precourse: 자동차 경주

## 기능 구현

Factory Method 패턴 2단계를 적용하여 객체지향적 설계를 목표로 한다.

- [x] CarRaceInputEntered: '자동차 경주' 게임의 입력 DTO 정의
- [x] CarRaceInputView: 사용자 입력 처리
- [x] CarRaceOutputView: 화면(console) 출력 처리
- [x] CarRaceError: '자동차 경주' 게임의 에러 메시지 정의
- [x] Games: 게임의 표준을 정의 (모든 게임은 이 클래스를 상속 받아서 구현해야한다.)
- [x] GameServer: 게임 서버의 표준을 정의 (각 회사의 게임 서버는 이 클래스를 상속 받아서 구현해야한다.)
  - [x] chooseGame(실행할 게임) 함수를 정의 (자식 클래스에서 구현 필요)
  - [x] execute(실행할 게임) 함수를 정의
- [x] CarRaceInputParsing
  - [x] 문자열을 Parsing할 구분자 상수 정의 (,)
  - [x] 초기 점수 상수 정의 ("", 빈 문자열)
  - [x] 자동차 이름의 길이를 검사하는 상수 정의 (5)
  - [x] 자동차 이름의 길이가 5자를 초과하는지 검사하는 불리언 함수
  - [x] 입력 문자열이 Parsing에 사용할 구분자(,)를 갖고 있는지 검사하는 불리언 함수
  - [x] 원본 자동차 이름 문자열을 게임 포맷에 맞게 전처리하는 함수
- [x] WoowaCarRace
  - [x] 무작위 값의 범위에 대한 시작 값 상수 정의 (0)
  - [x] 무작위 값의 범위에 대한 종료 값 상수 정의 (9)
  - [x] 게임 시작 인덱스 정의 (1)
  - [x] 전진 조건 상수 정의 (4)
  - [x] 전진 시 획득할 1점 상수 정의 ("-")
  - [x] 자동차 이름 구분자 정의 (", ")
  - [x] 무작위 값이 자동차의 전진 조건을 만족시키는지 검사하는 불리언 함수
  - [x] 적어도 하나 이상의 자동차가 존재하는지 검사하는 불리언 함수
  - [x] 무작위 값을 통한 자동차의 한 번의 행동을 정의하는 함수
  - [x] 주어진 횟수 동안 전진 또는 멈춤을 반복하는 함수
  - [x] 우승자 명단을 집계하는 함수
  - [x] RunGame 오버라이딩을 통한 전체 게임 동작을 정의
- [x] WoowaGameServer
  - [x] 'CarRace' 게임을 정의하고 chooseGame을 오버라이딩한다.
- [x] Application
  - [x] Woowa(우아한형제들 회사의) 게임 서버 객체 초기화
  - [x] 게임 실행 (gameServer.execute(자동차 경주))
- [ ] ApplicationTest
  - [x] 빈 문자열이 입력된 경우, "IllegalArgumentException" 발생
  - [x] 쉼표가 포함된 빈 문자열인 경우 (즉, 입력된 자동차 이름이 없는 경우), "IllegalArgumentException" 발생
  - [ ] 숫자형의 자동차 이름이 입력된 경우, 정상 동작한다.
  - [ ] 쉼표가 포함되지 않은 문자열인 경우, "IllegalArgumentException" 발생
  - [ ] 쉼표 뿐만 아니라 다른 특수문자가 포함된 문자열인 경우, 자동차 이름으로 간주되어서 정상 동작한다.