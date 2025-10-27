# 자동차 경주


## 체크 리스트
- [x] 경주할 자동차 이름과 시도할 횟수 입력받기
- [x] 랜덤으로 숫자를 뽑아 이동할 수 있는지 정하기
- [x] 각 턴마다 자동차의 이동한 횟수를 출력하기
- [x] 최종 우승자 출력하기
- [x] MVC 패턴으로 분리하기
- [x] 입력이 잘못되었을 때 오류를 출력하기
  - [x] 5글자 이상인 자동차 이름이 있을 경우
  - [x] 시도횟수가 숫자가 아닌 경우

## 파일 구조

        📁racingcar
        │
        │  🗒️Application.java
        │  
        ├─📁Controller
        │       🗒️RacingCarGameController.java
        │      
        ├─📁Model
        │       🗒️RacingCar.java
        │      
        └─📁View
                🗒️InputView.java
                🗒️OutputView.java



- Application.java: 전체 프로그램을 실행시킨다.
- RacingCarGameController.java: InputView를 이용하여 사용자의 입력을 받고 각 자동차를 움직이는 역할을 한다. 이후 OutputView에게 해당 값을 전달하여 답을 출력하도록 한다.
- RacingCar.java: 랜덤으로 값을 뽑아내어 기준과 같거나 크면 이동한다.
- InputView.java: 입력을 담당한다.
- OutputView.java: 결과를 출력한다.