# java-racingcar-precourse


## 설명
- 사용자가 입력한 자동차 이름과 시도 횟수를 기반으로 자동차들이 무작휘 확률에 따라 전진하고, 최종 우승자를 출력하는 프로그램




## 기능 개요
- 자동차 이름은 (,)로 구분하며, 각 이름 5자 이하만 사용
- 사용자가 시도 횟수를 입력하면, 입력값만큼 게임을 반복 진행
- 0~9 사이의 랜던값 중 4 이상일 경우 해당 자동차 전진
- 각 라운드별 이동 결과를 출력
- 가장 멀리 이동한 자동차 우승자로 판정(복수 가능)
- 잘못된 입력 시 IllegalArgumentException 발생 후 종료

## 실행 예시
경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)
pobi,woni,jun
시도할 횟수는 몇 회인가요?
5

실행 결과
pobi : -----
woni : ----
jun : -----
최종 우승자 : pobi, jun

## 설계 구조
- Application : 프로그램 시작점
- InputView : 사용자 입력 처리
- RacingGame : 전반적인 게임 관리
- Car : 자동차 이름 및 입력 거리
- RandomNumberGenerator : 랜덤 숫자 값 생성 및 전진 여부 결정
- OutputView : 결과 출력 처리
- WinnerCalculator : 우승자 판별
- CarNameValidator : 자동차 이름 검증

## 디렉토리 구조
racingcar
├─ Application.java
├─ domain
│   ├─ Car.java
│   └─ WinnerCalculator.java
├─ service
│   └─ RacingGame.java
├─ utils
│   ├─ RandomNumberGenerator.java
│   └─ CarNameValidator.java
└─ view
├─ InputView.java
└─ OutputView.java


## 예외 처리
- 자동차 이름이 5자 초과인 경우 → `IllegalArgumentException` 발생
- 자동차 이름이 비어 있는 경우 → `IllegalArgumentException` 발생
- 시도 횟수가 숫자가 아닌 경우 → `IllegalArgumentException` 발생
- 입력값이 음수이거나 0인 경우 → `IllegalArgumentException` 발생
- 잘못된 구분자나 공백 입력 → `IllegalArgumentException` 발생

## 테스트 항목
- 자동차 이동 기능 검증 → `CarTest`
    - move() 호출 시 position 1 증가
    - 이름이 5자 초과 시 예외 발생
    - 이름이 비어 있을 경우 예외 발생
    - 이동 거리 출력(`getProgress()`) 확인

- 우승자 계산 로직 검증 → `WinnerCalculatorTest`
    - 단독 우승자 계산 검증
    - 공동 우승자 계산 검증
    - 빈 리스트 입력 시 빈 결과 반환

- 랜덤 전진 조건 검증 → `RandomNumberGeneratorTest`
    - 0~9 범위 내 랜덤값 생성 확인
    - 4 이상일 때 전진 여부 불리언 반환

- 통합 게임 실행 검증 → `RacingGameTest`
    - 전체 실행 시 예외 없이 정상 동작
    - 라운드별 결과 출력 정상 여부




















