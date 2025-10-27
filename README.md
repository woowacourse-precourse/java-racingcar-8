자동차 경주 게임

기능 목록
1. 입력 기능
[feature] 경주할 자동차 이름을 쉼표(,)를 기준으로 입력받는다. (e.g., pobi,woni,jun)

[feature] 시도할 횟수를 숫자로 입력받는다.

2. 핵심 로직 (도메인)
[feature] 자동차(Car)는 이름과 위치(position)를 가진다.

[feature] 0에서 9 사이의 무작위 값을 생성한다. (missionutils.Randoms 사용)

[feature] 무작위 값이 4 이상일 경우 자동차는 1칸 전진한다.

[feature] 무작위 값이 3 이하일 경우 자동차는 멈춘다.

[feature] 자동차 목록(Cars)이 입력된 시도 횟수만큼 경주를 진행한다.

[feature] 경주 완료 후, 가장 멀리 전진한 자동차를 우승자로 선정한다.

[feature] 우승자는 한 명 이상일 수 있다 (공동 우승).

3. 출력 기능
[feature] 각 차수(라운드)별 실행 결과를 출력한다. (e.g., pobi : ---)

[feature] 최종 우승자를 형식에 맞게 출력한다.

단독 우승: 최종 우승자 : pobi

공동 우승: 최종 우승자 : pobi, jun (쉼표로 구분)

4. 예외 처리 (Validation)
[exception] 사용자가 잘못된 값을 입력할 경우 IllegalArgumentException을 발생시키고 애플리케이션을 종료한다.

[exception] 자동차 이름은 5자 이하만 가능하다.

[exception] 자동차 이름이 공백이거나 입력되지 않은 경우 예외를 발생시킨다.

[exception] 시도할 횟수가 숫자가 아닌 경우 예외를 발생시킨다.

[exception] 시도할 횟수가 1 미만의 정수일 경우 예외를 발생시킨다.
