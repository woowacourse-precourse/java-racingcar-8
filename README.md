# java-racingcar-precourse


# 자동차 경주

---

## 과제 진행 요구 사항

---

- 미션은 자동차 경주 저장소를 포크하고 클론하는 것으로 시작한다.
- 기능을 구현하기 전 README.md에 구현할 기능 목록을 정리해 추가한다.
- Git의 커밋 단위는 앞 단계에서 README.md에 정리한 기능 목록 단위로 추가한다.
  - AngularJS Git Commit Message Conventions을 참고해 커밋 메시지를 작성한다.
- 자세한 과제 진행 방법은 프리코스 진행 가이드 문서를 참고한다.

## 기능 요구 사항

---

초간단 자동차 경주 게임을 구현한다.

- 주어진 횟수 동안 n대의 자동차는 전진 또는 멈출 수 있다.
- 각 자동차에 이름을 부여할 수 있다. 전진하는 자동차를 출력할 때 자동차 이름을 같이 출력한다.
- 자동차 이름은 쉼표(,)를 기준으로 구분하며 이름은 5자 이하만 가능하다.
- 사용자는 몇 번의 이동을 할 것인지를 입력할 수 있어야 한다.
- 전진하는 조건은 0에서 9 사이에서 무작위 값을 구한 후 무작위 값이 4 이상일 경우이다.
- 자동차 경주 게임을 완료한 후 누가 우승했는지를 알려준다. 우승자는 한 명 이상일 수 있다.
- 우승자가 여러 명일 경우 쉼표(,)를 이용하여 구분한다.
- 사용자가 잘못된 값을 입력할 경우 IllegalArgumentException을 발생시킨 후 애플리케이션은 종료되어야 한다.

### 입출력 요구 사항

#### 입력

   - 경주할 자동차 이름(이름은 쉼표(,) 기준으로 구분)  
    ` pobi,woni,jun`
   - 시도할 횟수  
    `5`

#### 출력
 - 차수별 실행 결과 
    ```
    pobi : --
    woni : ----
    jun : ---
    ```
   
 - 단독 우승자 안내 문구

    ```
    최종 우승자 : pobi
    ```
 - 공동 우승자 안내 문구
    ```
    최종 우승자 : pobi, jun
    ```
#### 실행 결과 예시
```
경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)
pobi,woni,jun
시도할 횟수는 몇 회인가요?
5

실행 결과
pobi : -
woni :
jun : -

pobi : --
woni : -
jun : --

pobi : ---
woni : --
jun : ---

pobi : ----
woni : ---
jun : ----

pobi : -----
woni : ----
jun : -----

최종 우승자 : pobi, jun
```

## 프로그래밍 요구 사항 1

---
- JDK 21 버전에서 실행 가능해야 한다.
- 프로그램 실행의 시작점은 Application의 main()이다.
- build.gradle 파일은 변경할 수 없으며, 제공된 라이브러리 이외의 외부 라이브러리는 사용하지 않는다.
- 프로그램 종료 시 System.exit()를 호출하지 않는다.
- 프로그래밍 요구 사항에서 달리 명시하지 않는 한 파일, 패키지 등의 이름을 바꾸거나 이동하지 않는다.
- 자바 코드 컨벤션을 지키면서 프로그래밍한다.
  - 기본적으로 Java Style Guide를 원칙으로 한다.

## 프로그래밍 요구 사항 2

---
- indent(인덴트, 들여쓰기) depth를 3이 넘지 않도록 구현한다. 2까지만 허용한다.
  - 예를 들어 while문 안에 if문이 있으면 들여쓰기는 2이다.
  - 힌트: indent(인덴트, 들여쓰기) depth를 줄이는 좋은 방법은 함수(또는 메서드)를 분리하면 된다.
- 3항 연산자를 쓰지 않는다.
- 함수(또는 메서드)가 한 가지 일만 하도록 최대한 작게 만들어라.
- JUnit 5와 AssertJ를 이용하여 정리한 기능 목록이 정상적으로 작동하는지 테스트 코드로 확인한다.
 - 테스트 도구 사용법이 익숙하지 않다면 아래 문서를 참고하여 학습한 후 테스트를 구현한다.
  - JUnit 5 User Guide
  - AssertJ User Guide
  - AssertJ Exception Assertions
  - Guide to JUnit 5 Parameterized Tests

### 라이브러리
- camp.nextstep.edu.missionutils에서 제공하는 Randoms 및 Console API를 사용하여 구현해야 한다.
  - Random 값 추출은 camp.nextstep.edu.missionutils.Randoms의 pickNumberInRange()를 활용한다.
  - 사용자가 입력하는 값은 camp.nextstep.edu.missionutils.Console의 readLine()을 활용한다.

#### 사용 예시
 - 0에서 9까지의 정수 중 한 개의 정수 반환
`Randoms.pickNumberInRange(0, 9);`

---
---

## 🚀 자동차 경주 기능 목록

### 1. 입력 기능
>feat(input): implement car names and round number input with validation

- 쉼표(,)로 구분된 자동차 이름들을 입력받는다.
- 시도할 횟수(숫자)를 입력받는다.
- 입력된 자동차 이름이 5자를 초과하거나 1자 미만인 경우 IllegalArgumentException을 발생시킨다.
- 시도할 횟수가 1 이상의 숫자가 아닌 경우 IllegalArgumentException을 발생시킨다.

### 2. Car 객체 생성 및 전진 로직
> feat(car): implement Car class and move logic

- Car 객체를 생성한다. (이름과 현재 위치 0을 상태로 가짐)
- Car 객체는 0에서 9 사이의 무작위 값을 기준으로 4 이상일 경우 1칸 전진(move)한다.

### 3. 경주 라운드 진행
> feat(game): implement game round execution logic
-  입력된 시도 횟수만큼 모든 Car 객체의 move를 반복 실행한다.
-  매 라운드(시도)마다 각 자동차의 이름과 현재 위치를 출력한다.
- 
### 4. 최종 우승자 판별 및 출력
> feat(game): determine and print final winners
- 가장 많이 전진한 자동차를 최종 우승자로 선정한다.
- 최종 우승자가 여러 명일 경우 쉼표(,)로 구분하여 모두 출력한다.

---
---
## 자동차 경주 미션

### 프로젝트 목적

본 프로젝트는 우아한테크코스 프리코스 과정의 두 번째 미션으로,   
요구 사항을 작은 기능 단위로 분리하고 단일 책임 원칙에 따라 메서드를 설계하며  
JUnit과 AssertJ를 활용하여 프로그램의 정확성을 검증하였습니다.

### 구현 방법 및 과정

요구 사항 분석 후, 5단계의 커밋 단위로 기능을 나누어 점진적으로 개발을 진행했습니다.    
모든 로직은 Application.java 단일 파일 내에서 private static 메서드와 static nested class Car를 사용하여 구현했으며,   
각 기능 구현 후 커밋을 통해 작업 흐름을 명확히 했습니다.

### 기능 구현 방법

- `readCarNames()`, `readRoundCount()`: 사용자 입력 담당

- `validateCarNames()`, `validateRoundCount()`: 입력값 유효성 검증 담당

- `createCarsFromNames()`: Car 객체 생성 담당

- `runRounds()`, `runSingleRound()`: 게임 라운드 실행 담당

- `printRoundResult()`, `printFinalWinners()`: 결과 출력 담당

- `findWinners()`, `findMaxPosition()`: 우승자 판별 로직 담당

- 객체 설계: 자동차의 상태(이름, 위치)와 행위(전진)를 캡슐화하는 Car 클래스를 static nested class로 구현했습니다.

- 전진 로직
  > `camp.nextstep.edu.missionutils.Randoms.pickNumberInRange(0, 9)`를 사용하여 무작위 값을 생성하고, 4 이상일 경우에만 전진하도록 move 메서드를 구현했습니다.

  - 예외 처리
  > 자동차 이름 길이(1-5자), 시도 횟수(1 이상 숫자) 등 요구 사항에 명시된 모든 잘못된 입력에 대해 `IllegalArgumentException`을 발생시키고 애플리케이션이 종료되도록 처리했습니다.


## 의의 및 느낀 점
> 테스트 통과를 목표로 목표로 코드를 짜면서 좋은 설계의 중요성을 깨달았습니다.  
단순히 기능을 구현하는 것을 넘어 객체를 만들고 입력, 실행, 출력 로직을 작은 메서드로 나누는 것에 신경썼습니다.

## 마치며
  > '자동차 경주' 미션은 1주 차보다 복잡한 요구 사항을 다루면서 객체 설계와 기능 분리에 대해 더 깊이 고민하는 기회를 제공했습니다.  
   테스트 코드를 통과하는 것을 넘어, 어떻게 하면 더 좋은 구조의 코드를 짤 수 있을지 지속적으로 생각하는 미션이었습니다.   
   1주 차 피드백을 반영하여 커밋 메시지 규칙과 기능 단위 개발을 꾸준히 실천했으며 이 경험을 바탕으로 다음 미션에도 적극적으로 임하겠습니다.