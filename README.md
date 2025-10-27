# java-racingcar-precourse

## 2주차 - 자동차 경주
### 개발자: @ysw789

## 기능 요구사항

### 프로젝트 설정
- [x] 프로젝트 기본 구조 설정
- [x] 필요한 패키지 구조 생성 (domain, service, io, util)

### 입력 기능
- [x] 경주할 자동차 이름 입력받기
  - [x] `Console.readLine()` 사용
  - [x] 쉼표(`,`)를 기준으로 자동차 이름 구분
  - [x] 공백 제거 처리
- [x] 시도할 횟수 입력받기
  - [x] 정수 형태로 입력 받기

### 입력값 검증
- [x] 자동차 이름 검증
  - [x] 입력된 자동차 이름이 없는 경우 `IllegalArgumentException` 발생
  - [x] 5자 초과 시 `IllegalArgumentException` 발생
  - [x] 1자 미만일 경우 `IllegalArgumentException` 발생
  - [ ] 자동차 이름에 특수문자가 포함된 경우 `IllegalArgumentException` 발생
- [x] 시도 횟수 검증
  - [x] 파싱 과정에서 숫자 형식 검증 (`NumberFormatException` 처리)
  - [x] 1 이상의 양수 여부 확인
  - [x] 유효하지 않으면 `IllegalArgumentException` 발생

### 도메인 모델 구현
- [x] Car 클래스
  - [x] 자동차 이름 관리
  - [x] 자동차 위치(position) 관리 (초기값 0)
  - [x] 전진 기능 구현
- [x] Race 클래스
  - [x] n대의 자동차 관리
  - [x] 시도 횟수 관리

### 경주 진행 로직
- [x] 무작위 값 생성 (`Randoms.pickNumberInRange(0, 9)`)
- [x] 전진 조건 판단
  - [x] 무작위 값이 4 이상일 경우 전진
  - [x] 4 미만일 경우 정지
- [x] 주어진 횟수만큼 경주 반복 실행

### 우승자 결정
- [x] 가장 많이 전진한 자동차 찾기
- [x] 우승자가 여러 명인 경우 모두 찾기

### 실행 결과 출력
- [ ] 입력 안내 메시지 출력
  - [ ] "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)"
  - [ ] "시도할 횟수는 몇 회인가요?"
- [ ] 차수별 실행 결과 출력
  - [ ] 자동차 이름과 위치 출력 (형식: `pobi : ---`)
  - [ ] 위치를 `-` 기호로 표현
  - [ ] 매 차수 후 빈 줄 추가
- [ ] 최종 우승자 출력
  - [ ] 단독 우승: `최종 우승자 : pobi`
  - [ ] 공동 우승: `최종 우승자 : pobi, jun` (쉼표로 구분)

### 예외 처리
- [ ] 잘못된 값 입력 시 `IllegalArgumentException` 발생
- [ ] 예외 발생 시 애플리케이션 종료

## 프로그래밍 요구사항

### 코드 작성 규칙
- [ ] JDK 21 버전에서 실행 가능하도록 구현
- [ ] indent depth를 2 이하로 유지
- [ ] 3항 연산자 사용하지 않기
- [ ] 함수(메서드)가 한 가지 일만 하도록 최대한 작게 구현
- [ ] 자바 코드 컨벤션 준수 (Java Style Guide 기준)
- [ ] `System.exit()` 호출하지 않기

### 라이브러리 사용
- [ ] `camp.nextstep.edu.missionutils.Randoms.pickNumberInRange()` 사용하여 무작위 값 구하기
- [ ] `camp.nextstep.edu.missionutils.Console.readLine()` 사용하여 입력받기

### 테스트
- [ ] JUnit 5와 AssertJ를 이용한 테스트 코드 작성
- [ ] 기능 목록이 정상 작동하는지 테스트로 검증

