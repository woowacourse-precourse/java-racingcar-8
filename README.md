# 기능구현

## 구조 분리

- MVC(Model-View-Controller) 패턴 사용
- `controller`, `domain`, `view` 파일 생성

## 구현할 기능 목록

1. **입력 기능 (View)**

- "경주할 자동차 이름을 입력하세요..." 문구 출력
- 쉼표(,)로 구분된 자동차 이름 입력받기
- "시도할 횟수는 몇 회인가요?" 문구 출력
- 시도할 횟수(숫자) 입력받기

  1-1. **예외처리**
    - 자동차 이름이 5자를 초과할 경우 `IllegalArgumentException` 발생
    - 시도할 횟수가 숫자가 아닐 경우 `IllegalArgumentException` 발생
    - 그 외 사용자의 잘못된 입력값에 대해 `IllegalArgumentException` 발생 후 애플리케이션 종료

2. **핵심 로직 (Domain)**

- 입력받은 이름으로 Car 객체 목록 생성
- [Car는 이름(name)과 위치(position)를 가짐
- 0에서 9 사이의 무작위 값 생성
- 무작위 값이 4 이상일 경우 자동차 전진(position 1 증가)
- 무작위 값이 3 이하일 경우 자동차 멈춤
- 모든 경주가 끝난 후, 가장 많이 전진한 자동차(들)을 우승자로 선정
- 공동 우승자 처리 기능

3. **출력 기능 (View)**

- "실행 결과" 문구 출력
- 각 라운드(차수)별 실행 결과 출력 (예: pobi : --)
- 최종 우승자(들) 출력 (예: 최종 우승자 : pobi 또는 최종 우승자 : pobi, jun)

4. **전체 흐름 제어 (Controller)**

- `Application`의 `main` 메서드에서 `GameController`를 실행
- 입력 -> (라운드 반복) -> 최종 결과 출력의 흐름을 제어