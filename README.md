# java-racingcar-precourse

# 자동차 경주

## **2주 차 프리코스**

### 기능 목록

- [x] **0. README 작성 및 gitignore 세팅**

  → **Commit**: `chore(init): README.md, .gitignore 수정 및 gitmessage 추가`

- [x] **1. 자동차 이름 입력 및 검증 로직 구현**
    - 자동차 이름을 쉼표(,) 기준으로 입력받는다.
    - 각 이름은 5자 이하만 가능하며, 이를 초과하거나 빈 문자열일 경우 `IllegalArgumentException` 발생.  
      → **Commit:** `feat(input): 자동차 이름 입력 및 유효성 검증 로직 추가`

- [x] **2.시도 횟수 입력 및 검증 로직 구현**
    - 사용자가 시도할 횟수를 입력받는다.
    - 숫자가 아닌 값이 입력될 경우 `IllegalArgumentException` 발생.  
      → **Commit:** `feat(input): 시도 횟수 입력 및 숫자 검증 로직 추가`

- [x] **3.자동차 이동 로직 구현 (랜덤 전진)**
    - 각 라운드마다 모든 자동차는 전진하거나 멈춘다.
    - 무작위 값(`Randoms.pickNumberInRange(0, 9)`)이 4 이상이면 전진한다.  
      → **Commit:** `feat(game): 자동차 이동 로직 (랜덤 전진) 구현`

- [x] **4.라운드별 결과 출력 기능 구현**
    - 각 자동차 이름과 이동 결과를 함께 출력한다.
    - 예시:
      ```
      pobi : --
      woni : ---
      jun : -
      ```
  → **Commit:** `feat(output): 라운드별 결과 출력 기능 추가`

- [x] **5.최종 우승자 판별 및 출력 기능 구현**
    - 가장 많이 전진한 자동차를 우승자로 결정한다.
    - 우승자가 여러 명일 경우 쉼표(,)로 구분하여 함께 출력한다.
    - 예: `최종 우승자 : pobi, jun`  
      → **Commit:** `feat(result): 우승자 판별 및 결과 출력 기능 구현`

- [x] **6.예외 처리 및 프로그램 종료 로직 보완**
    - 잘못된 입력(공백, 음수, 이름 초과 등) 발생 시 `IllegalArgumentException`을 던지고 프로그램을 종료한다.  
      → **Commit:** `fix(error): 이름, 시도 횟수 예외 처리 보완`

- [x] **7. 성능 향상 및 코드 리팩토링**
    - 공백 입력시 프로그램 종료
    - 중복된 자동차 이름 입력시 프로그램 종료 (Set 활용)
    - 경기 결과 계산시 List로 변경

      → **Commit:** `refactor(main): 공백 입력 처리, 중복 이름 제거, 결과 리스트 사용`

- [x] **8. 성능 향상 및 코드 리팩토링2**
    - HashMap으로만 자동차 중복 이름 검사 (Set 제거)
    - carMap.get(name) 반복된 호출로 성능 저하 방지를 위해 변수 저장
    - 랜덤함수의 최댓값, 한계점을 상수로 분리

      → **Commit:** `refactor(main): 중복 검사 HashMap 사용, 성능 최적화 및 상수 분리`

- [x] **9. main() 메서드 분리 및 String.repeat() 활용**]
    - main() 메서드의 기능을 여러 메서드로 분리
    - String.repeat() 메서드를 활용하여 코드 간결화

      → **Commit:** `refactor(main): main 함수 분리, 대시 출력 String.repeat 사용`

- [x] **10. 입력 유연화**
    - 자동차 이름 입력시 공백만 있을땐 없는 이름으로 간주
    - 시도한 횟수 입력시 공백이 있을 경우 공백을 제외하고 숫자만 인식
      → **Commit:** `refactor(input): 공백 이름 및 시도 횟수 입력 유연화`

---

<details> 
<summary><strong>상세 요구사항</strong></summary>

### 입출력 요구 사항

#### 입력

* 경주할 자동차 이름(이름은 쉼표(,) 기준으로 구분)
  pobi,woni,jun

* 시도할 횟수
  5

#### 출력

* 차수별 실행 결과
  pobi : --
  woni : ----
  jun : ---

* 단독 우승자 안내 문구  
  최종 우승자 : pobi

* 공동 우승자 안내 문구  
  최종 우승자 : pobi, jun

#### 실행 결과 예시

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

---

### 프로그래밍 요구 사항 1

* JDK 21 버전에서 실행 가능해야 한다.
* 프로그램 실행의 시작점은 `Application`의 `main()`이다.
* `build.gradle` 파일은 변경할 수 없으며, **제공된 라이브러리 이외의 외부 라이브러리는 사용하지 않는다.**
* 프로그램 종료 시 `System.exit()`를 호출하지 않는다.
* 프로그래밍 요구 사항에서 달리 명시하지 않는 한 **파일, 패키지 등의 이름을 바꾸거나 이동하지 않는다.**
* 자바 코드 컨벤션을 지키면서 프로그래밍한다.
    * 기본적으로 [Java Style Guide](https://github.com/woowacourse/woowacourse-docs/blob/main/styleguide/java) 를 원칙으로 한다.

---

### 프로그래밍 요구 사항 2

* indent(인덴트, 들여쓰기) depth는 2까지만 허용한다.  
  (예: while문 안의 if문 = depth 2)
* 3항 연산자를 사용하지 않는다.
* 하나의 함수(또는 메서드)는 **하나의 역할만 수행**하도록 구현한다.
* **JUnit 5**와 **AssertJ**를 이용해 기능 목록별 테스트 코드를 작성하고, 모든 기능이 정상 동작함을 검증한다.

#### 참고 문서

* [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide)
* [AssertJ User Guide](https://assertj.github.io/doc)

---

### 라이브러리

* `camp.nextstep.edu.missionutils`에서 제공하는 `Randoms` 및 `Console` API를 사용한다.

    * 무작위 값 생성:

      ```Randoms.pickNumberInRange(0, 9);  ```

    * 사용자 입력:

      ```Console.readLine();```

---

### 과제 진행 요구 사항

* 미션은 [자동차 경주](https://github.com/woowacourse-precourse/java-racingcar-8) 저장소를 포크하고 클론하는 것으로 시작한다.
* **기능을 구현하기 전 `README.md`에 구현할 기능 목록을 정리**해 추가한다.
* Git의 커밋 단위는 위에서 정리한 **기능 목록 단위**로 한다.
* [AngularJS Git Commit Message Conventions](https://gist.github.com/stephenparish/9941e89d80e2bc58a153)을 참고해 커밋 메시지를
  작성한다.
* 자세한 과제 진행 방법은 프리코스 진행 가이드 문서를 참고한다.

</details>