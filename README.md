# java-racingcar-precourse

## 구현 목표
- 사용자 입력값을 검증하고, 올바른 자동차 이름과 시도 횟수를 입력받는다.
- 이후 단계에서 검증된 입력값으로 자동차 경주를 진행할 예정이다.

## 현재 프로젝트 구조
```
src
├─ main
│  └─ java
│     └─ racingcar
│        ├─ Application.java           // 프로그램 실행 진입점
│        ├─ StringRacingCar.java       // 입력 검증 통합 클래스
│        ├─ ValidateNames.java         // 자동차 이름 입력 검증
│        ├─ ValidateTryCount.java      // 시도 횟수 입력 검증
│        ├─ Car.java                   // 자동차 1대의 상태(이름, 위치) 관리
│        ├─ Cars.java                  // 자동차 여러 대의 집합 및 이동 관리
│        └─ RacePrinter.java           // 실행 결과 출력(View 역할)
└─ test
   └─ java
      └─ racingcar
         └─ ApplicationTest.java       // 테스트 클래스
```

## 1. 입력값 검증 로직
### 자동차 이름 입력 검증 (ValidateNames)
    - 입력이 null이거나 공백만 있을 경우 예외 처리
    - 쉼표(,) 기준으로 이름을 구분
    - 각 이름은 5자 이하만 허용
    - 중복 이름 존재 시 예외 처리
    - 끝 쉼표(a,b,) 혹은 연속 쉼표(a,,b) 입력 시 예외 처리
    - 검증 완료 시 List<String> 형태로 반환

예시:
| 입력             | 결과                      | 비고      |
| ---------------- | ------------------------- | --------- |
| `pobi,woni,jun`  | `["pobi", "woni", "jun"]` | 정상      |
| `pobi,woni,`     | 예외                      | 끝 쉼표   |
| `pobi,woni,woni` | 예외                      | 중복      |
| `"   "`          | 예외                      | 공백 입력 |
| `null`           | 예외                      | 입력 없음 |
---
### 시도 횟수 입력 검증 (ValidateTryCount)
    - 입력이 null인 경우 예외 처리
    - 공백만 입력된 경우 예외 처리
    - 숫자가 아닌 경우 ("five", "abc") 예외 처리
    - 1 이상 정수만 허용 (0 이하 예외 처리)
    - 검증 완료 시 int로 반환

예시: 
| 입력    | 결과 | 비고        |
| ------- | ---- | ----------- |
| `"5"`   | `5`  | 정상        |
| `"0"`   | 예외 | 1 이상 필요 |
| `"-3"`  | 예외 | 음수 불가   |
| `"abc"` | 예외 | 숫자 아님   |

## 2. 자동차 객체 생성(Car, Cars)
### Car 클래스
- 자동차 한 대의 이름(name)과 위치(position)을 저장한다.
- moveIf(int number): 0~9 사이의 랜덤 숫자를 입력받아, 값이 4 이상이면 한 칸 전진한다.
- getName() : 자동차 이름 반환
- getPosition() : 현재 위치 반환

### Cars 클래스
- List<Car> 형태로 여러 대의 자동차를 관리하는 클래스이다.
- List<Car> cars 자동차 리스트를 보관하는 필드
- Cars(List<String> names) 이름 목록을 받아 각 이름으로 Car 객체 생성
- raceOnce() 자동차 전체를 한 턴(라운드) 실행
- getCars()	현재 자동차 목록 반환

## 3. 출력 관리(RacePrinter)
- car.getPosition 값만큼 "-"을 반복해서 출력한다.

## 4. 경주 실행 및 우승자 판별 (StringRacingCar, Application)

### StringRacingCar 클래스
- 검증된 입력값을 받아 실제 자동차 경주를 실행한다.
- 내부적으로 ValidateNames, ValidateTryCount를 호출해 입력값을 검증한다.
- 검증이 완료되면 Cars 객체를 생성해, 자동차 여러 대를 관리한다.
- tryCount 만큼 반복하며 각 턴(raceOnce())을 실행하고, RacePrinter를 통해 중간 결과를 출력한다.
- 모든 턴이 종료되면 Cars.getWinners()로 우승자를 계산해 반환한다.

### Application 클래스

- 프로그램의 진입점으로, 사용자 입력과 최종 출력만 담당한다.

- 입력값을 StringRacingCar로 전달해 검증 및 경주를 실행하고,
- 최종 반환된 우승자 목록을 RacePrinter로 출력한다.

## 5. 우승자 판별 로직 (Cars.getWinners)

- 모든 자동차의 최종 위치 중 가장 큰 값을 찾고,
그 위치에 도달한 자동차들을 공동 우승자로 선정한다.