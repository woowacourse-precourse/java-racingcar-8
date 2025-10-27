# java-racingcar-precourse
## 구현할 기능 목록
- [x] 사용자에게 자동차 이름 입력 받기
  - [x] 쉼표를 기준으로 구분
  - [x] 이름은 5자 이하만 가능
  - [x] 아무것도 들어오지 않은 경우 예외 발생
- [x] 사용자에게 이동할 횟수 받기
  - [x] 숫자만 가능. 이외의 입력값의 경우 예외 발생
- [x] n번 동안 각 자동차의 전진 또는 정지를 구현
  - [x] 전진 조건 : 0~9 사이의 무작위 값이 4 이상인 경우
  - camp.nextstep.edu.missionutils에서 제공하는 `Randoms.pickNumberInRange()` 메서드 활용
- [x] n번 동안 각 차수별 실행 결과를 출력
  - 각 차수들은 \n으로 구분
- 우승자 확인 후 출력
  - [x] 우승자는 1명 이상일 수 있다. 여러 명인 경우 쉼표로 구분

## 클래스 설계
- `Application` 클래스 : Controller 생성 및 실행
- `Controller` 클래스
  - String[] 을 받은 후 List<Car> 로 변환
- `InputView` 클래스
  - 자동차 이름 입력을 받은 후, 유효성 검사 후 Controller에 String[] 형태로 반환
  - 시도할 횟수 입력을 받은 후, 유효성 검사 후 Controller에 Integer 형태로 반환
- `Car` 클래스
  - 각 차들의 전진 또는 멈춤을 실행
  - 현재 위치를 필드로 가지고 있음
  - 각 자동차들은 자신의 이름과 현재 위치를 출력하는 메서드를 가짐
- `Cars` 클래스
  - 각 자동차들의 현재 위치를 비교하여 우승자의 이름과 현재 위치를 저장
  - 우승자가 여러 명일 수도 있으니 List<Car> 형태로 우승자를 저장
  - 최종 우승자를 반환하는 메서드를 가짐
- `OutputView` 클래스
  - 각 자동차들의 차수별 실행 결과 출력을 관리
  - 최종 우승자 목록을 받아서 이들의 이름을 출력

## 강화된 제약 사항
- 최대 몇 개의 자동차까지만 받을 것인지?
- 이름에는 영어, 한글, 특수문자, 숫자, 띄어쓰기 포함 모두 가능?


### 이번 주차 주의사항
- 객체지향적인 설계에 집중하자
  
  각 객체들이 자신의 데이터를 직접 관리하며 캡슐화가 지켜지도 있는지 주의할 것!
 
- 객체를 무조건 잘게 쪼개는 것만이 좋은 선택일까?
  
  Winner를 판별하고 저장하는 객체를 만들까 고민했지만, 

### 출력 예시
```text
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

### Class Diagram
![class-diagram](images/class-diagram.png)

### MVC 아키텍처 기반 시스템 흐름도
![mvc-class-diagram](images/mvc-system-flow.png)