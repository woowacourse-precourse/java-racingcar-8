# java-racingcar-precourse
## 진행 계획
1. ~~구현 기능 빠르게 구상~~
2. ~~테스트하기 좋은 코드로 작성 지향~~
3. ~~MVC 패턴으로 구조화~~
4. ~~1차 완성 후 테스트 코드 작성~~
5. 예외 상황을 위한 리팩토링
6. 디자인 패턴 공부 및 적용점 고려
7. 디자인 패턴 적용을 위한 리팩토링
8. 친절한 리드미 작성
9. 점검
10. 제출

## 고려사항 (요구사항 및 저번 1주차 미션때 받은 피드백)
- indent depth 3 이상 금지'
- 3항 연산자 사용 금지
- 함수가 한가지 일만 수행
- 테스트 코드 작성
- 생성자 호출 파라미터에 메서드 호출 X
- 유틸성 클래스는 생성자 제한
- try-catch-finally 사용 고려

## 구현 기능
###  초기구현
- [x] Car 객체 구현
- [X] Racing 객체 구현
- [X] 사용자로부터 입력값 받기
    - [X] 경주할 자동차 이름 (문자열)
    -  [X] 시도할 횟수 (숫자)
- [x] 예외 메세지 통합 관리
- [X] 입력받은 자동차 문자열을 구분하여 문자열 리스트로 변환
- [X] 구분된 문자열(자동차 이름)으로 Car 객체를 만듬
- [ ] 시도할 횟수만큼 아래를 동작
    - [X] Car 객체들에게 아래를 각각 동작
        - [X] 랜덤한 숫자를 뽑음
        - [X] 무작위 값이 4 이상인 경우 Car가 dash
- [X] 시도 횟수와 시행 횟수가 동일하다면 레이싱 멈춤
- [X] 실행 결과를 보여주는 출력문
- [X] 우승자 판단
- [X] 우승자 출력
### 1차 리팩토링
- [X] 역할 분리
- [X] 정적팩토리 만들기
- [X] 입출력 로직 리팩토링
### 2차 리팩토링
- [X] 상수값 명확히 구분하기
- [X] 컨트롤러 내부에서 뷰 호출
- [ ] toString() 활용
- [ ] 일급 컬렉션 활용
- [ ] try-catch-resource 사용해보기

## 예외 상황
`ExceptionMessage`로 통합 관리

- 자동차 이름이 5글자 이상인 경우
- 자동차 이름의 구분(,)이 적절하지 않은 경우
- 시도 횟수 입력이 숫자가 아닌 경우
- 시도 횟수 입력이 음수가 입력된 경우
- 시도 횟수 입력이 0인 경우

## 객체

### class Car
- `String name`
- `int dashStatus`
- `validateName`
- `void dash()`
- `void stop()`
- `String getName()`
- `int getDashStatus()`
### class Racing
- `int nowTurn`
- `int lastTurn`
- `List<Car> cars`
- `void validateLastTurn()`
- `int getNowTurn()`
- `int getLastTurn()`
- `List<Car> getCars()`

## MVC 패턴

### View

- InputView
- OutputView

### Model

- Car
- Racing
- CarService
- RacingService
- RandomNumber

### Controller

- RacingController