# java-racingcar-precourse

## 구현할 기능 목록

### 문자열 입력 기능
- [ ] **main**: 문자열을 입력받는 기능

### CarFactory
- [ ] **createCars**: 자동차 객체들을 생성해 리스트로 반환해 주는 기능
- [ ] **splitInput**: 입력값을 ','를 기준으로 자동차 이름으로 나누어 주는 기능
- [ ] **validateInput**: 입력값이 유효한지 확인해 주는 기능

### Car
- [ ] **create**: 새로운 자동 객체를 생성하는 기능
- [ ] **moveOneBlock**: 한 칸 움직이는 기능
- [ ] **validateName**: 자동차 이름이 5자 이하인지 확인하는 기능
- [ ] **getter**: Car 객체의 name과 distance값을 확인하는 기능

## Racing
- [ ] **create**: 새로운 레이싱을 생성하는 기능
- [ ] **validateRacingCars**: 레이싱에 참여하는 자동차 중 같은 이름을 가진 자동차가 있는지 확인하는 기능
- [ ] **validateMoveTimes**: 레이싱 이동 횟수는 음이 아닌 정수여야한다.
- [ ] **getter** Racing 객체의 레이싱에 참여하는 자동차들과 움직이는 홧수를 확인하는 기능

### RacingUtil
- [ ] **startRacing**: 레이싱을 시작하는 기능
- [ ] **showCurrentSituation**: 현재 상황을 출력하는 기능
- [ ] **showWinner**: 우승자를 출력하는 기능
- [ ] **isRandomNumberAtleastFour**: 랜덤 숫자가 4이상인지 확인하는 기능
- [ ] **tryMove**: 랜덤 넘더가 4 이상이면 한번 움직이도록 하는 기능 
