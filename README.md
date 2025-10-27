# 🚗 2주차 미션 – 자동차 경주 

여러 역할을 수행하는 큰 함수를 단일 역할의 작은 함수로 분리하고, **TDD**와 **컬렉션(List) 활용**을 통해 간단한 자동차 경주 게임을 구현한다.  

---

## 📥 입출력 명세

### ▫ 입력
1) 경주할 자동차 이름 목록(쉼표 `,` 기준, 각 이름 길이 **1~5자**)
2) 시도할 횟수(**자연수**)

```plaintext
경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)
pobi,woni,jun
시도할 횟수는 몇 회인가요?
5
```
- 난수 추출: camp.nextstep.edu.missionutils.Randoms.pickNumberInRange(0, 9)

- 사용자 입력: camp.nextstep.edu.missionutils.Console.readLine()
---
### ▫ 출력

- 각 라운드 종료 후 진행 상태: 
  - 이름 : -----

- 모든 라운드 종료 후 최종 우승자
  - 단독: 최종 우승자 : pobi
  - 공동: 최종 우승자 : pobi, jun
---
## 💻 실행 예시
```plaintext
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
## 🧾 구현할 기능 목록

- [x] 입력 흐름 구성

  - 경주할 자동차 이름 안내문을 출력하고 입력을 받는다.
  - 시도할 횟수 안내문을 출력하고 입력을 받는다. 
  - “실행 결과”를 출력한다.

- [x] 자동차 이름 파싱 및 검증
  - 쉼표(,) 기준으로 분리하고 각 이름의 앞뒤 공백을 제거한다. 
  - 이름이 비어 있거나 길이(1~5) 범위를 벗어나면 예외를 던진다. 
  - 중복 이름이 존재하면 예외를 던진다. 
  - 검증 통과 이름들로 List<Car>를 생성한다.

- [x] 시도 횟수 입력 및 검증 
  - 자연수(1 이상)인지 확인하고 아니면 예외를 던진다.

- [x] 도메인 설계 및 이동 규칙
  - Car는 이름과 현재 위치(0 이상)를 가진다. 
  - Cars(일급 컬렉션)는 List<Car>를 보유하고 라운드 실행/최대 위치 조회/우승자 계산을 담당한다. 
  - MoveStrategy 인터페이스는 boolean movable(int number)를 제공한다. 
  - RandomMoveStrategy는 난수(0~9)가 4 이상이면 전진하도록 구현한다. 
  - 테스트 용이성을 위해 전략 주입으로 무작위성을 분리한다.

- [x] 라운드 실행 및 출력 
  - 한 라운드에서 모든 자동차에 대해 난수를 생성해 이동 여부를 결정한다. 
  - 라운드 종료 시 즉시 이름 : -... 형식으로 출력한다. 
  - 총 시도 횟수만큼 반복한다.

- [x] 우승자 계산 및 출력
  - 최대 위치를 가진 자동차를 우승자로 판단한다. 
  - 우승자가 여러 명이면 쉼표(,)로 구분하여 한 줄에 출력한다.

- [ ] 리팩터링/제약 준수 
  - 들여쓰기(depth) ≤ 2를 유지하도록 메서드를 분리한다. 
  - 3항 연산자를 사용하지 않는다. 
  - 배열 대신 컬렉션(List/Set 등)을 사용한다. 
  - Java Style Guide를 준수한다.
---
## ⚠️ 예외 처리 규칙
| 상황                 | 처리 방식                                                          |
| ------------------ | -------------------------------------------------------------- |
| 이름이 비어 있거나 공백만 존재  | `IllegalArgumentException` 발생                                  |
| 이름 길이 1~5자 위반      | `IllegalArgumentException` 발생                                  |
| 중복 이름 존재           | `IllegalArgumentException` 발생                                  |
| 시도 횟수가 자연수 아님(0/음수/비숫자) | `IllegalArgumentException` 발생                                  |
| 입력 포맷 오류(빈 입력, 형식 위반 등) | `IllegalArgumentException` 발생                                  |
| 공통                 | 예외를 **잡아 출력하지 않고 전파**하여 애플리케이션이 종료되도록 한다. (`System.exit()` 금지) |
---
## 🧪 테스트 케이스 예시 (JUnit5 + AssertJ)
| 구분             | 입력/상황            | 기대 결과              |
| -------------- | ---------------- | ------------------ |
| 이름 파싱 정상       | `pobi,woni,jun`  | 3대 생성              |
| 이름 공백 포함       | `pobi , woni`    | 트리밍 후 정상           |
| 이름 길이 초과       | `pobibibi`       | 예외                 |
| 중복 이름(선택 적용)   | `pobi,woni,pobi` | 예외                 |
| 시도 횟수 정상       | `5`              | 정상                 |
| 시도 횟수 0/음수/비숫자 | `0`, `-1`, `abc` | 예외                 |
| 이동 규칙 – 전진     | 난수 4 이상          | 위치 +1              |
| 이동 규칙 – 정지     | 난수 3 이하          | 변화 없음              |
| 우승자 단독         | 최댓값 1명           | 해당 이름 출력           |
| 우승자 공동         | 최댓값 2명 이상        | 쉼표로 병렬 출력          |
| 출력 포맷          | 한 라운드 결과         | `이름 : -----` 형식 유지 |
---
## 🧱 프로젝트 구조
```plaintext
src
└─ main/
└─ java/
└─ racingcar/
├─ Application.java           # 프로그램 진입점
├─ controller/
│   └─ GameController.java    # 전체 흐름(입력→게임→출력) 조정
├─ domain/
│   ├─ Car.java
│   ├─ Cars.java              # 일급 컬렉션
│   ├─ MoveStrategy.java
│   └─ RandomMoveStrategy.java
├─ application/
│   └─ RacingGame.java        # 라운드 실행 오케스트레이션
└─ view/
├─ InputView.java
└─ OutputView.java
```
---
## 🧾 커밋 컨벤션 (AngularJS Style)

| 타입          | 설명     | 예시                                                |
| ----------- |--------|---------------------------------------------------|
| `docs:`     | 문서 작업  | `docs: README.MD 초안작성`                            |
| `feat:`     | 도메인 추가 | `feat(domain): Car/Cars 생성 및 검증 로직 구현`            |
| `feat:`     | 전략 패턴  | `feat(domain): MoveStrategy/RandomMoveStrategy 구현` |
| `feat:`     | 라운드 실행 | `feat(app): RacingGame 라운드 실행 및 상태 갱신`            |
| `feat:`     | 입출력    | `feat(view): InputView/OutputView 구현`             |
| `feat:`     | 흐름 연결  | `feat(controller): GameController 연결 및 메인 연동`     |
| `test:`     | 테스트    | `test: 이름/횟수 검증, 이동/우승자, 출력 형식 테스트 추가`            |
| `refactor:` | 구조 개선  | `refactor: 들여쓰기 감소 및 메서드 분리(SRP)`                 |
| `fix:`      | 버그 수정  | `fix: 경계값(이름 길이/빈 입력/공백) 처리 보완`                   |

---
## 💡 개발 진행 방식

1. **README.md에 기능 목록 작성**  
   → 기능을 작게 쪼개고 우선순위를 정한다.

2. **TDD(Test Driven Development) 사이클 반복**  
   → 실패 테스트 → 최소 구현 → 리팩터링 순으로 진행한다.

3. **무작위성 분리**  
   → `MoveStrategy`를 주입하여 테스트 **결정성**을 확보한다.

4. **기능 단위 커밋**  
   → 작은 단위로 `feat:` 위주 커밋을 수행한다.

5. **코드 제약 준수**  
   → indent depth ≤ 2, 3항 연산자 금지, 컬렉션 사용, Java Style Guide 준수.

6. **예외 발생 시 프로그램 종료**  
   → 잘못된 입력은 `IllegalArgumentException`을 던지고 종료한다.  
---
## ⚙️ 개발 환경

- 언어: Java 21
- 빌드 도구: Gradle
- 테스트 프레임워크: JUnit 5
- IDE: IntelliJ IDEA  
---
## 📚 참고 자료

- [커밋 메시지 가이드](https://gist.github.com/stephenparish/9941e89d80e2bc58a153)
- [자바 스타일 가이드](https://github.com/woowacourse/woowacourse-docs/tree/main/styleguide/java)