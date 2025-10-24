# java-racingcar-precourse  
## 자동차 경주 게임 (Car Racing Game)

### 기능 요구사항
- 사용자는 경주할 자동차 이름들을 입력한다. (이름은 쉼표(`,`) 기준으로 구분)
- 각 자동차의 이름은 **5자 이하**여야 한다.
- 사용자는 **시도할 횟수**를 입력한다.
- 각 차수별로 **자동차가 전진 또는 멈춤**을 출력한다.
- **0~9 사이 난수**를 생성하고, 값이 **4 이상**이면 자동차가 전진한다.
- 모든 시도 후 **가장 많이 전진한 자동차(들)**을 **우승자**로 출력한다.
- 우승자가 여러 명일 경우 쉼표(`,`)로 구분한다.

---

### 입력 예시
```
경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)
pobi,woni,jun
시도할 횟수는 몇 회인가요?
5
```

---

### 출력 예시
```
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

### 예외 처리
- 자동차 이름이 5자를 초과할 경우 `IllegalArgumentException` 발생  
- 입력값이 비어 있거나 잘못된 형식일 경우 `IllegalArgumentException` 발생  
- 예외 발생 시 프로그램은 종료된다.

---

### 기능 목록
1. **입력 기능**
   - 자동차 이름 입력받기 (`Console.readLine()`)
   - 시도 횟수 입력받기  
   - 입력값 유효성 검사 (빈값, 5자 초과, 숫자 변환 실패 등)

2. **게임 실행 기능**
   - 랜덤 숫자 생성 (`Randoms.pickNumberInRange(0, 9)`)
   - 숫자가 4 이상이면 자동차 전진
   - 각 시도마다 진행 상태 출력

3. **우승자 판별 기능**
   - 가장 멀리 전진한 자동차(들) 계산
   - 우승자 이름 출력 (복수일 경우 쉼표로 구분)

4. **예외 처리**
   - 잘못된 입력 시 `IllegalArgumentException` 발생 후 프로그램 종료

---

### 프로그래밍 요구사항
- JDK 21 버전에서 실행 가능해야 함  
- `Application.main()`에서 프로그램 시작  
- `camp.nextstep.edu.missionutils`의 `Randoms`, `Console` API 사용  
- 외부 라이브러리 사용 불가  
- 들여쓰기(Indent) depth 2 이하 유지  
- 함수(메서드)는 한 가지 역할만 수행하도록 구현  
- `System.exit()` 사용 금지  

---

### 테스트 가이드
- **JUnit5** 및 **AssertJ**를 활용해 기능 테스트 구현  
- 터미널 명령어로 테스트 실행  
  ```
  ./gradlew clean test  (Mac/Linux)
  gradlew.bat clean test (Windows)
  ```
- 모든 테스트 통과 시  
  ```
  BUILD SUCCESSFUL
  ```
