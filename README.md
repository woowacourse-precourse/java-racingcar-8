# java-racingcar-precourse

## 구현 기능 목록

### Domain
- 자동차 엔티티 (Car)
    - 이름과 위치를 가짐
    - 생성자에서 이름 검증
- 이름 검증
    - 완성형 한글, 영어, 숫자만 허용

### View
- 자동차 이름 입력
- 시도 횟수 입력 및 숫자 추출
- 라운드 진행 상황 출력
- 우승자 출력

### Controller
- 입력 수집
    - 이름 문자열 → 토큰 분리 → 중복 검사 → Car 리스트 생성
- 라운드 반복
    - 각 자동차 이동 후 진행 상황 출력
- 우승자 계산

## 프로젝트 구조

```plaintext
src
 ├─ main
 │   └─ java
 │       └─ racingcar
 │           ├─ Application.java
 │           ├─ controller
 │           │   └─ RacingGameController.java
 │           ├─ domain
 │           │   ├─ Car.java
 │           │   └─ NameValidator.java
 │           └─ view
 │               ├─ InputView.java
 │               └─ OutputView.java
 └─ test
     └─ java
         └─ racingcar
             ├─ ApplicationTest.java
             └─ domain
                 └─ NameValidatorTest.java