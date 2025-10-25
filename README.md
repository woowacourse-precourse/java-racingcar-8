# java-racingcar-precourse

# 기능 목록: 자동차 경주

## 1. Input
### 1-1. 경주할 자동차 이름 입력
			- 쉼표로 구분
			- 각 이름은 1자 이상, 5자 이하
			- 유효하지 않은 입력: `IllegalArgumentException` 발생 후 프로그램 종료

### 1-2. 시도할 이동 횟수 입력
			- 자연수(양의 정수)만 허용
			- 유효하지 않은 입력: `IllegalArgumentException` 발생 후 프로그램 종료

## 2. Racing Logic
1. 각 자동차는 이름, 현재 위치를 가짐
2. 0~9 사이의 무작위 값 생성 및 값에 따른 이동 결정
   - 값이 4 이상이면 자동차 한 칸 전진
3. 입력받은 횟수만큼 모든 자동차 이동
4. 매번 이동 결과 출력

## 3. Result
1. 가장 멀리 이동한 자동차 찾기
2. 1의 결과가 여러 개: 쉼표로 구분하여 출력

## 4. Output
1. 각 라운드마다 자동차 이름, 이동 거리를 - 형태로 출력
   - 출력 예시: `pobi : --`
2. 최종 우승자 출력
   - 출력 예시: `최종 우승자 : pobi` 또는 `최종 우승자 : pobi, jun`
## 5. Exception
1. 잘못된 이름을 입력한 경우
   - 예시: 빈 문자열(null), 이름 길이>5, 중복, 공백 포함
2. 이동 횟수 입력이 숫자가 아닌 경우

# MVC 패턴 기반 전체 코드 구조
src/main/java
└── racingcar
    ├── Application.java              // main() 실행 진입점
    │
    ├── controller
    │   └── RacingController.java     // 전체 게임의 흐름 제어
    │
    ├── model
    │   ├── Car.java                  // 자동차 객체 (이름, 위치)
    │   ├── RacingGame.java           // 자동차 목록 관리 및 경주 진행 로직 (통합)
    │   ├── MoveStrategy.java         // 이동 전략 인터페이스
    │   ├── RandomMoveStrategy.java   // 랜덤 이동 조건 구현체
    │   └── WinnerService.java        // 우승자 판별 로직 분리
    │
    ├── view
    │   ├── InputView.java            // 사용자 입력 처리
    │   └── OutputView.java           // 콘솔 출력 처리
    │
    └── util
        └── Validator.java            // 입력값 유효성 검사 로직