# 자동차 경주 과제

---

## 요구 사항

---
- 기능
  - 경주할 자동차 이름을 쉼표(,)를 기준으로 구분하여 입력
  - 시도할 횟수 입력
  - 매 횟수마다 각 자동차별로 무작위 값을 받아 (0~9) 4 이상일 경우 전진
  - 경주가 완료되면 우승자를 안내 (2명 이상일 경우 쉼표(,)를 통해 구분)

- 주요 사항
  - 3항 연산자를 쓰지 않는다.
  - 함수(또는 메서드)가 한 가지 일만 하도록 최대한 작게 만들어라.
  - camp.nextstep.edu.missionutils에서 제공하는 Randoms 및 Console API를 사용하여 구현해야 한다.
    - Random 값 추출은 camp.nextstep.edu.missionutils.Randoms의 pickNumberInRange()를 활용한다.
    - 사용자가 입력하는 값은 camp.nextstep.edu.missionutils.Console의 readLine()을 활용한다.

## 실행 결과 예시

---

~~~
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
~~~

## 패키지 구조

---

~~~
src
 └─ main
    └─ java
       └─racingcar
         ├── Application.java          
         ├── controller
         │   └── RacingController.java 
         ├── model
         │   └── Car.java              
         └── view
             ├── InputView.java       
             └── OutputView.java 
~~~

## 구현할 기능 목록

---

1. 패키지 구조 구축
   - controller / model / view 생성 
2. Model (Car)
   - 값: 이름, 위치
   - 기능: 전진, 이름/위치 반환
3. View
   - 입력: 자동차 이름(쉼표 구분), 시도 횟수 입력
   - 출력: 각 라운드 결과, 최종 우승자 출력
4. Controller 
   - run() : 입력 → 라운드 반복 → 결과 출력
5. Application main()에서 Controller 실행 
6. 테스트 실행