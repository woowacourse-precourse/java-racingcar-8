# 자동차 경주 게임

## 구현할 기능 목록

### 1. 기본 이동 전략 구현 및 테스트
- [ ] MovementStrategy 인터페이스 구현
  - shouldMove() 메서드 정의
  - RandomMovementStrategy 구현 (랜덤 값 기반)
- [ ] FixedMovementStrategy 구현 (테스트용)
  - 항상 특정 값을 반환하는 구현
- [ ] 단위 테스트: MovementStrategyTest
  - 랜덤 전략 테스트
  - 고정 전략 테스트

### 2. Car 도메인 모델 구현 및 테스트
- [ ] Car 클래스 구현
  - name, position 필드 및 생성자
  - move() 메서드 (MovementStrategy 의존)
  - getPosition(), getName() 메서드
  - isAtPosition() 메서드 (위치 비교용)
- [ ] 단위 테스트: CarTest
  - 생성자 테스트 (초기 위치 0 확인)
  - move() 메서드 테스트 (전략에 따른 이동/정지)
  - 랜덤 값 4 이상 시 전진 테스트
  - 랜덤 값 3 이하 시 정지 테스트
  - 위치 비교 메서드 테스트

### 3. 자동차 컬렉션 관리 및 테스트
- [ ] Cars 클래스 구현
  - List<String>으로 Cars 객체 생성
  - moveAll() 메서드 (모든 자동차 이동)
  - findMaxPosition() 메서드 (최대 위치 찾기)
  - findWinners() 메서드 (우승자 결정)
  - getCars() 메서드 (방어적 복사)
- [ ] 단위 테스트: CarsTest
  - 생성자 테스트 (이름 리스트로 Cars 생성)
  - moveAll() 메서드 테스트 (모든 자동차 이동)
  - findMaxPosition() 테스트 (최대 위치 찾기)
  - findWinners() 테스트 (단독 우승자)
  - findWinners() 테스트 (공동 우승자)
  - 방어적 복사 테스트

### 4. 입력값 검증 로직 및 테스트
- [ ] CarNameValidator 구현
  - validateAndParseCarNames() 메서드
  - 빈 입력 검증
  - 이름 길이 검증 (5자 이하)
  - 중복 이름 검증
  - 특수문자 검증 (한글, 영문, 숫자만 허용)
- [ ] 단위 테스트: CarNameValidatorTest
  - 정상 이름 테스트 (5자 이하)
  - 경계값 테스트 (정확히 5자)
  - 예외 테스트 (6자 이상)
  - 예외 테스트 (빈 이름)
  - 예외 테스트 (중복 이름)
  - 예외 테스트 (특수문자 포함)

- [ ] TryCountValidator 구현
  - validateAndParseTryCount() 메서드
  - 숫자 형식 검증
  - 양수 검증 (1-100)
  - 빈 입력 검증
- [ ] 단위 테스트: TryCountValidatorTest
  - 정상 횟수 테스트
  - 경계값 테스트 (정확히 1)
  - 예외 테스트 (0)
  - 예외 테스트 (음수)
  - 예외 테스트 (문자열)
  - 예외 테스트 (빈 입력)

### 5. 입출력 처리 및 테스트
- [ ] InputView 구현
  - readCarNames() 메서드 (자동차 이름 입력)
  - readTryCount() 메서드 (시도 횟수 입력)
  - 메시지 출력 기능
- [ ] 단위 테스트: InputViewTest
  - 자동차 이름 입력 테스트 (Console.readLine() 모킹)
  - 시도 횟수 입력 테스트 (Console.readLine() 모킹)
  - 메시지 출력 테스트

- [ ] OutputView 구현
  - printExecutionResult() 메서드
  - printRaceResult() 메서드 (라운드별 결과)
  - printWinners() 메서드 (최종 우승자 출력)
  - formatCarStatus() 메서드 (포맷팅)
- [ ] 단위 테스트: OutputViewTest
  - 자동차 상태 포맷팅 테스트
  - 라운드 결과 출력 테스트
  - 우승자 출력 테스트 (단독 우승자)
  - 우승자 출력 테스트 (공동 우승자)

### 6. 게임 로직 및 컨트롤러 테스트
- [ ] RacingGame 구현
  - 생성자 (이름 리스트, 시도 횟수)
  - race() 메서드 (한 라운드 진행)
  - isFinished() 메서드 (종료 조건)
  - findWinners() 메서드 (우승자 결정)
- [ ] 단위 테스트: RacingGameTest
  - 생성자 테스트
  - race() 메서드 테스트 (라운드 진행)
  - isFinished() 메서드 테스트 (종료 조건)
  - findWinners() 메서드 테스트
  - 여러 라운드 진행 테스트

- [ ] RacingController 구현
  - start() 메서드 (전체 흐름 제어)
  - runRace() 메서드 (경주 진행 루프)
- [ ] 단위 테스트: RacingControllerTest
  - 전체 게임 흐름 테스트 (InputView/OutputView 모킹)
  - 정상 시나리오 테스트
  - 예외 상황 처리 테스트

### 7. 메인 애플리케이션 및 통합 테스트
- [ ] Application main() 메서드 구현
  - RacingController 생성 및 시작
- [ ] 통합 테스트: ApplicationTest (이미 있음)
  - 정상 시나리오 통합 테스트
  - 예외 상황 통합 테스트
  - 전체 게임 흐름 검증
