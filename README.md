# java-racingcar-precourse

우아한테크코스 프리코스 2주차 과제 “자동차 경주” 요구사항 정리 문서입니다.  
자동차들의 랜덤한 이동을 통한 경주 시뮬레이션을 구현합니다.

---

## 프로그램 개요

- 입력:
    - 경주할 자동차 이름이 주어지고, 쉼포(,) 기준으로 구분한다
    -    시도할 횟수를 입력 받는다.
- 처리:
    - 차수별 실행 결과
    - 우승자 안내 문구
- 출력:
    - 차수별 실행 결과 :
      ~~~
      pobi : --
      woni : ----
      jun : ---
      ~~~
    - 우승자 안내 문구 :
      ~~~
      최종 우승자 : pobi, jun
      ~~~
- 예외: 잘못된 입력 시 `IllegalArgumentException` 발생 후 애플리케이션 종료

---

## 기능 세부 요구 사항

1. 주어진 횟수 동안 n대의 자동차는 전진 또는 멈출 수 있다.
2. 각 자동차에 이름을 부여할 수 있다. 전진하는 자동차를 출력할 때 자동차 이름을 같이 출력한다.
3. 자동차 이름은 쉼표(,)를 기준으로 구분하며 이름은 5자 이하만 가능하다.
4. 사용자는 몇 번의 이동을 할 것인지를 입력할 수 있어야 한다.
5. 전진하는 조건은 0에서 9 사이에서 무작위 값을 구한 후 무작위 값이 4 이상일 경우이다.
6. 자동차 경주 게임을 완료한 후 누가 우승했는지를 알려준다. 우승자는 한 명 이상일 수 있다.
7. 우승자가 여러 명일 경우 쉼표(,)를 이용하여 구분한다.
8. 사용자가 잘못된 값을 입력할 경우 IllegalArgumentException을 발생시킨 후 애플리케이션은 종료되어야 한다.

---

## 구현할 기능 목록 (Commit 단위)

### A. 입력 처리

- [ ] A1. 프롬프트 출력 후 콘솔에서 한 줄 입력을 받는다. (프롬프트: `경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)`)
- [ ] A2. 입력 받은 이름들의 길이가 5자 이하인지 검증한다. (예외 : IllegalArgumentException, msg : 자동차의 이름은 5자 이하만 가능합니다.)
- [ ] A3. 프롬프트 출력 후 콘솔에서 한 줄 입력을 받는다. (프롬프트: `시도할 횟수는 몇 회인가요?`)
- [ ] A4. 입력 받은 횟수가 0보다 큰 정수인지 검증한다. (예외 : IllegalArgumentException, msg : 시도할 횟수는 0보다 큰 정수만 가능합니다.)
-
### B. 경주 시뮬레이션

- [ ] B1. 무작위 값을 생성한다.
- [ ] B2. 각 자동차 별 무작위 값을 기존 배열에 업데이트 한다.
- [ ] B3. B1 ~ B2 과정을 입력 받은 시도 횟수 만큼 반복한다.

### C. 우승자 검출

- [ ] C1. 최종 우승자의 이름이 담긴 배열을 생성한다.

### D. 출력

- [ ] D1. 차수 별 실행 결과를 출력하는 기능을 구현한다.
- [ ] D2. 최종 우승자의 배열을 출력하는 기능을 구현한다.

---

## 개발 진행 방식

- **TDD(테스트 주도 개발)** 방식으로 기능별 테스트 작성 -> 구현 -> 리팩토링 단계를 반복했습니다.
- **기능 단위 커밋 원칙**
    - 기능 목록의 각 항목을 최소 단위로 커밋
    - 커밋 메시지는 AngularJS 컨벤션(`feat:`, `test:`, `refactor:`)을 사용
- PR에는 기능별 구현 내용과 고민한 포인트를 정리하여 기록했습니다.

---

## 예외 처리 정책

| 구분                        | 상황 (입력 예시)                         | 예외 타입                      | 메시지 예시                                   |
|---------------------------|------------------------------------| -------------------------- | ---------------------------------------- |
| **자동차 이름 길이 초과**          | 이름 : `"aaaaaa,bbbbbb,ccc,ddddd"`   | `IllegalArgumentException` | `자동차의 이름은 5자 이하만 가능합니다.`                 |
| **자동차 이름에 허용되지 않은 문자 포함** | 이름 : `"po@bi,woni"`, `"car#,준"`    | `IllegalArgumentException` | `자동차 이름은 한글, 영어, 숫자, 쉼표(,)만 사용할 수 있습니다.` |
| **자동차 이름이 비어 있는 경우**      | 이름 : `"pobi,,jun"`, `"pobi,woni,"` | `IllegalArgumentException` | `공백이 포함되었습니다.`                           |
| **입력값 전체가 공백이거나 비어 있음**   | 이름 : `""` , `"   "`                | `IllegalArgumentException` | `공백이 포함되었습니다.`          |
| **자동차 이름 중복**             | 이름 : `"pobi,pobi,woni"`            | `IllegalArgumentException` | `자동차의 이름은 중복될 수 없습니다.`                   |
| **시도 횟수가 0 이하**           | 시도 횟수 : `"0"`, `"-5"`              | `IllegalArgumentException` | `시도할 횟수는 0보다 큰 정수만 가능합니다.`               |
| **시도 횟수가 정수가 아님**         | 시도 횟수 : `"1.1"`, `"one"`, `"2s"`   | `IllegalArgumentException` | `시도할 횟수는 0보다 큰 정수만 가능합니다.`               |
| **시도 횟수가 공백이거나 비어있음**     | 시도 횟수 : `""`                       | `IllegalArgumentException` | `시도할 횟수는 0보다 큰 정수만 가능합니다.`               |



---

## 2주차 회고

구현 완료 후 작성 예정

---

### 디렉터리 구조

~~~
src
├── main
│   └── java
│       └── racingcar
│           ├── AppRunner.java
│           ├── Application.java
│           ├── domain
│           │   ├── Car.java
│           │   ├── MoveStrategy.java
│           │   ├── RacingCars.java
│           │   └── RandomMoveStrategy.java
│           ├── io
│           │   ├── ConsoleInput.java
│           │   ├── ConsoleOutput.java
│           │   ├── Input.java
│           │   └── Output.java
│           ├── parser
│           │   ├── NameParser.java
│           │   └── NumberParser.java
│           ├── simulator
│           │   └── Racing.java
│           ├── validate
│           │   ├── NameValidate.java
│           │   └── NumberValidate.java
│           └── view
│               ├── OutputView.java
│               └── Prompt.java
└── test
    └── java
        └── racingcar
            ├── ApplicationTest.java
            ├── CustomApplicationTest.java
            ├── io
            │   ├── ConsoleInputTest.java
            │   └── ConsoleOutputTest.java
            ├── parser
            │   └── NameParserTest.java
            ├── simulator
            │   └── RacingTest.java
            └── validate
                ├── NameValidateTest.java
                └── NumberValidateTest.java

~~~

