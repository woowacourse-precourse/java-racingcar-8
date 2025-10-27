# 간단한 레이싱 경주 게임

## 입력

### 레이싱 카 이름

```
경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)
pobi,woni,jun 
```

- 문자열의 입력을 쉼표로 구분한다.
- 입력한 차의 이름은 5글자 이하로 이루어 진다.
- 자동차 이름이 중복되어서 들어올 경우 자동차 이름은 1개만 제한한다.

### 시도 횟수

```
시도할 횟수는 몇 회인가요?
5
```

- 입력한 문자는 숫자여야한다.
- 1이상의 숫자만 입력가능하다.

### 예외 처리

- 잘못된 입력이 들어올 경우 `IllegalArgumentException을 반환한다.`

## 출력

- 차수별 실행 결과

```
pobi : --
woni : ----
jun : ---
```

- 단독 우승자 안내 문구

```
최종 우승자 : pobi
```

- 공동 우승자 안내 문구

```
최종 우승자 : pobi, jun
```

-실행 결과 예시

```
실행 결과 예시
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

## 기능 구현

# 패키지 구조

- model
    - RacingCar: 자동차이름과 현재 위치 값을 가지는 객체
    - SimpleRacing: 자동차 리스트와 총 Lap 횟수 값을 가지는 객체
- util
    - Reader: 자동차 이름들과 시도 횟수를 입력 받는 클래스
    - Printer: 출력을 담당하는 클래스
- parser
    - parser: 문자열을 객체로 변환을 담당하는 클래스
- phase
    - RacePhase: 레이싱 실행을 책임지는 클래스
- app
    - config: 어떤 객체를 주입할지 책임지는 클래스
    - processor: phase가 어떤 순서로 처리할지 책임지는 클래스
    - application: 실행을 담당하는 클래스

# 실행 과정

```
Reader -> Parser -> Processor(RacePhase) -> Printer
```
