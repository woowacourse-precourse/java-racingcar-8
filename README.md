# java-racingcar-precourse

# 🚗 자동차 경주 게임

## 🎯 구현할 기능 목록

### 1. 입력 기능

- [ ] 경주할 자동차 이름을 입력받는다.
  - 쉼표(,) 기준으로 구분한다.
  - 각 이름은 1자 이상, 5자 이하이어야 한다.
  - 이름에 공백이 포함되면 안 된다.
  - 중복된 이름이 있으면 예외를 발생시킨다.
- [ ] 시도할 회수를 입력받는다.
  - 숫자 이외의 값이 입력되면 예외를 발생시킨다.
  - 1 이상의 정수만 허용한다.

---

### 2. 예외 처리

- [ ] 잘못된 입력값이 들어올 경우 `IllegalArgumentException`을 발생시킨 후 프로그램을 종료한다.
- [ ] 예외 메시지는 출력하지 않는다. (테스트를 위해)

---

### 3. 게임 진행

- [ ] 입력받은 자동차 이름을 기반으로 `Car` 객체를 생성한다.
- [ ] 매 시도마다 모든 자동차에 대해 0~9 사이의 무작위 값을 생성한다.
- [ ] 무작위 값이 4 이상일 경우 자동차를 한 칸 전진시킨다.
- [ ] 각 시도(라운드)마다 자동차의 이동 결과를 출력한다.
  - 예: `pobi : --`

---

### 4. 출력 기능

- [ ] 실행 결과 제목(`실행 결과`)을 출력한다.
- [ ] 매 시도마다 모든 자동차의 현재 위치를 출력한다.
- [ ] 게임 종료 후 최종 우승자를 출력한다.
  - 우승자가 여러 명일 경우 쉼표(,)로 구분한다.
  - 예: `최종 우승자 : pobi, jun`

---

### 5. 구조 및 설계

- [ ] MVC 패턴을 단순하게 반영한다.
  - `InputView` : 사용자 입력 담당
  - `OutputView` : 결과 출력 담당
  - `RacingGame` : 게임 흐름 제어
  - `Car` : 자동차 상태 관리
  - `Validator` : 입력 검증 로직 분리
- [ ] 들여쓰기(depth)는 2를 넘지 않도록 구현한다.
- [ ] 하나의 메서드는 한 가지 기능만 수행하도록 구현한다.
- [ ] `System.exit()`을 사용하지 않는다.
- [ ] 외부 라이브러리를 사용하지 않는다. (`mission-utils`만 허용)

---

### 6. 실행 예시

경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)  
pobi,woni,jun  
시도할 회수는 몇 회인가요?  
5

실행 결과  
pobi : --  
woni : ---  
jun : -

pobi : ---  
woni : ----  
jun : --

최종 우승자 : woni

---

### ✅ 사용 라이브러리

- `camp.nextstep.edu.missionutils.Console`
  - 사용자 입력 처리
- `camp.nextstep.edu.missionutils.Randoms`
  - 0~9 범위의 랜덤 숫자 생성 (`Randoms.pickNumberInRange(0, 9)`)

---

### 🧩 파일 구조

src  
 ┣ main  
 ┃ ┗ java  
 ┃ ┗ racingcar  
 ┃ ┣ Application.java // 프로그램 진입점  
 ┃ ┣ InputView.java // 사용자 입력 담당  
 ┃ ┣ OutputView.java // 출력 담당  
 ┃ ┣ Car.java // 자동차 클래스  
 ┃ ┣ RacingGame.java // 게임 로직  
 ┃ ┗ Validator.java // 검증 로직  
 ┗ test  
 ┗ java  
 ┗ racingcar  
 ┗ ApplicationTest.java

---

### 🛠 실행 방법

```bash
# 프로젝트 빌드
gradlew.bat clean build

# 프로그램 실행
gradlew.bat run

---
```
