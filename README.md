# 2주차 미션 - **자동차 경주**

## **👀 [문제 확인하기](https://github.com/woowacourse-precourse/java-racingcar-8)**

- 우아한테크코스 2주차 미션 중 '**자동차 경주**'의 구현 기능과 구현 로직을 담은 문서입니다.
- 문제는 [여기](https://github.com/woowacourse-precourse/java-racingcar-8)에서 확인하실 수 있습니다.

---

## **🔥 Goal**

- 여러 역할을 수행하는 큰 함수를 단일 역할을 수행하는 작은 함수로 분리하기
- 각 **함수별로 테스트를 작성하는 것**에 익숙해지기 (테스트 도구를 사용하는 방법을 배우고 프로그램이 제대로 작동하는지 테스트)
- 단일 책임 원칙을 고려하여 설계 후 네이밍을 명확하게 하기
- 설계(디자인 패턴, 아키텍처)에 대해 공부하고 활용하되 캡슐화와 안정성을 고려하여 구현해보기

---

## 📝 Function requirements

**자동차**

- 자동차 관리 객체
- 각 자동차 별 전진 여부에 따라 카운트 증가
- 자동차 이름과 카운트를 출력으로 전달
- 카운트에 따라 우승자 판단

**레이스**

- random 값 관리 객체
- n번 반복
- 0에서 9 사이의 random 값 생성
    - `camp.nextstep.edu.missionutils.Randoms.pickNumberInRange(0, 9)` 사용
- random 값이 3 이하면 false(멈춤), random 값이 4 이상이면 true(전진) 반환

**플레이어 (콘솔 입력)**

- 자동차 이름을 부여한다.
    - 이름이 두개 이상인지
    - 쉼표(,)를 기준으로 구분
    - 이름은 5자 이하만 가능 (공백포함)
    - 공백 허용하되, 공백만 존재하는것은 예외
    - 중복 금지
- 주어진 회수 입력
    - 정수인지 확인
    - 1 이상의 값만 허용 (0·음수·비정수 모두 경주 진행 안됨)

관리자

- 입·출력 규격 고정
    - 입력 프롬프트
        - `경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)`
        - `시도할 횟수는 몇 회인가요?`
        - `camp.nextstep.edu.missionutils.Console.readLine()` 사용
    - 진행 출력
        - 라운드마다 `이름 : -----` 형태
    - 최종 출력
        - `최종 우승자 : pobi, jun`
- **예외 처리 방식 고정**
    - 잘못된 입력 시 **반드시 `IllegalArgumentException`을 던지고 애플리케이션 종료**(System.exit() 사용 금지)
- 우승자 판정 규칙
    - **복수 우승 허용**, 쉼표로 연결

---

## **🚦 Feature List**

### 1. 경주할 자동차 이름 입력받기

- [x]  안내 메시지를 출력한다.
    - 메시지: `경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)`
- [x]  콘솔에서 한 줄을 입력받는다 (`Console.readLine()`).
- [x]  쉼표(`,`)로 이름들을 분리한다.
- [x]  최소 2대 이상의 자동차 이름이 존재해야 한다.
- [x]  각 이름의 길이가 1자 이상 5자 이하인지 확인한다.
    - 길이는 공백 포함 길이로 센다.
    - 예: `"po bi"` → 길이 5 → 허용
- [x]  이름이 "공백 문자만으로 이루어진 문자열"인지 확인한다.
    - 예: `" "` (공백 다섯 개) → "공백만" 이므로 허용하지 않음 (예외)
    - 이 경우 `IllegalArgumentException`을 던지고 프로그램을 종료한다.
- [x]  동일한 이름이 중복되는지 확인한다.
    - 중복이 있으면 `IllegalArgumentException`.
- [x]  유효성 검증에 실패하면 `IllegalArgumentException`을 던지고 애플리케이션은 종료된다.

**테스트)**

- [x]  쉼표로 구분된 여러 이름이 정상적으로 파싱된다.
    - input: `"pobi,woni,jun"` → `["pobi","woni","jun"]`
- [x]  이름에 공백이 포함돼도 그대로 유지된다.
    - input: `"po bi,we we"` → 파싱 결과가 `["po bi", "we we"]`로 저장된다. (trim 안 함)
- [x]  한 개 이름만 입력했을 때 예외가 발생한다.
    - input: `"pobi"` → `IllegalArgumentException`
- [x]  길이가 6자인 이름이면 예외가 발생한다.
    - input: `"pobiii,woni"` → `IllegalArgumentException`
- [x]  공백만으로 이루어진 이름은 예외가 발생한다.
    - input: `" ,pobi"` → `IllegalArgumentException`
- [x]  빈 문자열 이름(예: `",pobi"`에서 첫 이름이 "")은 예외가 발생한다.
    - input: `",pobi"` → 첫 이름 `""` 길이 0 → `IllegalArgumentException`
- [x]  중복 이름이 들어오면 예외가 발생한다.
    - input: `"pobi,pobi,jun"` → `IllegalArgumentException`
- [x]  정상 입력이면 Car 목록이 생성된다.
    - input: `"pobi,woni,jun"` → Cars.size == 3, 각각 name 유지

---

### 2. 시도할 횟수 입력받기

- [x]  안내 메시지를 출력한다.
    - 메시지: `시도할 횟수는 몇 회인가요?`
- [x]  콘솔에서 한 줄을 입력받는다 (`Console.readLine()`).
- [x]  입력값이 정수인지 확인한다.
    - 숫자가 아닌 경우 예외 (`"abc"`, `"1.5"`, `"-"`, etc.)
- [x]  int 범위 내에 들어오는 값인지 확인한다.
    - `Integer.parseInt()`에 실패하면 예외
- [x]  1 이상의 값인지 확인한다.
    - 0 이하라면 `IllegalArgumentException`
- [x]  유효성 검증에 실패하면 `IllegalArgumentException`을 던지고 애플리케이션은 종료한다.

**테스트)**

- [x]  `"5"`를 입력하면 정수 5로 잘 변환된다.
- [x]  `"0"`을 입력하면 `IllegalArgumentException`.
- [x]  `"-3"`을 입력하면 `IllegalArgumentException`.
- [x]  `"abc"` 같은 비정수 입력은 `IllegalArgumentException`.
- [x]  `"1.5"` 같은 소수 입력은 `IllegalArgumentException`.

---

### 3. Car 도메인: 자동차 한 대의 상태 관리

- [x]  Car는 이름과 현재 위치(전진 거리)를 가진다.
- [x]  Car는 외부에서 "전진 여부(boolean)"를 전달받아, true일 때만 전진한다.
    - 전진은 위치 +1.
- [x]  Car는 자신의 이름과 현재 위치를 알려줄 수 있어야 한다.
    - 출력용으로 `"-"`를 거리만큼 만들어낼 수 있도록 한다. (예: position=3 → `"---"`)
- [ ]  위치 값은 음수가 될 수 없다. (불변식 유지)

**테스트)**

- [ ]  생성 시 초기 위치는 0이다.
- [ ]  `move(true)` 호출 시 위치가 1 증가한다.
- [ ]  `move(false)` 호출 시 위치가 증가하지 않는다.
- [ ]  여러 번 전진했을 때 누적 위치가 올바르게 유지된다.
    - 예: `move(true)`, `move(true)`, `move(false)` → position == 2
- [ ]  출력 상태 문자열이 거리만큼 `"-"`를 만든다.
    - position=4 → `"----"`

---

### 4. Cars 도메인: 여러 자동차 묶음

- [x]  Cars는 여러 Car를 보유한다.
- [ ]  한 라운드에서 각 Car에 대해 전진 여부를 받아서 일괄 전진시킬 수 있어야 한다.
    - 예: [true, false, true] → 첫/셋째만 +1
- [x]  전체 Car 중 가장 큰 위치(최대 거리)를 계산할 수 있어야 한다.
- [ ]  우승자 목록(최대 거리를 가진 Car들 이름만)을 뽑을 수 있어야 한다.
    - 공동 우승 가능

**테스트)**

- [ ]  전진 여부 목록에 따라 각 Car의 position이 예상대로 증가한다.
- [ ]  서로 다른 position을 가진 상태에서 max distance를 정확히 계산한다.
- [ ]  단독 우승
    - positions: [3,1,2] → winner: ["car1"]
- [ ]  공동 우승
    - positions: [3,3,1] → winner: ["car1","car2"]

---

### 5. 전진 규칙 (ForwardRule)

- [ ]  난수(0~9) 값이 4 이상이면 전진(true), 그 외는 정지(false)를 반환한다.

**테스트)**

- [ ]  입력 값 4 → true 반환
- [ ]  입력 값 9 → true 반환
- [ ]  입력 값 3 → false 반환
- [ ]  입력 값 0 → false 반환

---

### 6. 난수 생성기 (RandomNumberGenerator)

- [ ]  `Randoms.pickNumberInRange(0, 9)`를 호출해 0~9 정수를 반환한다.
- [ ]  테스트 가능성을 위해 인터페이스 또는 주입 가능한 형태로 감싼다.
    - 예: `RandomNumberGenerator` 인터페이스 + `MissionRandomNumberGenerator` 구현
    - 테스트에서는 고정 시퀀스를 반환하는 fake/stub을 쓸 수 있도록.

**테스트)**

- [ ]  MissionRandomNumberGenerator가 `0 이상 9 이하` 값을 반환하는지 확인한다.

  (이건 경계 테스트 / 반복 호출로 assert 범위 체크)

- [ ]  FakeRandomNumberGenerator를 써서
    - [4, 4, 3]처럼 원하는 시퀀스를 반환하도록 만들 수 있다.

---

### 7. Race (게임 진행: 라운드 반복 실행)

- [x]  Race는 (Cars, 시도 횟수, 난수 생성기)를 받아 진행한다.
- [x]  매 라운드마다 각 자동차마다 난수를 하나씩 뽑는다.
- [x]  난수별로 ForwardRule을 적용해 “전진 여부” boolean을 구한 뒤, Cars에게 전달해 라운드 전진을 수행한다.
- [x]  각 라운드가 끝날 때마다 모든 자동차의 이름과 위치 정보를 스냅샷 형태로 저장하고, 라운드별 상태 목록을 제공한다.
  (문자열 포맷팅은 ResultFormatter가 담당한다.)

**테스트)**

- [x]  FakeRandomNumberGenerator로 [4, 3, 4] → 첫/셋째만 전진
    - 라운드 1 종료 후 각 Car position이 기대값과 일치하는지 확인
- [x]  여러 라운드를 돌렸을 때 누적 이동 결과가 예시와 동일하게 나오는지 확인
    - 예: 라운드 1 난수 [4,3,4], 라운드 2 난수 [3,3,9] …
- [ ]  라운드를 `횟수`만큼 정확히 반복하는지 확인
    - 시도 횟수가 5라면 정확히 5번 실행되는지

---

### 8. 우승자 결정 기능 (WinnerResolver / Cars 책임 일부)

- [ ]  WinnerResolver는 **우승자 목록(List<String>)만 반환**한다.
    - 문자열 포맷(`"최종 우승자 : pobi, jun"`) 생성은 WinnerFormatter의 책임이다.

- [ ]  레이스 종료 후 Cars는 가장 멀리 간 거리(최대 position)를 구한다.
- [ ]  Cars는 최대 거리와 동일한 position을 가진 자동차들의 이름 목록(List<String>)을 반환한다.
- [ ]  우승자는 1명일 수도 있고 여러 명일 수도 있다.
- [ ]  우승자 목록의 순서는 입력된 자동차 순서를 유지한다.
    - (예: 입력이 **`pobi,woni,jun`** 이었고 pobi와 jun이 공동 우승이면 **`["pobi","jun"]`**)


**테스트)**

- [ ]  각 자동차 position이 [5, 3, 2]일 때 → 우승자 목록은 **`["car1"]`** 한 명만 담긴다.
- [ ]  각 자동차 position이 [4, 4, 1]일 때 → 우승자 목록은 **`["car1","car2"]`** 두 명이 담긴다.
- [ ]  position이 모두 동일한 경우 [2,2,2] → 모든 자동차 이름이 반환된다.
- [ ]  우승자 목록의 순서가 원래 등록 순서와 동일하게 유지되는지 검증한다.

---

### 9. 출력(View / WinnerFormatter)

- [ ]  레이스 시작 전에 `실행 결과`를 출력한다.
- [ ]  각 라운드마다
    - 모든 자동차를 다음 형태로 한 줄씩 출력한다:
        - `<이름> : <"-" * position>`
    - 라운드 사이 개행은 예시 출력과 동일하게 맞춘다.
- [ ]  게임 종료 후 최종 우승자를 출력한다.
    - [ ]  우승자 목록(List<String>)을 쉼표(**`,`** )로 연결한 문자열을 만든다.
    - [ ]  최종 출력 문자열은 **`"최종 우승자 : {이름들}"`** 형식을 따른다.
    - 단일: `최종 우승자 : pobi`
    - 복수: `최종 우승자 : pobi, jun`

**테스트)**

- [ ]  position=3, name="pobi" → `"pobi : ---"` 문자열을 만든다.
- [ ]  Cars 우승자 목록이 `["pobi","jun"]`이면 `"최종 우승자 : pobi, jun"`을 생성한다.
- [ ]  단일 우승자도 쉼표 없이 `"최종 우승자 : pobi"`를 만든다.
- [ ]  우승자 목록이 `["pobi"]`일 때 → `"최종 우승자 : pobi"`를 만든다.
- [ ]  우승자 목록이 `["pobi","jun"]`일 때 → `"최종 우승자 : pobi, jun"`를 만든다.
- [ ]  우승자 목록에 공백을 포함한 이름도 그대로 반영한다.

  예: `["po bi","we we"]` → `"최종 우승자 : po bi, we we"`


---

### 10. Application 전체 흐름 (통합)

- [ ]  Application.main은 다음 순서로 동작한다:
    1. 자동차 이름 입력/검증
    2. 시도 횟수 입력/검증
    3. Race 실행
    4. 라운드별 진행 상황 출력
    5. 최종 우승자 출력
- [ ]  입력값이 잘못되면 `IllegalArgumentException`을 던지고 프로그램을 종료한다. (`System.exit()`는 사용하지 않음)

**테스트)**

- [ ]  정상 시나리오:
    - 이름: `"pobi,woni,jun"`
    - 횟수: `"5"`
    - FakeRandomNumberGenerator로 미리 정해둔 난수 시퀀스 제공
    - 예상되는 라운드별 출력과 최종 우승자 문자열이 일치하는지 검증한다.
- [ ]  비정상 시나리오(예: 시도 횟수 `"0"`)에서 `IllegalArgumentException`이 발생하는지 확인한다.
- [ ]  잘못된 이름 입력 시 (예: `" "`, `"pobi,,jun"`) `IllegalArgumentException`이 발생하는지 확인한다.

---

## **🔗 패키지 설계**

> MVC + 가벼운 Domain 주도 설계 + 헥사고날식 의존성 분리(난수/입력 어댑터 추상화)
>

```
src/main/java/racingcar
├─ Application.java                    // main()
│
├─ controller
│   └─ RacingGameController.java       // 전체 게임 흐름 (입력→레이스→출력)
│
├─ io
│   ├─ InputView.java                  // 입력 담당 (Console.readLine() 호출)
│   ├─ OutputView.java                 // 출력 담당 (System.out.println 출력만)
│   └─ ResultFormatter.java            // 출력 문자열 생성(레이스 라운드 상태, 최종 우승자 등)
│
├─ domain
│   ├─ Car.java                        // 자동차 1대
│   ├─ Cars.java                       // 자동차 집합
│   ├─ Race.java                       // 레이스 실행 제어 (라운드 반복)
│   ├─ MoveRule.java                   // 이동 조건(난수→전진 여부 판정)
│   ├─ WinnerResolver.java             // 최종 우승자 계산
│   └─ generator
│       ├─ NumberGenerator.java        // 난수 공급 '포트'(interface)
│       └─ MissionNumberGenerator.java // 실제 구현 어댑터(Randoms.pickNumberInRange)
│
└─ support
    ├─ ValidationUtils.java           // 입력 검증 로직(이름/횟수), 예외 던지는 헬퍼
    └─ ErrorMessage.java   
```

### 네이밍 전략 & 도메인 설계 전략

**네이밍 전략**

1. 패키지 이름은 역할 기반으로 짓는다.
2. 클래스 이름은 “역할”이 보이게 짓는다
3. 복수/단수를 명확히 한다
4. 동작 메서드 이름은 의도 기반으로 작명한다.
5. 데이터를 그대로 노출하는 getX()는 최소화

**도메인 설계 전략**

1. 도메인 객체가 스스로를 지킨다. (캡슐화 / 불변식 유지)
2. 규칙은 도메인 가까이에 둔다.
3. 외부 의존은 인터페이스로 주입한다.
4. Controller는 조립만 한다.

> “도메인 로직은 전부 domain 패키지 안에 있어야 하지만, 그 로직을 한 클래스에 몰아넣을 필요는 전혀 없다.
>
> 클래스가 50줄을 넘기 시작하면, 그건 새로운 도메인 역할을 만들 시점이라는 신호다.
>
> Controller는 그 역할들을 조립만 한다.”
>