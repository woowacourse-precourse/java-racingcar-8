# 자동차 경주(java-racingcar-precourse)

## 구현기능 목록
- [x] 주어진 횟구동안 n대의 자동차는 전진 또는 멈춤
- [x] 각 자동차는 이름 부여 가능
    - [x] 이름은 5자 이하 / 쉼표(,)를 기준으로 구분
- [x] 전진하는 자동차를 출력할 때 자동차 이름 출력
    - 전진은 '-'로 표시
- [x] m번의 이동 입력 가능
- 자동차 전진 조건: 무작위 값이 4이상인 경우 (무작위 값: 0~9)
- [x] 경주게임 완료 후, 우승자 발표(1명 이상(1~n))
    - 우승자가 여러 명일 경우, 쉼표로 구분
- [x] 예외 처리: 잘못된 값 - `IllegalArgumentException` 발생

## 실행 결과 예시
```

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
## 개발 요구사항

---

### 프로그래밍 요구 사항 1
- `JDK 21 버전`에서 실행 가능해야 한다.
- 프로그램 실행의 시작점은 `Application의 main()`이다.
- build.gradle 파일은 변경할 수 없으며, 제공된 라이브러리 이외의 외부 라이브러리는 사용하지 않는다.
- 프로그램 종료 시 System.exit()를 호출하지 않는다.
- 프로그래밍 요구 사항에서 달리 명시하지 않는 한 파일, 패키지 등의 이름을 바꾸거나 이동하지 않는다.
- 자바 코드 컨벤션을 지키면서 프로그래밍한다.
- 기본적으로 Java Style Guide를 원칙으로 한다.
---

### 프로그래밍 요구 사항 2
- indent(인덴트, 들여쓰기) depth를 3이 넘지 않도록 구현한다. 2까지만 허용한다.
  - 예를 들어 while문 안에 if문이 있으면 들여쓰기는 2이다.
  - 힌트: indent(인덴트, 들여쓰기) depth를 줄이는 좋은 방법은 함수(또는 메서드)를 분리하면 된다.
- 3항 연산자를 쓰지 않는다.
- 함수(또는 메서드)가 한 가지 일만 하도록 최대한 작게 만들어라.
- JUnit 5와 AssertJ를 이용하여 정리한 기능 목록이 정상적으로 작동하는지 테스트 코드로 확인한다.
  테스트 도구 사용법이 익숙하지 않다면 아래 문서를 참고하여 학습한 후 테스트를 구현한다.
  - JUnit 5 User Guide(https://docs.junit.org/current/user-guide/)
  - AssertJ User Guide (https://assertj.github.io/doc/)
  - AssertJ Exception Assertions(https://www.baeldung.com/assertj-exception-assertion)
## 라이브러리
- camp.nextstep.edu.missionutils에서 제공하는 Randoms 및 Console API를 사용하여 구현해야 한다.
- Random 값 추출은 `camp.nextstep.edu.missionutils.Randoms`의 `pickNumberInRange()`를 활용한다.
    - `Randoms.pickNumberInRange(0, 9);`
- 사용자가 입력하는 값은 `camp.nextstep.edu.missionutils.Console`의 `readLine()`을 활용한다.