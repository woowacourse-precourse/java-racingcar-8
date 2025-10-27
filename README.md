# java-racingcar-precourse
기능 구현 목록
Car Class
-자동차에 난수받은거 4이상이면 전진 추가하는 기능 - move(int randomNumber)
-이름 반환하는 기능 - getName()
-전진 몇번했는지 반환하는 기능 - getState()
-전진 몇번했는디 횟수로 반환하는 기능 - getStateCount()

Cars Class
-입력받은 자동차 필드에 추가 - addCar(List <String> carsNames)
-전체 참가자중에 가장 전진 많이한 자동차 찾아서 반환하는 기능 - Winner()
-참가자들 반환하는 기능 - getCars()

Validator class
-입력한 값 5자 이하인지 확인하는 기능 - nameLengthvalidate(List<String> carNames)
-사용자가 입력한 값 숫자인지 확인하는 기능 - tryCountvalidate(String tryCount)

Game 클래스
-Car 객체 생성하고 사용자 입력 받고 실행 결과 출력 반복 하고 최종 참가자 출력하는 기능 - play()

Printer 클래스 
-현재 게임 상황 출력하는 기능 - pringGame(List<Car> cars)
-최종 우승자 출력하는 기능 - printWinner(List<String> winner)

UserInput 클래스
-시도할 횟수 입력받는 기능 - inputTryCount()
-자동차 입력받는 기능 - inputCarName()

RandomNumber 클래스
-난수 생성하는 기능 - randomNumberGenerator()
