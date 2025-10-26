## 기능 요구 사항

- 자동차 수와 게임 진행 회차를 입력받는다.
- 게임 진행 회차마다 자동차의 진행 여부를 랜덤으로 결정하고 출력한다.
    - 전진 조건 : 0~9 랜덤 중 4 이상일 경우
- 최종 회차에서 우승자를 발표한다.
    - 1명 이상일 수 있음
- 오류는 `IllegalArgumentException` 발생

---

## 입출력 요구 사항

- 입출력 방식

    ```bash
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


---

## 프로그래밍 요구 사항

- 함수 혹은 메서드가 최대한 작은 일을 하게 만들어라
    - indent(인덴트, 들여쓰기) depth를 3이 넘지 않도록 구현한다.
- 3항 연산자 금지
- 꼼꼼한 테스트
- 특정 랜덤 함수 사용

    ```java
    Randoms.pickNumberInRange(0, 9);
    ```

- 나머지는 저번 주차와 같음

---

## 기능 요구사항 중 **예외 처리**

- 진행 횟수에 숫자가 아닌 기타 문자 입력 시
- 자동차 이름이 하나도 입력되지 않을 시

## 기능 구현 목록

- [X]  ConsoleView
    - [X]  printAndGetInput
    - [X]  close
    - [X]  input
        - [X]  read text
    - [ ]  output
        - [X]  print text
        - [ ]  print step result
        - [ ]  print game result
- [X]  Model
    - [X]  Car
        - [X]  getName
        - [X]  getCurrentPosition
        - [X]  tryMove
    - [ ]  CarState (DTO)
        - [ ]  name
        - [ ]  position
    - [X]  Cars
        - [X]  tryMoveAll
        - [X]  getAllCarsPosition
        - [X]  getWinner
    - [X]  RandomNumberGenerator
        - [X]  generate
- [ ]  Controller
    - [ ]  start
- [ ]  Utils
    - [ ]  input
        - [ ]  parse
            - [ ]  carNames
            - [ ]  stepCount
        - [ ]  validator
            - [ ]  number
            - [ ]  string
            - [ ]  CarNamesInput
            - [ ]  stepCount
- [ ]  Exceptions
    - [ ]  CarNameException
    - [ ]  inputTypeException
