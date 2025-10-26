# 자동차 경주

### 구현할 기능 목록
- 사용자 입력 받기 (`camp.nextstep.edu.missionutils.Console` 의 `readLine()` 메소드 활용)
  - 자동차 이름
  - 시도 횟수
- 사용자 입력 처리
  - 자동차 이름을 쉼표(,)를 기준으로 나누어 저장
  - 입력이 형식에 맞지 않는 경우 `IllegalArgumentException` 발생
    - 자동차 이름이 5자를 초과한 경우
    - 자동차 이름이 빈칸인 경우
    - 자동차 이름이 중복되는 경우
    - 라운드 횟수가 양의 정수가 아닌 경우
- 로직 수행
  - 입력받은 시도 횟수만큼 자동차 전진 로직 수행
    - 각 시도마다 자동차별로 로직을 수행하여, 조건을 만족한 경우 한번 전진 (`camp.nextstep.edu.missionutils.Randoms` 의 `pickNumberInRange()` 활용)
- 실행 결과 출력
  - 각 시도 횟수마다 각 자동차가 움직인 횟수
  - 최종적으로 우승한 자동차 이름
