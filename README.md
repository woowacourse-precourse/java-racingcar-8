# java-racingcar-precourse

## 클래스별 기능 목록

### Application

`Application.main()`에서 `RaceController`를 조립하고 `race()` 실행

### RaceController

`race()` - 골격 구성 (입력→생성→횟수→헤더출력→라운드루프→우승자출력)

`move()` – 각 차에 대해 0~9 난수 생성 후 `>= 4`면 `advanceStep()`

`showRaceStatus()` – 현재 라운드 상태를 `ConsoleView.printRaceStatus`로 위임

`showWinner()` – 우승자 계산 후 `ConsoleView.printWinner` 호출

`getWinners()` – max 진행도 계산, 공동 우승자 반환

### ConsoleView - Utility Class

`promptCarNames()` – 프롬프트 출력 후 `Console.readLine()` 반환  
문구: 경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)

`promptMoveCount()` – 프롬프트 출력 후 `Console.readLine()` 반환  
문구: 시도할 횟수는 몇 회인가요?

`printRaceStatus()` – `이름 + " : " + "-".repeat(progress)` 라인별 출력

`printWinner()` – `최종 우승자 : pobi, jun` 형식(쉼표 뒤 공백 포함)

### CarFactory

`buildCars()` – 파싱된 이름 목록을 `Car`로 생성하여 리스트로 반환

### InputParser - Utility Class

`parseNames()`

- `,`로 분리 → 각 토큰 `trim()`
- 원본 순서 유지하여 `List<String>` 반환
- 빈 문자열 : `IllegalArgumentException` - 최소 1개의 차 필요

`validateName()`

- `null`/`공백-only` 금지
- 길이 `1..5` 이내(trim 이후 기준)
- 위반 시 `IllegalArgumentException`

`parseMoveCount()`

- 문자열 `trim()` 후 정수 파싱
- `> 0`인지 검증, 아니면 `IllegalArgumentException`

### Car

- `advanceStep()` – 진행도 +1