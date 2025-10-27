# java-racingcar-precourse

## 구현 기능 목록

- 입력
  - 자동차 이름은 ','를 기준으로 구분
  - 이름은 5자 이하만 가능
  - 경주 횟수 입력

- 경주
  - 0-9 사이의 무작위 값에서 4 이상일 경우만 전진
  - 각 라운드의 경주가 진행된다.
  - 최종 우승자가 1명 이상 존재할 수 있다.

- 출력
  - 각 라운드의 결과은 자동차 이름과 함께 제공한다.
  - 최종 우승자가 2명 이상이면 ", "를 이용하여 구분

## 추가 기능 요구사항

- 자동차 이름 사이의 공백은 가능하지만, 양 사이드의 공백은 제거된다. (ex. first car    ,    second car => carList[first car, second car])
- 이름을 구성하기 위해 a-z, Z-Z, ' '의 문자만 입력 가능하다.
- 자동차 이름을 입력받을 때 a-z, Z-Z, ' ', ',' 외의 문자가 존재할 경우 입력 오류로 간주한다.
- 자동차 이름은 중복이 불가하다.
- 시도할 횟수는 양의 정수만 입력 가능하다.

## 프로젝트 구조

- racingcar
  - Application.java
  - controller
    - CarRaceRunner.java
    - dto
      - RaceResult.java
      - RoundSnapshot.java
      - Winner.java
  - io
    - InputHandler.java (입력을 받는 책임)
    - OutputHandler.java (출력하는 책임)
  - domain
    - entity
      - Cars.java (cars에 대한 상태 & 행위 포함)
      - Car.java (car에 대한 상태 & 행위 포함)
    - vo
      - Name.java (name에 대한 검증)
      - Position.java (position에 대한 검증)
      - AttemptCount.java (attemptCount에 대한 검증)
  - service
    - Race.java (attemptCount만큼의 경주 실행)
    - Referee.java (최종 우승자 판별)
  - policy
    - MoveStrategy.java (이동 전략 interface)
    - RandomMoveStrategy.java