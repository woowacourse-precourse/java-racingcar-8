# java-racingcar-precourse

# 자동차 경주 게임

## 1\. 요구 사항 요약

| 항목 | 규칙 / 요구 사항                                                                                                                                               |
| :--- |:---------------------------------------------------------------------------------------------------------------------------------------------------------|
| **입력 – 프롬프트** | 이름 입력 전: `경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)` 횟수 입력 전: `시도할 횟수는 몇 회인가요?`                                                                              |
| **입력 – 자동차 이름** | 한 줄의 문자열, 쉼표(`,`)로 구분  단일 이름(쉼표 없음) 허용  각 이름은 `trim` 후 1~5자여야 함 빈 토큰, 공백만 있는 이름, 6자 이상, **이름 중복**은 예외 처리                                                 |
| **입력 – 시도 횟수** | 양의 정수 (`≥ 1`)만 허용  0, 음수, 비정수(문자 등)는 예외 처리                                                                                                               |
| **이동 규칙** | 매 라운드, 각 자동차는 0~9 사이의 난수 생성  난수 값이 4 이상일 경우 전진 (`-`)                                                                                                     |
| **출력 – 라운드 결과** | `실행 결과` 문자열 출력 후,매 라운드마다 모든 자동차의 상태를 `이름 : ---` 포맷으로 출력\**각 라운드(차수) 실행 후, 다음 라운드가 있을 경우에만 공백 줄(newline) 1줄 출력** **(중요) 마지막 라운드 결과 출력 후에는 공백 줄을 출력하지 않음** |
| **출력 – 우승자** | 최종 위치가 가장 먼 모든 자동차 복수 우승자 허용, 쉼표(`,`)로 구분(출력 순서는 무관)                                                                                                     |
| **예외 처리** | 잘못된 입력 시 `IllegalArgumentException` 발생 `main` 메서드에서 예외 메시지 출력 후 프로그램 `return` (종료)`System.exit()` 사용 금지                                                  |
| **라이브러리** | 입력: `camp.nextstep.edu.missionutils.Console.readLine()`난수: `Randoms.pickNumberInRange(0, 9)`                                                             |
| **개발 제약** | JDK 21 `build.gradle` 수정 금지 Java 코드 컨벤션 준수 들여쓰기(indent) depth 2 이하 삼항 연산자 사용 금지 메서드는 한 가지 기능만 수행                                                         |

-----

## 2\. 아키텍처 — MVC-lite + Ports/Adapters

* **Domain (순수 비즈니스 규칙)**

    * `CarName`, `Position`: 값 객체(VO). `Position`은 `int` 값만 보관.
    * `Car`: 엔티티. `Position`을 가지며 `advance()` 메서드(위치 1 증가)를 제공.
    * `Cars`: 일급 컬렉션 (Car 리스트 래핑). `getWinners()`, `getSnapshot()` 등 **순수 조회/집계** 로직만 담당.
    * `Race`: 도메인 서비스. `Cars`와 `NumberGenerator`를 받아 라운드를 실행.
    * `NumberGenerator`: Port (인터페이스)
    * **(중요) Port 주입:** `NumberGenerator`는 `Race` 클래스에만 주입됩니다. `Car`, `Cars`는 Port의 존재를 전혀 모릅니다. `Race`가 `gen.pick0to9() >= 4`를 판단하여 `car.advance()`를 호출합니다.

* **Ports & Adapters**

    * **Port:** `NumberGenerator { int pick0to9(); }`
    * **Adapter (Production):** `MissionUtilsNumberGenerator` ( `Randoms.pickNumberInRange(0, 9)` 호출)
    * **Adapter (I/O):** `ConsoleInput`, `ConsoleOutput` ( `Console.readLine()` 및 프롬프트 출력 로직 격리)

* **MVC-lite (흐름)**

    * **Controller:** 입력 파싱 → `Race.run(rounds, generator)` 호출 → View에 스냅샷 전달
    * **View:** 프롬프트 출력, `Position` 정수값을 받아 `이름 : ---` 및 라운드 간 공백 렌더링
    * **오류 흐름:** 파서/도메인에서 `IllegalArgumentException` 발생 → `Application.main` 단 한 곳에서 `catch` → 메시지 출력 후 `return`.

-----

## 3\. 기능 목록 (GWT)

1.  **[F-001a] 이름 파싱/검증 (형식)**

    * **Given:** `"pobi, woni , jun"`
    * **When:** 파싱
    * **Then:** `["pobi", "woni", "jun"]` (trim) 반환, 각 이름이 1\~5자가 아니면 예외

2.  **[F-001b] 이름 파싱/검증 (중복/빈 토큰)**

    * **Given:** `"pobi,woni,pobi"` 또는 `",pobi"` 또는 `"pobi,"`
    * **When:** 파싱
    * **Then:** `IllegalArgumentException` 발생

3.  **[F-002] 단일 이름 허용**

    * **Given:** `"pobi"`
    * **When:** 파싱
    * **Then:** 자동차 1대 생성

4.  **[F-003] 시도 횟수 검증**

    * **Given:** `"0"`, `"-1"`, `"abc"`
    * **When:** 정수 변환
    * **Then:** `IllegalArgumentException` 발생

5.  **[F-004] 이동 규칙 (포트 주입)**

    * **Given:** `NumberGenerator`가 `[3, 4, 9]` 순서로 반환
    * **When:** `Race`가 3라운드 진행 (`Cars`는 Port를 모름)
    * **Then:** 3(정지), 4(전진), 9(전진) 순으로 적용

6.  **[F-005] 라운드 스냅샷 생성**

    * **Given:** 2대, 2라운드, 제어된 `NumberGenerator`
    * **When:** `Race.run()`
    * **Then:** 매 라운드 종료 시점의 `(이름, position)` 리스트 반환

7.  **[F-006] 우승자 계산 (동점)**

    * **Given:** 입력 순서 `[jun, pobi, woni]`, 최종 위치 `jun=1, pobi=3, woni=3`
    * **When:** 우승자 계산
    * **Then:** `["pobi", "woni"]` 또는 `["woni", "pobi"]` 반환 (순서 무관)

8.  **[F-007] 출력 포맷팅 (단일)**

    * **Given:** 스냅샷 `(pobi, 2)`
    * **When:** 렌더링
    * **Then:** `"pobi : --"` 문자열 생성

9.  **[F-008] 오류 처리 파이프라인**

    * **Given:** 이름 중복 입력 또는 시도 횟수 "0" 입력
    * **When:** 실행
    * **Then:** 예외 메시지 출력 후 `System.exit()` 없이 `main` 메서드 `return`

-----

## 4\. 예외 정책 (결정표)

| 조건 | 입력 예 | 예외 발생? | 예외 원인 (요약) |
| :--- | :--- | :--- | :--- |
| 이름 토큰 길이 \< 1 (trim 후) | `" , jun"` | 예 | 이름은 1\~5자여야 함 |
| 이름 토큰 길이 \> 5 | `"foobar"` | 예 | 이름은 1\~5자여야 함 |
| 빈 토큰 (연속/선행/후행 콤마) | `"pobi,,jun"`, `",pobi"`, `"pobi,"` | 예 | 빈 이름은 허용되지 않음 |
| **이름 중복** | `"pobi,woni,pobi"` | **예** | 자동차 이름 중복 |
| 단일 이름 (구분자 없음) | `"pobi"` | 아니오 | - |
| 시도 횟수 비정수 | `"abc"` | 예 | 시도 횟수는 양의 정수여야 함 |
| 시도 횟수 ≤ 0 | `"0"`, `"-1"` | 예 | 시도 횟수는 양의 정수여야 함 |
| 정상 입력 | `"pobi,woni"`, `"5"` | 아니오 | - |

* 모든 예외는 `IllegalArgumentException`으로 던지고, `main`에서 메시지 출력 후 종료(return)합니다.

-----

## 5\. 테스트 계획 (레이어별)

### Domain

* **T-001** CarName 유효성: `["", " ", "foobar"]` → 예외 / `"pobi"` → OK
* **T-002** Position 전진: 초기 0 → `advance()` 후 1
* **T-003** 이동 규칙 경계: `FakeGen(3)` → 정지, `FakeGen(4)` → 전진 (이 테스트는 `Race` 레벨에서 `Car`의 `Position` 변화를 검증)
* **T-004** Race 진행 스냅샷: `FakeGen(3,4,9,0)` + 2라운드 → 예측 가능한 positions
* **T-005** 우승자 동점: 최대 위치가 같은 전원 반환 (순서 무관)
* **T-013** Port 누수 방지: **`Car` 엔티티와 `Cars` 컬렉션** 모두 `NumberGenerator`를 인자로 받거나 아는 메서드가 없음 (오직 `Race`만 보유).

### Parser (Input)

* **T-006** 이름 파싱: `"pobi, woni ,jun"` → 3대, trim 확인
* **T-007** 단일 이름 허용: `"pobi"` → 1대
* **T-008** 이름 파싱 예외 (빈 토큰, 중복): `"pobi,,jun"`, `",pobi"`, `"pobi,"`, `"pobi,woni,pobi"` → 예외
* **T-009** 시도 횟수 예외: `"0"`, `"abc"` → 예외

### View (Renderer)

* **T-010** 하이픈 렌더링: `position 4` → `"----"` (View 로직)
* **T-015** 출력 개행 규칙: 2라운드 실행 시, `stdout` 캡처. `...result1...\n\n...result2...\n...winner...` (중간 공백 1개, 마지막 공백 없음) 검증.

### Adapter/Integration

* **T-011** NumberGenerator 교체성: `FakeGen` 주입 시 결정적 동작

* **T-012** E2E (단독 우승 시나리오): `FakeGen`으로 단독 우승 시나리오 고정. `stdout` 캡처, 예시 출력과 글자 단위로 일치 검증 (프롬프트, 개행 포함)

* **테스트 도구:** JUnit 5 + AssertJ. 파라미터라이즈드 테스트로 경계값(3/4) 커버.

-----

## 6\. 구현/커밋 순서 (TDD)

* `RED` T-001 CarNameTest → `GREEN` CarName → `REFACTOR`
    * `feat(name): validate trimmed length 1..5`
* `RED` T-002 PositionTest → `GREEN` Position
    * `feat(position): add value object with advance()`
* `RED` T-003 MovementRuleTest(FakeGen) → `GREEN` NumberGenerator Port + `Race`에서 `runRound()` 구현. `Race`가 `gen.pick0to9()` -\> `car.advance()`를 직접 호출.
    * `feat(port): add NumberGenerator interface`
    * `feat(race): apply >=4 rule using generator (injected into Race only)`
* `RED` T-004/T-005 RaceSnapshot/WinnersTest → `GREEN` Cars(일급 컬렉션) + Race.run()
    * `feat(cars): add aggregate ops (snapshot, winners)`
* `RED` T-006\~T-009 파서 테스트 (선행/후행 콤마 포함) → `GREEN` InputParser
    * `feat(parser): parse names (single allowed, no duplicates, no leading/trailing commas), rounds as positive int`
* `RED` T-010/T-015 렌더/개행 테스트 → `GREEN` Renderer/Controller
    * `feat(view): render "name : -..." format`
    * `fix(view): add newline only between rounds, not after last`
* 프로덕션 어댑터 / 와이어링
    * `feat(adapter): MissionUtilsNumberGenerator using Randoms`
    * `feat(app): wire controller with Console adapters (prompts)`
* `RED` T-012 E2E(fake gen, single winner) → `GREEN` Controller/View 흐름 마감
    * `test(e2e): end-to-end with FakeGen and single winner`
* 리팩터링 / 정리
    * `refactor: reduce indent depth, extract methods`
    * `docs: update README with final decisions`

-----

## 7\. 제약 및 의존성

* **JDK 21**
* **`build.gradle` 변경 금지**
* **파일/패키지 구조 변경 금지:** 프로그래밍 요구 사항에서 달리 명시하지 않는 한 파일, 패키지 등의 이름을 바꾸거나 이동하지 않는다.
* 외부 라이브러리 추가 금지.
* `missionutils` 라이브러리:
    * 난수: `Randoms.pickNumberInRange(0, 9)` → `MissionUtilsNumberGenerator` 어댑터에서만 사용
    * 입력: `Console.readLine()` → 입력 어댑터에서만 사용
* 금지 사항:
    * `System.exit()`
    * 들여쓰기(indent) depth \> 2
    * 삼항 연산자
    * **Port 누수:** `Car`/`Cars` 등 순수 도메인 모델이 `Randoms` 또는 `Console` API를 아는 것.
* 코드 규약:
    * 자바 스타일 가이드 준수
    * 값 객체(VO) / 일급 컬렉션 적극 사용
    * 함수(메서드) 길이 15줄 이하
    * 메서드 파라미터 3개 이하
* 커밋 규약: AngularJS 컨벤션 (`feat|fix|refactor|test|docs|chore(scope): msg`)
* 출력 포맷: 예시와 정확히 일치 (프롬프트, 공백/콜론, **라운드 사이에만 공백 1줄, 최종 라운드 뒤엔 없음**)