# java-racingcar-precourse
자동차 경주 게임
camp.nextstep.edu.missionutils의 라이브러리를 활용하여, n대의 자동차가 무작위 값을 기준으로 전진하며 경주하는 간단한 콘솔 애플리케이션입니다.

 기능 목록
[x] 경주할 자동차 이름을 쉼표(,) 기준으로 입력받는다.

[x] 시도할 횟수를 입력받는다.

[x] 자동차 이름이 5자 이하가 아니거나, 시도 횟수가 1 미만의 숫자인 경우 IllegalArgumentException을 발생시킨다.

[x] 각 자동차마다 4 이상일 경우 전진하는 로직을 횟수만큼 반복한다.

[x] 각 차수의 실행 결과를 출력한다.

[x] 최종 우승자를 판별하여 출력한다. (공동 우승 가능)

주요 메서드 설명
Application.java 클래스는 Indent Depth 2와 단일 책임 원칙을 준수하기 위해 다음과 같이 메서드를 분리했습니다.

main(String[] args)

프로그램의 메인 진입점. 전체 흐름(입력, 실행, 출력)을 제어하고 예외를 최종 처리합니다.

getValidCarNames()

사용자로부터 자동차 이름 입력을 받고 유효성 검사를 요청합니다.

validateCarNames(String[] carNames)

자동차 이름 배열을 받아 이름 길이(1~5자)를 검증합니다. (유효하지 않으면 예외 발생)

getValidTryCount()

사용자로부터 시도 횟수 입력을 받고 유효성 검사를 요청합니다.

parseAndValidateTryCount(String numberStr)

시도 횟수가 숫자인지, 1 이상인지 검증합니다. (유효하지 않으면 예외 발생)

createCars(String[] carNames)

검증된 이름 배열로 Car 객체 배열을 생성합니다.

runRace(Car[] cars, int tryCount)

입력된 횟수(tryCount)만큼 while 루프를 돌며 runSingleRound를 호출합니다.

runSingleRound(Car[] cars)

1회차 경주를 담당. for 루프로 각 자동차의 전진/정지를 결정하고 printCarStatus를 호출합니다.

printCarStatus(Car car)

자동차 한 대의 현재 상태(이름 : ---)를 출력합니다.

printWinners(Car[] cars)

최종 우승자들을 찾아 형식에 맞게 출력합니다.

findWinners(ArrayList<String> cars)

가장 멀리 간 자동차(findMaxPosition 활용) 목록을 ArrayList로 반환합니다.

findMaxPosition(Car[] cars)

가장 멀리 간 최대 이동 거리를 찾아 반환합니다.

실행 결과 예시
경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)
pobi,woni,jun
시도할 횟수는 몇 회인가요?
5

실행 결과
pobi : -
woni : 
jun : -
... (중략) ...
최종 우승자 : pobi, jun
