# java-racingcar-precourse

## 구현할 기능 목록 정리

### 입력 기능

- [x] 경주할 자동차 이름을 입력받는다. (이름은 쉼표(,) 기준으로 구분한다)
  ```text
   경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)
   pobi,woni,jun
  ```
  - [x] 사용자가 입력한 이름을 쉼표(,)를 기준으로 구분한다.

- [x] 시도할 횟수를 입력받는다.
  ```text
   시도할 횟수는 몇 회인가요?
   5
  ```

- [x] 사용자가 잘못된 값을 입력할 경우 IllegalArgumentException을 발생시킨 후 애플리케이션은 종료된다.
  - [x] 이름이 5자를 초과할 경우 예외가 발생한다.
  - [x] 이름이 빈 값일 경우 예외가 발생한다.
  - [x] 시도 횟수가 1 미만일 경우 예외가 발생한다.

<br>

### 게임 진행 기능

- [x] 사용자가 입력한 횟수만큼 게임을 진행한다.
- [x] 각 자동차가 전진하는 조건은 0에서 9 사이에서 무작위 값을 구한 후 무작위 값이 4 이상일 경우이다.

<br>

### 차수별 실행 결과 출력 기능

- [x] 차수별 실행 결과를 출력한다.
    ```text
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

<br>

### 우승자 출력 기능

- [x] 우승자 안내 문구 출력한다.
    - [x] 단독 우승자일 경우 안내 문구는 아래와 같다.
      ```text
      최종 우승자 : pobi
      ```
    - [x] 공동 우승자일 경우 안내 문구는 아래와 같다.
      ```text
      최종 우승자 : pobi, jun
      ```

<br>

### 프로그래밍 요구사항

- [x] JDK 21 버전에서 실행 가능해야 한다.
- [x] 프로그램 실행의 시작점은 Application의 main()이다.
- [x] build.gradle 파일은 변경할 수 없으며, 제공된 라이브러리 이외의 외부 라이브러리는 사용하지 않는다.
- [x] 프로그램 종료 시 System.exit()를 호출하지 않는다.
- [x] 프로그래밍 요구 사항에서 달리 명시하지 않는 한 파일, 패키지 등의 이름을 바꾸거나 이동하지 않는다.
- [x] 자바 코드 컨벤션을 지키면서 프로그래밍한다.
    - 기본적으로 [Java Style Guide](https://github.com/woowacourse/woowacourse-docs/tree/main/styleguide/java)를 원칙으로 한다.
- [x] indent(인덴트, 들여쓰기) depth를 3이 넘지 않도록 구현한다. 2까지만 허용한다. 예를 들어 while문 안에 if문이 있으면 들여쓰기는 2이다.
- [x] 함수(또는 메서드)가 한 가지 일만 하도록 최대한 작게 만들어라.
- [ ] JUnit 5와 AssertJ를 이용하여 정리한 기능 목록이 정상적으로 작동하는지 테스트 코드로 확인한다.
- [ ] 테스트 도구 사용법이 익숙하지 않다면 아래 문서를 참고하여 학습한 후 테스트를 구현한다.
- [x] camp.nextstep.edu.missionutils에서 제공하는 Randoms 및 Console API를 사용하여 구현해야 한다.
    - Random 값 추출은 camp.nextstep.edu.missionutils.Randoms의 pickNumberInRange()를 활용한다.
    - 사용자가 입력하는 값은 camp.nextstep.edu.missionutils.Console의 readLine()을 활용한다.
