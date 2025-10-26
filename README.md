# java-racingcar-precourse

1. 경주할 자동차 이름을 입력받는다.
    - [x] `경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)`을 출력한다.
    - [x] `camp.nextstep.edu.missionutils.Console의 readLine()`을 이용해 사용자로부터 문자열을 입력받는다.
2. 시도할 횟수를 입력받는다.
    - [x] `시도할 횟수는 몇 회인가요?`를 출력한다.
    - [x] `camp.nextstep.edu.missionutils.Console의 readLine()`을 이용해 사용자로부터 숫자를 입력받는다.
3. 1번에서 받은 문자열을 `,` 기준으로 구분한다.
    - [x] 자동차의 이름이 하나도 입력되지 않은 경우 IllegalArgumentException 예외를 발생시킨다.
    - [x] 구분한 문자열 앞뒤 공백을 제거한다.
4. 3번에서 구분한 문자열을 기준으로 게임을 진행할 자동차 객체를 생성한다.
    - [x] 만약 자동차 이름이 1자 이상 5자를 이하가 아니라면 IllegalArgumentException 예외를 발생시킨다.
5. 2번에서 입력 받은 횟수를 검증한다.
    - [x] 시도 횟수가 숫자가 아닌 경우 IllegalArgumentException 예외를 발생시킨다.
    - [x] 시도 횟수가 0 미만인 경우 IllegalArgumentException 예외를 발생시킨다.
6. 게임을 진행한다.
    - [x] `실행 결과`를 출력한다.
7. 각 자동차 객체는 랜덤값(0~9)를 생성한다.
    - [x] `camp.nextstep.edu.missionutils.Randoms의 pickNumberInRange(0,9)` 메서드를 이용해 랜덤값을 생성한다.
8. 랜덤값이 4 이상일 경우 해당 자동차는 1칸 전진한다.
9. 각 자동차의 전진 상태를 출력한다.
    - [x] 각 자동차 이름과 전진한 칸 수를 `-` 기호로 표현해 출력한다.
10. 5~7번 과정을 2번에서 입력 받은 횟수만큼 반복한다.
11. 우승자를 판정하고 결과를 발표한다.
    - [x] `최종 우승자: `를 출력한다.
    - [x] 우승자가 여러 명일 경우 쉼표(`, `)로 구분해 출력한다.