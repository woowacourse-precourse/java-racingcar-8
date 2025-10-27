# java-racingcar-precourse
## 기능 목록

### 1. 입력 기능
- [x] 자동차 이름 입력받기
    - 쉼표(,)를 기준으로 구분
    - 공백 제거 후 파싱
- [x] 시도 횟수 입력받기

### 2. 입력 검증 기능
- [x] 자동차 이름 검증
    - 이름이 5자를 초과하는 경우 `IllegalArgumentException` 발생
    - 이름이 빈 문자열인 경우 `IllegalArgumentException` 발생
    - 중복된 이름이 있는 경우 `IllegalArgumentException` 발생
- [x] 시도 횟수 검증
    - 숫자가 아닌 경우 `IllegalArgumentException` 발생
    - 1보다 작은 경우 `IllegalArgumentException` 발생

### 3. 자동차 기능
- [x] 자동차 생성 (이름 설정)
- [x] 자동차 전진 기능
    - 0~9 사이의 무작위 값 생성
    - 무작위 값이 4 이상일 경우 전진
    - 무작위 값이 4 미만일 경우 정지
- [x] 자동차 현재 위치 반환

### 4. 경주 게임 진행 기능
- [x] 여러 대의 자동차로 경주 게임 생성
- [x] 지정된 횟수만큼 라운드 진행
- [x] 각 라운드마다 모든 자동차 이동 시도
- [x] 각 라운드 결과 출력

### 5. 우승자 판정 기능
- [x] 가장 많이 전진한 자동차 찾기
- [x] 우승자가 여러 명인 경우 모두 찾기
- [x] 우승자 이름 쉼표(,)로 구분하여 반환

### 6. 출력 기능
- [x] 각 라운드마다 자동차별 전진 상태 출력
    - 형식: `자동차이름 : -` (전진한 만큼 `-` 출력)
- [x] 최종 우승자 출력
    - 형식: `최종 우승자 : pobi`

### 7. 예외 처리
- [x] 잘못된 입력 시 `IllegalArgumentException` 발생 후 종료

### 8. 테스트 코드 작성
- [x] CarTest - 자동차 클래스 단위 테스트
- [x] RacingGameTest - 경주 게임 클래스 단위 테스트
- [x] InputValidatorTest - 입력 검증 클래스 단위 테스트
- [x] ApplicationTest - 통합 테스트 및 예외 처리 테스트
