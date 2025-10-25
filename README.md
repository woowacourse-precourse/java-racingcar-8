# 개요

초간단 자동차 경주 게임

---
# 기능 요구사항

## 입력 관리자

1. 자동차 이름 입력 기능
    - 자동차 이름은 쉼표(,)를 기준으로 구분

   입력 힌트 문구: `경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)`

   입력: `pobi,woni, jun`

2. 몇 번의 이동을 할 건지 입력하는 기능
    - 사용자는 몇 번의 이동을 할 것인지를 입력

   입력 힌트 문구: `시도할 횟수는 몇 회인가요?`

   입력: `5`


## 출력 관리자

1. 차수별 실행 결과
    - 전진하는 자동차를 출력할 때 자동차 이름을 같이 출력한다.

   `실행 결과
   pobi : -
   woni :
   jun : -`

2. 우승자 안내 문구
    - 우승자가 여러 명일 경우 쉼표(,)를 이용하여 구분한다.

   `최종 우승자 : pobi` or `최종 우승자 : pobi, jun`


## 경주 관리자 (CarRacingController)

1. 이동 횟수 관리 (TotalMoveCount)
2. 경주 참여자 관리 (Racers)
3. 경기현황 관리 (LeaderBoard)
4. 경주 시작 (start())

## 총 이동 횟수 관리자 (TotalMoveCount)

1. 이동 횟수 관리 (Integer)
    - 사용자가 잘못된 값을 입력할 경우 `IllegalArgumentException`을 발생시킨 후 애플리케이션은 종료

## 경주 참여자 관리자 (Racers)

1. 경주 참여자 관리 (List< Car >)
2. 참여자들에게 이동 시도 신호 알리기 (signalToMove())

## 경기 현황 관리 (LeaderBoard)

1. 현재 경기 현황 수집 기능 (getRaceStatus(...))
2. 경기 기록 출력 기능 (showRaceHistory())
3. 우승자 출력 기능 (showWinner(...))

## 우승자 관리자 (Winners)

1. 우승자 관리 (List< Car >)

## 자동차 관리자 (Car)

1. 자동차 이름 관리 (CarName)
2. 자동차 이동 전략 관리 (MoveStrategy)
3. 자동차 위치 관리 (Position)
4. 자동차 전진 (tryMove())
    - 주어진 횟수 동안 n대의 자동차는 전진 또는 멈출 수 있다.
    - 전진하는 조건은 0에서 9 사이에서 무작위 값을 구한 후 무작위 값이 4 이상일 경우이다.
    - 전진에 성공하면 Position을 1 더한다.

## 자동차 위치 관리자 (Position)

1. 위치 관리 (int)

2. 전진 (goForward())
   - Integer.MAX_VALUE 도달시 더이상 이동 불가

## 자동차 이름 관리자 (CarName)

1. 이름 관리 (String)
    - 각 자동차에 이름을 부여할 수 있다.
    - 이름은 5자 이하만 가능
    - 사용자가 잘못된 값을 입력할 경우 `IllegalArgumentException`을 발생시킨 후 애플리케이션은 종료

---
# 불명확한 요구사항 처리

## 입력 관리자

- 입력이 “”(공백)인 경우

  `IllegalArgumentException`을 발생시킨 후 애플리케이션은 종료

## 자동차 이름 관리자 (CarName)

- 자동차 이름이 ""(빈 문자열)인 경우

  `IllegalArgumentException`을 발생시킨 후 애플리케이션은 종료

- 자동차 이름이 Blank 인 경우

  `IllegalArgumentException`을 발생시킨 후 애플리케이션은 종료

- 자동차 이름 사이에 공백이 포함된 경우

    정상 입력 처리

- 자동차 이름 양 끝에 공백이 포함 된 경우

    양 끝을 trim 한 문자열을 이름으로 사용, 양 끝을 trim 한 후의 최대 글자를 5자로 제한

## 총 이동 횟수 관리자 (TotalMoveCount)

- 총 이동 횟수가 1보다 작은 경우

  `IllegalArgumentException`을 발생시킨 후 애플리케이션은 종료
    