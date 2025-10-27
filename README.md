# java-racingcar-precourse-task2

### 구현할 기능 목록
1. 자동차 이름, 시도 횟수 입력 받음
- 입력값은 camp.nextstep.edu.missionutils.Console의 readLine()을 활용
- 자동차 이름은 쉼표를 기준으로 구분, 5자 이하만 가능

2. 게임 시작 및 경주
- n개의 자동차 전진 or 멈춤
- 전진 조건은 0~9 사이 무작위값을 구한후 무작위 값이 4이상
- ramdom 값 추출은 camp.nextstep.edu.missionutils.Randoms의 pickNumberInRange()를 활용

3. 차수별 실행결과 출력
- 전진하는 자동차를 출력할때 이름을 같이 출력

4. 우승자 출력
- 우승자 여러명일 경우 쉼표로 구분

5. 예외 처리
- 사용자가 잘못된 값 입력할 경우 IllegalArgumentException