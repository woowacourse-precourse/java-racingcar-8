# java-racingcar-precourse
### 기본 구조

Application : 프로그램 실행 및 사용자 입력 처리

자동차 이름 입력 (쉼표로 구분)

시도할 횟수 입력 (정수, 1 이상)

잘못된 입력 시 IllegalArgumentException 발생 후 애플리케이션 종료

RacingGame : 전체 게임 로직 수행 (입력 파싱, 라운드 진행, 우승자 계산)

Car : 자동차 객체. 이름과 현재 위치를 관리하며 전진 여부를 제어

### 기능 상세

자동차 이름 입력

입력 예시: John,Kate,Mina

쉼표(,) 기준으로 분리하여 Car 객체 리스트 생성

이름 검증 조건

공백 또는 빈 문자열 불가

이름은 1~5자 이내

잘못된 경우 IllegalArgumentException 발생

시도 횟수 입력

사용자로부터 정수 입력

1 미만이거나 숫자가 아닐 경우 IllegalArgumentException 발생

이동 조건

매 시도마다 0~9 사이의 난수를 생성 (ThreadLocalRandom 사용)

랜덤값이 4 이상이면 한 칸 전진

전진 시 자동차의 position이 +1 증가

### 실행 결과 출력

매 라운드마다 자동차 이름과 현재 위치('-' 문자 반복) 출력
예시)
John : -- 
Kate : -
Mina : ---

모든 시도 완료 후 최종 우승자(가장 멀리 이동한 자동차) 출력
예시)
최종 우승자: Mina

예외 처리 규칙

잘못된 입력값(빈 이름, 이름 5자 초과, 잘못된 횟수 등)은
IllegalArgumentException 발생 후 프로그램 즉시 종료

랜덤 로직

ThreadLocalRandom.current().nextInt(10) 사용
→ 0 이상 9 이하의 정수 반환
→ 멀티스레드 환경에서도 안전하고 빠른 난수 생성 방식

### 사용 기술

Java 21

ThreadLocalRandom (난수)

IllegalArgumentException (예외 처리)

Scanner (콘솔 입력)

객체지향 설계: Car (도메인), RacingGame (비즈니스 로직), Application (입출력)
