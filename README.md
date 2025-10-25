# 자동차 경주 게임

## TODO (기능 목록)

### 1. 자동차 관리
- [ ] 자동차 이름 입력 받기 (쉼표로 구분)
- [ ] 자동차 이름 유효성 검사 (5자 이하)
- [ ] 자동차 객체 생성 및 관리

### 2. 경주 진행
- [ ] 시도 횟수 입력 받기
- [ ] 시도 횟수 유효성 검사 (양수)
- [ ] 각 자동차의 전진/정지 결정 (0-9 랜덤값, 4 이상이면 전진)
- [ ] 각 차수별 실행 결과 출력

### 3. 결과 처리
- [ ] 최종 우승자 판별 (가장 많이 전진한 자동차)
- [ ] 공동 우승자 처리
- [ ] 우승자 결과 출력

### 4. 예외 처리
- [ ] 잘못된 입력값에 대한 IllegalArgumentException 발생
- [ ] 애플리케이션 종료 처리

### 5. 입출력
- [ ] 사용자 입력 받기 (자동차 이름, 시도 횟수)
- [ ] 경주 과정 출력 (차수별 결과)
- [ ] 최종 결과 출력 (우승자)

## 커밋 컨벤션
- feat: 신규 기능
- fix: 버그 수정
- refactor: 리팩토링 (기능 변화 없음)
- test: 테스트 추가/수정
- docs: 문서 변경

## 실행 예시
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

## Clean Architecture 구조

### 계층별 역할
```
📁 domain/           # 도메인 계층 (비즈니스 로직)
  ├── Car.java       # 자동차 엔티티
  ├── Position.java  # 위치 값 객체
  ├── Winner.java    # 우승자 값 객체
  └── RacingGame.java # 경주 게임 도메인 서비스

📁 application/      # 애플리케이션 계층 (유스케이스)
  ├── RacingService.java    # 경주 서비스
  └── InputValidator.java   # 입력 검증

📁 infrastructure/   # 인프라 계층 (외부 의존성)
  ├── ConsoleInputView.java   # 콘솔 입력
  ├── ConsoleOutputView.java  # 콘솔 출력
  └── RandomMoveStrategy.java # 랜덤 이동 전략

📁 presentation/     # 프레젠테이션 계층 (UI)
  └── Application.java        # 메인 컨트롤러
```

### 의존성 방향
- 외부 계층 → 내부 계층 (의존성 역전)
- 도메인 계층은 다른 계층에 의존하지 않음
- 인터페이스를 통한 의존성 주입

## 프로그래밍 요구사항
- JDK 21 버전에서 실행 가능
- 프로그램 실행의 시작점은 Application의 main()
- build.gradle 파일은 변경할 수 없음
- 외부 라이브러리 사용 금지 (mission-utils 제외)
- System.exit() 호출 금지
- indent depth 3 이하
- 3항 연산자 사용 금지
- 함수는 한 가지 일만 하도록 작게 구현
- JUnit 5와 AssertJ를 이용한 테스트 코드 작성
