# java-racingcar-precourse

## 구현 기능 목록

- [ ]  자동차 이름 입력 기능
    - 출력 관련
        - [ ]  최초 실행 시 “경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)” 출력
    - 입력 관련
        - [ ]  자동차 이름 입력 받기 `[1]`
        - [ ]  쉼표로 구분 `[2]` `[3]`
            - 쉼표 외 다른 구분자는 이름으로 간주
        - [ ]  구분된 이름은 리스트로 저장 `[4]` `[5]`
    - 예외 처리 `IllegalArgumentException`

      [1] 인풋에 공백 또는 빈 문자열이 들어온 경우

      [2] 쉼표로 구분한 자동차 이름이 공백이거나 빈 문자열인 경우

      [3] 쉼표로 구분한 자동차 이름이 5자를 초과하는 경우

      [4] 자동차 이름이 중복인 경우

      [5] 자동차가 0대인 경우

- [ ]  시도할 횟수 입력 기능
    - 출력 관련
        - [ ]  자동차 이름 입력이 성공적으로 완료된 후 “시도할 횟수는 몇 회인가요?” 출력
    - 입력 관련
        - [ ]  숫자 정수 입력
          받기 `[1]` `[2]` `[3]`
    - 예외 처리 `IllegalArgumentException`

      [1] 빈 문자열이나 공백이 들어온 경우

      [2] 숫자가 아닌 경우

      [3] 양의 정수가 아닌 경우 (실수, 음수, 0)

- [ ]  경주
    - 경주 프로세스
        - [ ]  입력 받은 회차 만큼 경주 진행
        - [ ]  각 회차마다 자동차 별 0-9 사이의 랜덤 값을 뽑기
        - [ ]  4이상일 경우 해당 자동차는 전진, 그 외에는 정지
        - [ ]  모든 회차가 종료되면, 가장 많이 전진한 사람을 리스트에 저장
    - 차수별 실행 결과
        - [ ]  매 회차가 끝날때마다 경주 결과 출력
    - 우승자 안내
        - 단독 우승자
            - [ ]  “최종 우승자 : pobi” 형태로 출력
        - 공동 우승자
            - [ ]  “최종 우승자 : pobi, jun” 형태로 콤마를 넣어 출력

---

### 1주차 피드백 목록

- [ ]  공통 상수를 위한 클래스 적용
- [ ]  검증과 변환 작업이 필요할 경우 분리
- [ ]  줄바꿈 컨벤션 주의
- [ ]  클래스 내 책임 분리
- [ ]  객체에 대한 의존성 부여시 클래스 내부보단 생성자나 메서드 등을 통해 외부로 받게하기

---

## 패키지 구조

```
racingcar
├─ Application.java
├─ controller
│  └─ RaceController.java
├─ io
│  ├─ Input.java
│  ├─ Output.java
│  ├─ ConsoleInput.java
│  └─ ConsoleOutput.java
├─ domain
│  ├─ Car.java
│  ├─ Grid.java
│  ├─ Race.java
│  ├─ NumberSource.java
│  └─ value
│     ├─ CarName.java
│     ├─ Position.java
│     └─ Rounds.java
└─ random
   └─ RandomsNumberSource.java
```

---

| 클래스                   | 책임                 | 주요 메서드                                               | 비고                   |
|-----------------------|--------------------|------------------------------------------------------|----------------------|
| `Application`         | 진입점                | `main`                                               |                      |
| `RaceController`      | 흐름 제어              | `run`, `prepareDomain`, `executeRace`                |                      |
| `Input`               | 입력 파싱 계약           | `readCarNames`, `readRoundsNumber`                   |                      |
| `ConsoleInput`        | 콘솔 입력 구현           | 위와 동일                                                |                      |
| `Output`              | 출력 표현 계약           | `showStart`, `showRound`, `showWinners`, `showError` |                      |
| `ConsoleOutput`       | 콘솔 출력 구현           | 위와 동일                                                |                      |
| `NumberSource`        | 난수 공급 포트           | `generate`                                           |                      |
| `RandomsNumberSource` | MissionUtils 기반 난수 | `generate`                                           | 범위(0~9) 주입           |
| `Race`                | 경기 진행 도메인          | `advanceRound`, `entries`, `winners`                 | 진행은 `Grid`에 위임       |
| `Grid`                | Car 컬렉션 규칙/연산      | `moveAll`, `entries`, `winners`                      | 중복/최소 검증             |
| `Car`                 | 이동 규칙/상태           | `tryMove`, `name`, `positionValue`                   | 임계값 4                |
| `CarName`             | 이름 값 객체            | (ctor), `getValue`                                   | 내부 `validate`로 자체 검증 |
| `Position`            | 위치 값 객체            | `moved`, `getValue`                                  | 음수 금지                |
| `Rounds`              | 라운드 수 값 객체         | `getValue`                                           | ≥1 검증                |
